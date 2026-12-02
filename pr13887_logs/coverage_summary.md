# PR #13887 — Testing and coverage

| Test class | Baseline | Post-adaptation |
|---|---|---|
| KafkaEventQueueTest | 8/8 (Intermediate Report; no dedicated baseline image) | 8/8 |
| BaseHashTableTest | 6/6 | 6/6 |

Both later module-level executions (`:metadata:test`, `:server-common:test`) show BUILD SUCCESSFUL; the metadata screenshot does not establish an exact total. The initial SpotBugs failure preceded test execution and the subsequent targeted event queue run excluded SpotBugs.

| Production class | Metric | Baseline | Post-adaptation | Change |
|---|---|---:|---:|---:|
| KafkaEventQueue | Instructions | 90% | 90% | 0 pp |
| KafkaEventQueue | Branches | 75% | 75% | 0 pp |
| BaseHashTable | Instructions | 78% | 78% | 0 pp |
| BaseHashTable | Branches | 79% | 79% | 0 pp |

These class-level values are unchanged, consistent with test-only spelling corrections. The screenshots do not independently establish identical coverage execution scope or revision, so the comparison is descriptive rather than proof of behavioral equivalence. Existing tests validate execution, not spelling itself. No full Kafka-suite validation is claimed.
