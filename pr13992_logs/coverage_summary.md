# PR #13992 — Testing and coverage summary

## Validation stages

| Stage | Revision | Reported targeted test result |
|---|---|---|
| Baseline | `b66a8c827d` | 10/10 passed |
| After cherry-pick, before new test | `a41b50d286` | 10/10 passed |
| After regression test | `e90b9d56dd` (test committed after validation) | 11/11 passed |

The test class was `org.apache.kafka.connect.mirror.MirrorSourceConnectorTest`. The newly added `testRefreshTopicPartitionsAfterSourceChanges()` also passed independently. The counts are reported in the Intermediate Report (pp. 28–30); terminal screenshots show successful execution but some display only the final portion of the output.

## Commands documented in the source records

```bash
./gradlew :connect:mirror:test --tests "org.apache.kafka.connect.mirror.MirrorSourceConnectorTest" --console=plain

./gradlew -PenableTestCoverage=true :connect:mirror:test --tests "org.apache.kafka.connect.mirror.MirrorSourceConnectorTest" --rerun-tasks --console=plain

./gradlew -PenableTestCoverage=true :connect:mirror:jacocoTestReport --console=plain
```

These commands document the original workflow; they have not been re-executed to create this evidence package.

## JaCoCo comparison

| Metric | Baseline | After cherry-pick | After regression test |
|---|---:|---:|---:|
| MirrorSourceConnector instruction coverage | 91% | 91% | 91% |
| MirrorSourceConnector branch coverage | 70% | 70% | 70% |
| MirrorSourceConnector missed lines | 22 | 22 | 22 |
| refreshTopicPartitions() instruction coverage | Not independently shown | 100% | 100% |
| refreshTopicPartitions() branch coverage | Not independently shown | 100% | 100% |

Class-level metrics are reported in the Intermediate Report (p. 31) and supported by the three class coverage screenshots. Method-level evidence is available after integration and after adding the regression test; a dedicated pre-integration method screenshot was not located. Report-generation records show additional mirror-module tests executing, so these coverage percentages should not be attributed exclusively to the targeted test class.

## Interpretation and limitations

The new regression test strengthens behavioral assertions for initial discovery, additions, removals and unchanged partition refreshes. The affected method already had complete displayed instruction and branch coverage after cherry-pick; the added test did not increase those percentages. Structural coverage alone does not establish correctness or measure performance. No execution-time benchmark was conducted. The targeted test results do not establish that the entire Kafka suite passed.

Sources: `intermediate report screen shot(5).docx`, pp. 13–23; `CS789 Group2 Intermediate Report(6).docx`, pp. 25–33. The screenshots retain their original embedded PNG data; no raw logs were synthesized.
