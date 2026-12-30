# Changelog

## [25.4.7](https://github.com/sava-software/http-servers/compare/25.4.6...25.4.7) (2026-12-30)


### Bug Fixes

* **deps:** bump solanaBOMVersion to 25.30.76 for idl-clients 25.21.0 ([6882de9](https://github.com/sava-software/http-servers/commit/6882de9e867c4a042e1102ccfacf44ff676708b4))
* **helidon:** accept chunked uploads with trailers ([bbd9c5a](https://github.com/sava-software/http-servers/commit/bbd9c5adcf57d50fe11bdcb888c91192ab2d5aa4))

## [25.4.6](https://github.com/sava-software/http-servers/compare/25.4.5...25.4.6) (2026-12-09)


### Bug Fixes

* **helidon:** a request body that fails to parse ends the connection ([7df5906](https://github.com/sava-software/http-servers/commit/7df5906c86f0614caf1cd80b41d0651a419936bc))
* **helidon:** the body of an Expect: 100-continue request is never served as a request ([56eef06](https://github.com/sava-software/http-servers/commit/56eef069d75c7b633ab2d732c85b872d3440caf7))

## [25.4.5](https://github.com/sava-software/http-servers/compare/25.4.4...25.4.5) (2026-12-09)


### Bug Fixes

* **deps:** adopt Solana BOM 25.30.66 ([4e31a5b](https://github.com/sava-software/http-servers/commit/4e31a5b8b623f8fefccfd7306560f287fc44bfb5))
* **deps:** bump solanaBOMVersion to 25.30.62 for sava 25.13.4 and idl-clients-spl 25.20.0 ([374880d](https://github.com/sava-software/http-servers/commit/374880dbdac1aa70ba3e3bb5efbb47ebf9a75cd1))
* **deps:** bump solanaBOMVersion to 25.30.63 for idl-clients-spl 25.20.1 ([35f74c5](https://github.com/sava-software/http-servers/commit/35f74c5f62c12b2f2aaa6a9a9995b3e1f4e562f3))
* **deps:** bump solanaBOMVersion to 25.30.64 for bcprov-jdk18on 1.87 ([a4059f7](https://github.com/sava-software/http-servers/commit/a4059f77f9132ae9f468b0842c7ed47ca21f1fb5))
* **deps:** bump solanaBOMVersion to 25.30.65 for Netty 4.2.21.Final ([d32e387](https://github.com/sava-software/http-servers/commit/d32e3870104007003493b629be211d47f37940de))
* **deps:** bump solanaBOMVersion to 25.30.73 for Netty 4.2.22.Final and Jetty 12.1.16 ([0079e6c](https://github.com/sava-software/http-servers/commit/0079e6c26465bbf3c3a036977149349a176a3bc8))
* **netty:** a refused expectation ends the connection ([58e8c47](https://github.com/sava-software/http-servers/commit/58e8c4725e3f2c72a545ed25a95bb4522a0a1374))

## [25.4.4](https://github.com/sava-software/http-servers/compare/25.4.3...25.4.4) (2026-11-10)


### Features

* **netty:** negotiate gzip responses over HTTP/1 ([8dff40e](https://github.com/sava-software/http-servers/commit/8dff40eddf9959e214c3aabd22cbb80ced2ab1a0))


### Bug Fixes

* **build:** upgrade to Gradle 9.9 and scope plugin repositories ([59ffb83](https://github.com/sava-software/http-servers/commit/59ffb8390fdb48c9a1afb66f1656287aee46d789))
* **deps:** adopt catalog 25.30.53 for Netty 4.2.20.Final ([769874c](https://github.com/sava-software/http-servers/commit/769874cfc2896e542b3201e4b9e14429c6f7acfa))
* **deps:** bump solanaBOMVersion to 25.30.49 for sava-rpc's typed HTTP failures ([aa85e82](https://github.com/sava-software/http-servers/commit/aa85e828d104e856aea64afc6591ae173ac877c5))
* **deps:** bump solanaBOMVersion to 25.30.56 for Jetty 12.1.15 ([2bbd253](https://github.com/sava-software/http-servers/commit/2bbd25350152ddab77d45ecf5b07e922481c51ae))
* **jetty:** require the gzip provider at run time ([ab14da3](https://github.com/sava-software/http-servers/commit/ab14da3cea3aeee28a2b6f317b41d2a14953a580))

## [25.4.3](https://github.com/sava-software/http-servers/compare/25.4.2...25.4.3) (2026-10-23)


### Features

* **core:** add HttpResponse.checkFinalStatus ([6cb1814](https://github.com/sava-software/http-servers/commit/6cb181407ef651c86ceb78251926414d2f7b89a6))


### Bug Fixes

* **cors:** route an OPTIONS without an Origin as the request it is ([3b01eb2](https://github.com/sava-software/http-servers/commit/3b01eb245ef0589a6d9594d3609ef2a3a12dbd17))
* **helidon:** answer a handler's Error with the JSON 500 ([00d0f2b](https://github.com/sava-software/http-servers/commit/00d0f2b5949b62a447416ca56ed610386dd563af))
* **helidon:** document and handle malformed request lines and absolute-form targets ([ce986d4](https://github.com/sava-software/http-servers/commit/ce986d42638f93711b1bb63c46b958b10b3a09e0))
* **jdk:** answer a handler's Error, and keep its headers off the 500 ([a4c5ba3](https://github.com/sava-software/http-servers/commit/a4c5ba387db97527c321a2d194411a727a1db474))
* **jetty:** announce the close when answering before the body arrives ([9689ece](https://github.com/sava-software/http-servers/commit/9689ecebd0399eb33ad0bc49cd07814cb9571569))
* **netty:** answer an Error from a blocking route ([505ecb1](https://github.com/sava-software/http-servers/commit/505ecb19ef8d06c0a63d2b0cbfa8e9899df3196f))

## [25.4.2](https://github.com/sava-software/http-servers/compare/25.4.1...25.4.2) (2026-10-11)


### ⚠ BREAKING CHANGES

* **fusionauth:** software.sava:http-servers-fusionauth is no longer built and FusionAuthBuilderFactory no longer exists. Its last published version is 25.4.0; 25.4.1 already stopped publishing it. Move to the jdk, jetty, helidon or netty backend. A service that selects its backend through HttpServerBuilderFactory changes only the runtime dependency and the factory name it asks for. The backends still differ on the wire: the README's Backend divergences and CORS sections describe how, and error bodies differ too (Jetty, Helidon and Netty answer a GET's 404 or 405 with a JSON body, the JDK backend with none).

### Features

* **build:** add sava module to aggregation config ([4d75241](https://github.com/sava-software/http-servers/commit/4d75241c02b4f759f861291626e1f3193a0ee9b4))
* **fusionauth:** drop the FusionAuth backend ([5ba0015](https://github.com/sava-software/http-servers/commit/5ba00156d79301fb63faa85fa1915d21ff054c0f))
* **tests:** add tests for port binding retries and failure scenarios ([821deb0](https://github.com/sava-software/http-servers/commit/821deb04ec7602f538ea613e4c307ce6c4aeeba8))


### Bug Fixes

* **build:** update Gradle to 9.8 and align configurations ([edde038](https://github.com/sava-software/http-servers/commit/edde038dd17fa00c09f13808f1ef58bbd33bfc42))
* **ci:** restrict workflow token permissions ([8272777](https://github.com/sava-software/http-servers/commit/82727774bf4ce1a1068f8fba8377359987467357))
* **jetty:** keep exception detail out of error responses ([eee3ece](https://github.com/sava-software/http-servers/commit/eee3ece95022d6578064a638ae2f9c26dc39513d))
* **x402:** update transferChecked calls to include reallocation flag ([b2f3004](https://github.com/sava-software/http-servers/commit/b2f3004d39f04c4cf68cdfee1801ffe8d0d5b653))

## [25.4.1](https://github.com/sava-software/http-servers/compare/25.4.0...25.4.1) (2026-09-16)


### Features

* add Helidon and Netty backends ([3864332](https://github.com/sava-software/http-servers/commit/386433226c518e49c3ad032a0a62196d7dfc59cd))
* **soak:** add a soak-test harness with flight recording ([30e9ed6](https://github.com/sava-software/http-servers/commit/30e9ed6527edc86ac11fa28b831d8bb6ede0d2fd))


### Bug Fixes

* **deps:** resolve Helidon and Netty through solana-version-catalog 25.30.21 ([2b30e60](https://github.com/sava-software/http-servers/commit/2b30e6043d3ddfad524066f67b4137d5d5abd5ac))
* **jdk:** stop leaking connections when a client leaves ([e76885a](https://github.com/sava-software/http-servers/commit/e76885ab07b0ddf97c71c512e4f7418d1a011f0d))
* **jetty:** start on hosts with one to three processors ([47da1f5](https://github.com/sava-software/http-servers/commit/47da1f5ab16a08558d0982d747f8c6801270355d))
* **netty:** close idle connections after 30 s ([d85a6f7](https://github.com/sava-software/http-servers/commit/d85a6f74cb54efa5d35cb3a355f1f1e8a8de7a9b))
* **netty:** decide expectation refusals at decode time ([5e2a648](https://github.com/sava-software/http-servers/commit/5e2a648fc9f68d07f95a517973d31125deab13a8))
* **netty:** log a client reset like a client close ([e29c9b3](https://github.com/sava-software/http-servers/commit/e29c9b389d9d8c60407ed5bc662c9fab0fbc70ed))

## [25.4.0](https://github.com/sava-software/http-servers/compare/25.3.0...25.4.0) (2026-09-04)


### Bug Fixes

* **core:** stop pulling jdk.httpserver into the module graph ([716db01](https://github.com/sava-software/http-servers/commit/716db01f5c204d5d49ed5dd33949824d8c00c9a4))
* **deps:** update solanaBOMVersion to 25.30.8 ([46eb890](https://github.com/sava-software/http-servers/commit/46eb890707d8f9445609ca8628c504a64cb837f1))

## [25.3.0](https://github.com/sava-software/http-servers/compare/25.2.0...25.3.0) (2026-08-07)


### Features

* **core:** add HttpServer.stop() and make servers AutoCloseable ([715c35d](https://github.com/sava-software/http-servers/commit/715c35d34fdad07e09ef4c99048418473133cc1f))
* **hardening:** adopt line-less baselines, ownership audit and certification ([81a5d1f](https://github.com/sava-software/http-servers/commit/81a5d1f6ccf7e4cd5cac0580d24ab58e0f278d07))
* **hardening:** bind every mutation record to PIT 1.25.9 and its toolchain ([86bb16c](https://github.com/sava-software/http-servers/commit/86bb16cbbdb607ea01a37c802fb56f1c275874b4))
* **pitest:** add audited timeout sets for handlers, dispatch, and logging ([a0c1403](https://github.com/sava-software/http-servers/commit/a0c140393fe0a68f89ffc7bded73b72365d22101))


### Bug Fixes

* **hardening:** audit two load-dependent timeouts, adopt PIT 1.25.9 population ([cb63671](https://github.com/sava-software/http-servers/commit/cb63671dfa1ed61410333d2e11ccf198760a4c96))
* **hardening:** retire the fusionauth null-origin timeout membership ([4a5e391](https://github.com/sava-software/http-servers/commit/4a5e3911018d18bdda9d765504e8b2a66ce724e3))


### Miscellaneous Chores

* release 25.3.0 ([bc83b4c](https://github.com/sava-software/http-servers/commit/bc83b4cb1d108537c34a2c45fc18b5d0d8b160c9))

## [25.2.0](https://github.com/sava-software/http-servers/compare/25.1.1...25.2.0) (2026-07-24)


### ⚠ BREAKING CHANGES

* **servers:** Servers now throw exceptions on port binding failures, enforcing stricter startup guarantees. Consume logs and handle exceptions accordingly.
* **core:** Routing now uses canonicalized paths. Malformed or ambiguous paths will result in a 400 response. Consumers must migrate to use valid canonical paths.
* `JettyHandler` and `BaseJettyHandler` are removed. `JettyServerBuilder` now extends `BaseHttpServerBuilder<Handler, Server>`; subclasses overriding its factory methods must return `org.eclipse.jetty .server.Handler`. `BaseJettyHandler.JSON_CONTENT` was package-private-ized onto `JettyController` and is no longer part of the public API. Consumers relying on `org.eclipse.jetty.http` or `org.eclipse.jetty.util` arriving transitively through this module must now require them directly.
* http-servers-jdk query handlers no longer prefix-match; register a path handler where prefix routing is wanted. Request.query() on that backend returns the raw query string, so values arrive percent-encoded as they already did on the other backends — decode them at the call site. RootJettyHandler is removed.

### Features

* **core:** add PathCanonicalizer for canonical routing ([f811789](https://github.com/sava-software/http-servers/commit/f811789470e3b8248503a9e217f84ea6800ee2b4))


### Bug Fixes

* correct request routing, query decoding, and CORS pre-flight ([430e6d0](https://github.com/sava-software/http-servers/commit/430e6d0839fa3674806b3e95da51d323f73c9665))
* percent-decode query values; drop the Jetty handler marker types ([eec306c](https://github.com/sava-software/http-servers/commit/eec306c06b26bfc2a68e4ebc22a3c4f34b02ebe0))
* **servers:** retry port binding on race, enforce listener start contracts ([595909f](https://github.com/sava-software/http-servers/commit/595909fed2d5aad304425adeeda3af07bebd5992))


### Miscellaneous Chores

* release 25.2.0 ([e617bcb](https://github.com/sava-software/http-servers/commit/e617bcb4f784003ba5f36eefd493a2d99a25403c))

## [25.1.1](https://github.com/sava-software/http-servers/compare/25.1.0...25.1.1) (2026-06-27)


### Bug Fixes

* **ci:** update permissions in GitHub publish workflow ([9139b11](https://github.com/sava-software/http-servers/commit/9139b117b2741a1c9d6d35c1272a20c00551ad2f))

## [25.1.0](https://github.com/sava-software/http-servers/compare/25.0.5...25.1.0) (2026-06-27)


### Features

* **http-servers-core:** add POST method support for query/path handlers ([ef874b2](https://github.com/sava-software/http-servers/commit/ef874b2034235a582c7f482d5e64ef6a1a9f7221))


### Miscellaneous Chores

* release 25.1.0 ([453ccff](https://github.com/sava-software/http-servers/commit/453ccffd870e1cccad946b830b8fca5095d0ae09))

## [25.0.5](https://github.com/sava-software/http-servers/compare/25.0.4...25.0.5) (2026-06-03)


### Bug Fixes

* **aggregation:** correct task name in GitHub Packages publishing script ([da09fde](https://github.com/sava-software/http-servers/commit/da09fde7567c58c86df21b44a25d706084dcb072))

## [25.0.4](https://github.com/sava-software/http-servers/compare/25.0.3...25.0.4) (2026-06-03)


### Miscellaneous Chores

* release 25.0.4 ([a401152](https://github.com/sava-software/http-servers/commit/a401152e8feb23c99c948c1f065a4d768d5b6742))

## [25.0.3](https://github.com/sava-software/http-servers/compare/25.0.2...25.0.3) (2026-06-03)


### Features

* **http-servers-core:** add unified request abstraction and headers to response ([530a293](https://github.com/sava-software/http-servers/commit/530a2937493c473546d11a0d2c7bb4eaa814d366))
* **http-servers-sava:** implement x402 Solana settlement and payment models ([3703a7c](https://github.com/sava-software/http-servers/commit/3703a7c51c61706429b322fe3314f9f91127d763))

## [25.0.2](https://github.com/sava-software/http-servers/compare/25.0.1...25.0.2) (2026-05-31)


### Features

* **http-servers-core:** add handler group support for query/path methods ([aac0c87](https://github.com/sava-software/http-servers/commit/aac0c8758f07f28b35f47945e6c2d7880df0c6f5))
* **http-servers-core:** enhance handler inclusion/exclusion logic ([deeafe2](https://github.com/sava-software/http-servers/commit/deeafe29adbcf994c7d56480b7ba68f30a3bb770))

## [25.0.1](https://github.com/sava-software/http-servers/compare/25.0.0...25.0.1) (2026-05-30)


### Features

* **http-servers:** add initial implementations for Jetty and FusionAuth servers ([90c7f49](https://github.com/sava-software/http-servers/commit/90c7f4907daab2fc6eb2890f80dacf22ab36b25c))
* **http-servers:** remove Solana WebSocket sync implementation ([183c338](https://github.com/sava-software/http-servers/commit/183c338d254f090bfd61fd9584778c4866b447fb))


### Bug Fixes

* update release-please manifest version to 25.0.0 to release against Java 25 ([8d617e0](https://github.com/sava-software/http-servers/commit/8d617e05087c10561b67cf259d51e215ea7a01de))

## [0.1.1](https://github.com/sava-software/http-servers/compare/0.1.0...0.1.1) (2026-05-30)


### Features

* **http-servers:** add initial implementations for Jetty and FusionAuth servers ([90c7f49](https://github.com/sava-software/http-servers/commit/90c7f4907daab2fc6eb2890f80dacf22ab36b25c))
* **http-servers:** remove Solana WebSocket sync implementation ([183c338](https://github.com/sava-software/http-servers/commit/183c338d254f090bfd61fd9584778c4866b447fb))
