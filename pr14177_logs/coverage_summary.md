# PR #14177 — Testing and coverage

## Targeted test results

| Test | Baseline | Post-adaptation |
|---|---|---|
| testSimultaneousUpwardAndDownwardDelegating() | PASS | PASS |
| testPluginClassLoaderDoesntHoldMonitorLock() | PASS | PASS |
| Total | 2/2 | 2/2 |

Command used for targeted validation:

```bash
./gradlew -PenableTestCoverage=true :connect:runtime:test --tests "org.apache.kafka.connect.runtime.isolation.SynchronizationTest" --rerun-tasks --console=plain
```

Report generation (without rerunning tests):

```bash
./gradlew -PenableTestCoverage=true :connect:runtime:jacocoTestReport -x :connect:runtime:test --console=plain
```

## Production class coverage

| Class | Baseline instruction | Final instruction | Baseline branch | Final branch |
|---|---:|---:|---:|---:|
| DelegatingClassLoader | 84% | 84% | 78% | 78% |
| PluginClassLoader | 87% | 87% | 87% | 87% |

All changes are 0 percentage points. The modified file is test infrastructure; the standard JaCoCo report measures production classes. The two existing tests exercise relevant synchronization behavior, but passing baseline and final runs do not prove the absence of intermittent deadlocks. No new regression tests were added, and full connect:runtime test-suite validation was not performed.

## CodeScene

File health: 9.53/10 before and after. Existing Bumpy Road and Complex Method findings in printStacktrace() were not refactored. CodeScene evidence is separate from dynamic coverage and does not independently identify the analyzed commit hash.
