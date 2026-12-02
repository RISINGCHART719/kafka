# PR #13917 — Testing and coverage

Affected method: `Utils.atomicMoveWithFallback(Path, Path, boolean)`.

| Stage | Instruction coverage | Branch coverage | Test selection |
|---|---:|---:|---|
| Baseline | 0% | 0% | Existing UtilsTest; baseline report provenance caveat below |
| After cherry-pick | 0% | 0% | Existing UtilsTest |
| First regression test | 22% | 50% | Successful-move test |
| First two regression tests | 63% | 50% | Successful-move and missing-source tests |
| Final four regression tests | 91% | 50% | Four targeted atomic-move tests |

The existing UtilsTest runs before and after integration passed. All four added tests passed in the final targeted execution:

- `testAtomicMoveWithFallbackSuccess()` — successful movement and content preservation.
- `testAtomicMoveWithFallbackMissingSource()` — missing-source IOException.
- `testAtomicMoveWithFallbackWarnLogging()` — WARN severity, message and exception information.
- `testAtomicMoveWithFallbackNonAtomicSuccess()` — successful non-atomic fallback and content preservation.

## Recorded commands

Existing test class (Intermediate Report):

```sh
./gradlew -PenableTestCoverage=true :clients:test --tests "org.apache.kafka.common.utils.UtilsTest" --rerun-tasks --console=plain
```

Targeted regression tests (pattern recorded in Intermediate Report):

```sh
./gradlew -PenableTestCoverage=true :clients:test --tests "org.apache.kafka.common.utils.UtilsTest.testAtomicMoveWithFallback*" --rerun-tasks --console=plain
```

JaCoCo report generation (Intermediate Report):

```sh
./gradlew -PenableTestCoverage=true :clients:jacocoTestReport -x :clients:test --console=plain
```

## Interpretation and limitations

The figures show method-level coverage, not class-wide coverage. Test selections differ across stages, so this is incremental behavioral coverage rather than an identical-suite controlled comparison. The original screenshot sequence also includes an unsuccessful broader clients test execution followed by JaCoCo generation with tests excluded; the baseline screenshot establishes 0%/0% for the method, but the available evidence does not independently establish that its execution data came exclusively from a fresh targeted UtilsTest run. The final screenshot shows four passing targeted tests and 91%/50% coverage; it does not establish a full-class or full-module pass. The broader clients validation was limited by failures; the Intermediate Report identifies a macOS Conscrypt native-library issue. The remaining 50% branch coverage is a limitation. No LLM Part B results are used here.
