# http-servers

Java 25 multi-module library providing a small HTTP server abstraction (`http-servers-core`)
with pluggable backends (`http-servers-jdk`, `http-servers-jetty`, `http-servers-helidon`,
`http-servers-netty`),
a demo module (`http-servers-hello`), an x402 payment gate for the Solana `exact` scheme
(`http-servers-sava`), and an unpublished soak harness (`http-servers-soak`). Built with the
shared `software.sava.build` Gradle plugin (same plugin family as the `sava` repo); the
`hardening` convention plugin provides PIT mutation testing and Jazzer fuzzing.

## Testing

`./gradlew build` compiles and runs the JUnit 5 suites for every module. The security-relevant
surfaces additionally carry PIT mutation suites and Jazzer fuzz harnesses, configured through
the `hardening {}` block in each module's `build.gradle.kts`.

Every dependency is verified against `gradle/verification-metadata.xml`, the signatures and
checksums policy sava-build's `verificationPolicy` task guards as part of `check`; the rules and
the update procedure are sava-build's README, "Verifying sava artifacts". Check a dependency or
policy change with `./gradlew --no-configuration-cache check resolveVerificationTools`, then with
the audit, `./gradlew --no-configuration-cache -PdependencyAudit checkModuleDirectivesScope`: a
reused configuration-cache entry resolves nothing and so verifies nothing. `settings.gradle.kts`
declares the dependency-analysis plugin on demand, so the audit is the only run that resolves
its chain: the run without the property passes whatever became of the rules and entries that
chain alone meets, so a write run and a cold run owe the audit too. A refusal names the
artifact; the README's cases, and for a listed key its section's heading in
`gradle/verification/version-scoped-keys.txt`, say what to do, and the files are only ever edited
in their own shape: a key's version and its list line move together. Helidon's signer is
listed, so a Helidon bump moves its group-and-version rules with the line, and can also move
the rules of the BOMs its dependency POM brings in, as a Jetty bump can those of the BOMs
Jetty's parent brings in; the heading of that file's library-signer section names them. A
`-PsavaBuildLocalRepo` build needs `--dependency-verification lenient`, since the test repo's
artifacts are unsigned. No IDE sync is owed after a policy change, and a session never asks for
one; the closing paragraph of the README's "Adopting and updating" lists the edits a session's
report mentions.

A strict `check` and the standalone audit leave java-module-dependencies'
`latestVersionsClasspath`, `latest.release` of every required module, unresolved, so neither
verifies it. An explicit `recommendModuleVersions` resolves its graph, and a later task in the
same invocation that requests artifacts can then trigger verification of that graph's
metadata: on 2026-11-20, strict and offline, `:http-servers-helidon:resolveVerificationTools`
passed on its own, while an invocation running `:http-servers-helidon:recommendModuleVersions`
first printed the recommendations and then refused 51 Helidon 27.0.2 POMs, whose signer the
policy then trusted only at 4.5.6. Gradle reported that refusal against the
`:http-servers-helidon:pitest` configuration, which contains none of those POMs. The
recommendations `recommendModuleVersions` prints rest on that unverified metadata.

## Quality gate & mutation ratchet

<!-- hardening-template block:start -->
- Work with the module's `test` task; a push needs `check`. Unless it bumps sava-build
  (next bullet) it owes no `pitest<Suite>`, no `qualityGate` and no record upkeep, and an
  already-red suite does not hold it. No suite is owed per commit, amend or review round.
- No CI workflow runs a mutation suite, even to report. The suites are a gate twice, both
  local. At a release: `hardeningCertify` (or `:hardeningCertifyAll`), which must pass
  first unless this repo's notes say only its owner consumes its releases; the owner may
  then release first, and a failure gets a patch release. And every `pitest<Suite>` once
  with `-PnoMutationHistory` before the push of a sava-build bump, unless the reachability
  rule in sava-build's HARDENING.md (Lifecycle) says the bump owes none; a suite that run
  finds red is fixed before the push, whichever change left it red. A change a gate forced
  goes back through review as a delta and owes the gate again for the suites it can reach.
- `pitest<Suite>Verify` answers one way: it keeps its report while only recompiled Java
  sources changed and every recompiled class is byte-identical, which proves that suite is
  owed nothing; a refusal names its cause and proves nothing by itself.
- A scoped mutation run, `pitest<Suite> -PmutateOnly=<class-globs> -PnoMutationHistory`
  over the classes being worked on, is a tool for writing tests: read it for what that
  suite's tests miss in the code just written or fixed. It is expected after writing or
  rewriting logic whose wrong answer is silent, and after a bug fix to see what they miss
  in the fix; elsewhere it is optional. It never holds a push. Before any record decision,
  re-run unscoped with `-PnoMutationHistory`: scoped and `[history]` reports support none.
- An unkilled mutant has three outcomes: kill it with a test that asserts the
  property it breaks, refactor it out of existence, or accept it with a written
  reason in `config/pitest/README.md` and a family label on the row. Refreshes seed
  rows `# untriaged`; triage replaces that label. Never accept a `NO_COVERAGE`
  mutant as equivalent; it is an untested line. A scoped run lists accepted mutants too.
- A mutant is a question, not a specification. State the intended property and an
  oracle independent of the implementation before writing the killing test. If they
  contradict current behaviour, prove the bug with a failing regression test first,
  then fix production; never lock a bug in with a passing assertion.
- Write records only through the installed writer tasks: `BaselineUnion` adds reviewed
  rows, `BaselineRetag` refreshes `# line` metadata, `BaselinePrune` deletes only after
  two matching fresh history-free previews, `BaselineUpdate` is for a first seed or a
  reviewed complete rewrite, and `pitest<Suite>BaselineRebase` follows a PIT,
  PIT-plugin/tool-artifact, ArcMutate-base, or certificate change. Never hand-edit
  baseline rows or provenance stamps.
- Baseline keys are line-less (`class,method,mutator,STATUS`); `# line` tags are review
  metadata that belong to their row: a hand edit is a hand-edited row. Identical rows are
  sibling mutants and the comparison is a multiset: never hand-dedupe.
- `config/pitest/README.md` holds the arguments in force, each updated in place and
  never appended to as a pass report: a family's members, reason, oracle and the
  condition that invalidates it; an audited timeout's cause. The totals the build prints
  are not restated there; the measurements it cannot reconstruct are kept.
- A new `TIMED_OUT` mutant is a reviewer stop, never detection. Record it in
  `config/pitest/<suite>-timeouts.csv` with a cause and argue it in the README; only
  `cause:liveness` certifies. A member whose coordinate has left the population is
  removed by hand after one fresh history-free run with valid committed provenance
  omits it; while provenance is invalid, repair or rebase it first.
- Tests are deterministic: fixed seeds, no sleeps, a clock with a non-zero origin,
  stubs that return distinguishable non-default values, and the subject built inside
  the test body. Exclusions must cover the test source set, not a naming convention.
- Git-ignored scratch sources (`Integ.java` drivers) never sit in a hardened project's
  `main` or `test` source set; keep them in a git-ignored `scratch` source set instead.
- Verify by the absence of failures: trust the exit code and the `.running` sentinel,
  not a summary. `MINION_DIED` and `RUN_ERROR` are not results: re-run once, unless the
  plugin says it did. A suite that got faster without getting narrower is a bug report.
- Fuzz findings become a committed seed input and a named regression test. Run
  `fuzzAll` locally with an explicit `-PmaxFuzzTime` and `-PmaxParallelFuzzTargets`
  before a release. Where one thing has two representations, fuzz the differential.
- `./gradlew :module:hardeningHelp` lists the installed tasks and options and locates
  sava-build's HARDENING.md, which argues every rule above and lists what a release owes.
<!-- hardening-template block:end -->

The local release checklist owns `hardeningCertifyAll`,
the explicit `fuzzAll` campaign and `./gradlew -PdependencyAudit checkModuleDirectivesScope`,
the module-directive scope check that `check` and CI no longer run (`settings.gradle.kts`
says why). Complete certification means seven project
receipts covering twelve suites with no `.running` sentinel. The fuzz campaign
must record both its time budget and parallel-target limit and exercise all five
registered targets: `formatPlaceholders`, `pathCanonicalizer`, `handlerUtil`,
`svmVerify`, and `x402Payload`. Only its owner consumes this repository's releases, so a
release does not wait for `hardeningCertifyAll`: release, then certify, and a failure it
finds gets a patch release (Jim, 2026-12-09).

`http-servers-soak` sits outside these gates. It is an operational tool — a long-running target
server and a load generator, run through `./http-servers-soak/soak.sh` (see the README's "Soak
testing") — with no unit oracle to mutate against, for the same reason a load generator is never
a PIT target. It applies no `hardening` plugin, registers no suite, is not published, and is not
one of the seven receipts above. A run's `summary.md` is an operational record, not a
certification input; a defect it exposes is fixed and pinned in the owning backend's dispatch
suite, never in the harness.

Nothing checks the block between the `hardening-template` markers above against the
installed plugin. On every sava-build upgrade, re-take it whole from
`./gradlew --no-daemon -q :http-servers-core:hardeningAgentTemplate` when the printed block
changed, and **act on** each changed bullet before pasting — a new requirement may mean new
code, not just new prose.

### Module rules

Each hardened module's `config/pitest/README.md` holds its suites' arguments, and
`./gradlew :<module>:hardeningHelp` lists its tasks. A suite with no accepted baseline file
keeps none, and an empty, armed timeouts file stays empty.

- **core.** `BaseHandlerWiring`'s include/exclude predicates must stay strict negations
  (`includeGroup == !excludeGroup`, `includePath == !excludePath`) across the full truth
  table; `BaseHandlerWiringTests` enforces this. Query param lookup must match only at a
  parameter boundary (query start or after `&`), never as a substring (`page=` must not
  match inside `perpage=`): use `indexOfParam`, not `query.indexOf`, here and in
  `http-servers-sava`'s `handlers.HandlerUtil`.
- **netty.** The suite's fixtures bound every `HttpClient` request and raw socket at 2 s,
  where the JDK and Helidon suites use 10 s, and the records depend on it: at 10 s a dropped
  response write is detected by PIT's watchdog as `TIMED_OUT`, not by an assertion
  (`http-servers-netty/config/pitest/README.md`, "Fixture bound"). Do not restore the 10 s
  convention without re-auditing the timeouts file, and run `-PnoMutationHistory` before any
  record decision on a machine whose `.pitest-history/` predates the retiming.
- **sava.** The threat model is a client-controlled `X-PAYMENT` header (Base64 → JSON → a
  partially-signed Solana transaction) that a facilitator would co-sign and submit: a
  parsing defect, or a verification rule the code fails to enforce, is a payment the
  facilitator wrongly sponsors. The up-front instruction validation in
  `SvmExactVerifier.verify` is load-bearing, not redundant: `TransactionSkeleton` resolves
  an out-of-range account index to a `null` account and a corrupted data length to a slice
  overrunning the transaction bytes, states the rule checks would otherwise dereference and
  throw past `verify` (the corruption tests in `SvmExactVerifierTest` and the `crash_*`
  seeds of the `svmVerify` corpus guard it).

### Adding a target

- **Mutation suite**: add `mutation.register("<name>") { targetClasses = ...; targetTests = ... }`
  to the module's `hardening {}` block. Exclude test helpers that live in the target
  package via `excludedClasses`; registered fuzz targets are auto-excluded from every
  suite (no hand-written `*Fuzz*` globs). The exclusion audit warns when a glob swallows
  a production class no sibling suite owns — either narrow the glob or record the
  decision with `declineExclusionAudit("<glob>", "<measured reason>")`.
- **Shared test scaffolding**: the plugin can generate six support classes
  (`hardening.generateTestSupport = true`; see sava-build's `HARDENING.md`) — Ports,
  RecordingExecutor, JulRecorder, LoopbackHttpServer, ManualScheduledExecutor,
  ConcurrencyHarness. Deliberately NOT adopted (evaluated 2026-07-24): the existing inline
  helpers are tiny, PIT-pinned, and in places intentionally different (the jdk
  `RecordingExecutor` bundles its own virtual-thread delegate; the inline JUL captures
  don't force levels or detach parent handlers). Flip it on the first time a test needs a
  raw-socket HTTP server (the escape hatch for "unreachable in-harness" transport
  acceptances), a deterministic scheduler, or a new recorder — instead of hand-rolling
  another copy — and migrate the inline helpers opportunistically.
- **Fuzz harness**: write a class with `public static void fuzzerTestOneInput(byte[])` and no
  Jazzer imports (so it compiles with the regular test sources), then
  `fuzz.register("<name>") { targetClass = ...; maxLen = ...; seedCorpus = layout.projectDirectory.dir("src/test/resources/fuzz/<name>") }`.
  For any structured format a `seedCorpus` of committed inputs is required — a from-scratch
  mutator cannot assemble a valid base64/JSON/transaction. The writable corpus accumulates in
  `build/fuzz/<name>-corpus`. When the fuzzer finds a crash, copy the reported `crash-*`
  artifact into the seed corpus as a named regression input and add a replay assertion.
