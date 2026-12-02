# PR #14149 — Testing and JaCoCo coverage

Source: Final Report §4.3 and original screenshot document. Coverage concerns StreamsPartitionAssignor and the affected buildStandbyTaskMap method.

| Stage | Targeted test results (reported) | Class instructions | Class branches | Method instructions | Method branches |
|---|---|---:|---:|---:|---:|
| Baseline | Executed; count not verified | 86% | 84% | Not directly comparable | Not directly comparable |
| After integration and adaptation | 180 passed | 85% | 82% | 63% | 62% |
| After additional regression test | 181 passed, 2 skipped, 0 failed | 86% | 83% | 100% | 87% |

The final class coverage improved by 1 percentage point for each metric relative to post-integration. Method coverage improved by 37 and 25 percentage points, respectively. Baseline method comparison is not direct because the implementation changed. The final report reports the counts; terminal screenshots show build success but do not list every test.

## Regression behavior

- Adapted upstream `shouldNotAssignTemporaryStandbyTask()` passed for all three parameterized assignors (report).
- Added `shouldRetainPreviouslyOwnedStatefulTemporaryStandbyTask()` checks that a previously owned stateful standby remains assigned while active transfer is delayed, and no active assignment is received prematurely. StickyTaskAssignor passed; HighAvailabilityTaskAssignor and FallbackPriorTaskAssignor were skipped because their assignments did not exercise the intended scenario (report).
- The pre-cleanup diff screenshots show the test development; commit `3b953fb5d9` contains the finalized test.

## Targeted execution

```bash
./gradlew -PenableTestCoverage=true :streams:test \
  --tests "org.apache.kafka.streams.processor.internals.StreamsPartitionAssignorTest" \
  --rerun-tasks --console=plain
```

For regenerating the HTML report from existing targeted execution data without triggering the broad suite, the screenshot document recommends:

```bash
./gradlew -PenableTestCoverage=true :streams:jacocoTestReport -x :streams:test --console=plain
```

This is a documented command, not a new execution performed for this package. The screenshot document describes wider Streams test failures when report generation triggered the full suite. The focused results and coverage are not evidence that the whole Streams suite passed. Remaining branches and CodeScene maintainability issues are outside the scope of the new regression test.
