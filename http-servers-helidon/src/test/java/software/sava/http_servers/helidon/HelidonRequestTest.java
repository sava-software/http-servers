package software.sava.http_servers.helidon;

import io.helidon.http.Header;
import io.helidon.http.HeaderName;
import io.helidon.http.HeaderNames;
import io.helidon.http.HeaderValues;
import io.helidon.http.HttpPrologue;
import io.helidon.http.Method;
import io.helidon.http.ServerResponseHeaders;
import io.helidon.http.media.ReadableEntity;
import io.helidon.webserver.http.ServerRequest;
import io.helidon.webserver.http.ServerResponse;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class HelidonRequestTest {

  /// The close a failed body read asks for belongs to HTTP/1.1: on HTTP/2 the same hook would
  /// lose the answer (`HelidonRequest.closeAfterTheAnswer()`), and this module's socket suite
  /// runs without `helidon-webserver-http2`, so the protocol is stubbed here. Opening the
  /// stream fails too: a content decoder starts reading there.
  @Test
  void aFailedBodyReadAsksForACloseOnHttp1Only() {
    for (final boolean failsWhileOpened : new boolean[]{false, true}) {
      assertEquals("close", connectionAfterAFailedRead("1.1", failsWhileOpened, null), "opened=" + failsWhileOpened);
      assertNull(connectionAfterAFailedRead("2.0", failsWhileOpened, null), "opened=" + failsWhileOpened);
    }
  }

  /// A handler's other connection options name fields a proxy must not forward
  /// (RFC 9110 s7.6.1), so the close joins them; `keep-alive` says the opposite and goes.
  /// The close goes first: behind an option with an unmatched quote Helidon would not read
  /// it as an option, and would keep the connection.
  @Test
  void theCloseKeepsAHandlersOtherConnectionOptions() {
    assertEquals("close, X-Local", connectionAfterAFailedRead("1.1", false, "X-Local"));
    assertEquals("close, X-Local", connectionAfterAFailedRead("1.1", false, "X-Local , Close"));
    assertEquals("close, X-Local", connectionAfterAFailedRead("1.1", false, "Keep-Alive, X-Local"));
    assertEquals("close, X-A, X-B", connectionAfterAFailedRead("1.1", false, "X-A,,X-B"));
    assertEquals("close, \"X-Local", connectionAfterAFailedRead("1.1", false, "\"X-Local"));
  }

  private static String connectionAfterAFailedRead(final String version,
                                                         final boolean failsWhileOpened,
                                                         final String handlersConnection) {
    final var headers = ServerResponseHeaders.create();
    if (handlersConnection != null) {
      headers.set(HeaderNames.CONNECTION, handlersConnection);
    }
    final var hooks = new ArrayList<Runnable>();
    final var entity = stub(ReadableEntity.class, (proxy, method, args) -> {
      if (failsWhileOpened || !method.getName().equals("inputStream")) {
        throw new IllegalStateException("the body broke off");
      }
      return new InputStream() {
        @Override
        public int read() throws IOException {
          throw new IOException("the body broke off");
        }
      };
    });
    final var prologue = HttpPrologue.create("HTTP/" + version, "HTTP", version, Method.POST, "/p", false);
    final var request = stub(ServerRequest.class, (proxy, method, args) -> switch (method.getName()) {
      case "content" -> entity;
      case "prologue" -> prologue;
      default -> throw new UnsupportedOperationException(method.getName());
    });
    final var response = stub(ServerResponse.class, (proxy, method, args) -> {
      switch (method.getName()) {
        case "beforeSend" -> hooks.add((Runnable) args[0]);
        case "headers" -> {
          return headers;
        }
        case "header" -> {
          if (args.length == 1) {
            headers.set((Header) args[0]);
          } else {
            headers.set((HeaderName) args[0], (String[]) args[1]);
          }
        }
        default -> throw new UnsupportedOperationException(method.getName());
      }
      return proxy;
    });

    final var thrown = assertThrows(RuntimeException.class, () -> new HelidonRequest(request, response).body());
    assertTrue(thrown.getMessage().contains("the body broke off"), thrown.toString());
    hooks.forEach(Runnable::run);
    assertEquals(version.equals("1.1"), headers.containsToken(HeaderValues.CONNECTION_CLOSE),
        "Helidon closes on the close option as it reads the header: " + headers.first(HeaderNames.CONNECTION));
    return headers.first(HeaderNames.CONNECTION).orElse(null);
  }

  private static <T> T stub(final Class<T> type, final InvocationHandler handler) {
    return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, handler));
  }
}
