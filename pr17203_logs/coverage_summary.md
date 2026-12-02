# PR #17203 — Testing and JaCoCo coverage

| Test scope | Baseline | Post-adaptation |
|---|---:|---:|
| StandbyTaskTest | 22/22 | 22/22 |
| Three selected StreamThreadTest cases | Not run for comparison | 3/3 |

The 22-test counts are documented in the original screenshot captions; terminal excerpts do not display every individual test. The additional cases are shouldCreateStandbyTask(), shouldNotCreateStandbyTaskWithoutStateStores(), and shouldNotCreateStandbyTaskIfStateStoresHaveLoggingDisabled().

| Class | Baseline instruction | Post-adaptation instruction | Baseline branch | Post-adaptation branch |
|---|---:|---:|---:|---:|
| StandbyTask | 66% | 66% | 68% | 68% |
| StandbyTaskCreator | 84% | 84% | 100% | 100% |

Coverage comparison uses the StandbyTaskTest stage, before the separate three-case run. Baseline report generation was documented with `-x :streams:test` to avoid rerunning tests. Unchanged coverage is consistent with a type-safety adaptation preserving target behavior. Full Streams-suite validation is not established by these screenshots.

## Reproduction commands (from source document)

```bash
./gradlew -PenableTestCoverage=true :streams:test --tests 'org.apache.kafka.streams.processor.internals.StandbyTaskTest' --rerun-tasks --console=plain
./gradlew -PenableTestCoverage=true :streams:jacocoTestReport -x :streams:test --console=plain
```

Evidence: [baseline class coverage](baseline_class_coverage.png), [post-adaptation class coverage](post_adaptation_class_coverage.png), [additional tests](additional_stream_thread_tests.png).
