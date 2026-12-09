package software.sava.http_servers.helidon;

import io.helidon.http.HeaderNames;
import io.helidon.webserver.http.ServerRequest;
import io.helidon.webserver.http.ServerResponse;
import software.sava.http_servers.core.request.Request;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.stream.Collectors;

final class HelidonRequest implements Request {

  private final ServerRequest request;
  private final ServerResponse response;

  HelidonRequest(final ServerRequest request, final ServerResponse response) {
    this.request = request;
    this.response = response;
  }

  @Override
  public String method() {
    return request.prologue().method().text();
  }

  @Override
  public String path() {
    // path() percent-decodes; the Request contract is the raw path, matching query()
    return request.path().rawPath();
  }

  @Override
  public String query() {
    // Helidon's UriQuery is never null and a request without a query (or with a bare '?')
    // carries UriQuery.empty(); the Request contract is null for none. The JDK backend hands
    // a bare '?' on as "" — the one shape the two disagree on.
    final var query = request.query().rawValue();
    return query.isEmpty() ? null : query;
  }

  @Override
  public String header(final String name) {
    // header names are case-insensitive by construction: HeaderNames.create lowercases
    return request.headers().first(HeaderNames.create(name)).orElse(null);
  }

  @Override
  public byte[] body() {
    // a request without an entity hands back an empty stream (as(byte[].class) would throw
    // "No entity" instead), so the never-null contract needs no guard here
    // opened inside the guard: a content decoder starts reading as the stream is opened
    try (final var content = request.content().inputStream()) {
      return content.readAllBytes();
    } catch (final IOException e) {
      closeAfterTheAnswer();
      throw new UncheckedIOException(e);
    } catch (final RuntimeException | Error e) {
      closeAfterTheAnswer();
      throw e;
    }
  }

  /// After its answer Helidon reads the rest of a body from where a failed read stopped, so
  /// bytes inside the body can end it there and leave what follows to be parsed as a request.
  /// Whatever answers this request therefore ends the connection: set at send time, the
  /// header outlives the controller's 500, which clears the headers first, and reaches a
  /// handler's own answer if it caught the failure. The header written here keeps the other
  /// connection options a handler set, because they name fields a proxy must not forward
  /// (RFC 9110 s7.6.1); `keep-alive` says the opposite and goes. `close` goes first: behind
  /// an option with an unmatched quote Helidon would not read it as an option. Not on
  /// HTTP/2, which frames each body apart, refuses a `Connection` header, and runs this hook
  /// once the response counts as sent, where setting a header throws and the answer is lost.
  private void closeAfterTheAnswer() {
    if (request.prologue().protocolVersion().startsWith("1.")) {
      response.beforeSend(() -> {
        final var options = response.headers().values(HeaderNames.CONNECTION).stream()
            .map(String::strip)
            .collect(Collectors.toCollection(ArrayList::new));
        options.removeIf(String::isEmpty);
        options.removeIf("close"::equalsIgnoreCase);
        options.removeIf("keep-alive"::equalsIgnoreCase);
        options.addFirst("close");
        response.header(HeaderNames.CONNECTION, String.join(", ", options));
      });
    }
  }
}
