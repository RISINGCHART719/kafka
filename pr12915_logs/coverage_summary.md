# PR #12915 — Testing and JaCoCo coverage summary

Source: Intermediate Report, Section 4.1, PR #12915 (pages 22–24); Final Report, Section 4.1. The following is a summary of documented results, not a raw execution log.

## Test results

| Stage | Revision | Result |
|---|---|---|
| Baseline | `b66a8c827d` | 115/115 passed |
| After cherry-pick, before adaptation | `e231a81458` | Test compilation failed; no tests executed |
| After integration and adaptation | `e5f319b865` | 120/120 passed |

## Documented commands

Both coverage-enabled runs used Java 11 and the same targeted test class:

```bash
./gradlew -PenableTestCoverage=true :clients:test --tests \
  "org.apache.kafka.clients.producer.internals.TransactionManagerTest" \
  --rerun-tasks --console=plain
```

Report generation:

```bash
./gradlew -PenableTestCoverage=true :clients:jacocoTestReport \
  -x :clients:test --console=plain
```

## Branch coverage comparison

| Transaction handler | Baseline | After integration and adaptation | Change (pp) |
|---|---:|---:|---:|
| InitProducerIdHandler | 79% | 86% | +7 |
| FindCoordinatorHandler | 66% | 73% | +7 |
| EndTxnHandler | 31% | 35% | +4 |
| AddPartitionsToTxnHandler | 83% | 85% | +2 |
| AddOffsetsToTxnHandler | 72% | 75% | +3 |

pp = percentage points, calculated from the displayed coverage percentages.

The imported retry tests validate recovery from retriable transaction-request errors. Branch coverage improved across all five affected handlers. Because both production code and tests changed, the comparison reflects the combined integration outcome rather than the isolated contribution of the imported tests. The full Kafka test suite was not rerun.

## Supporting screenshots

- [Baseline test results](baseline_test_results.png)
- [Post-integration test results](post_integration_test_results.png)
- [Baseline JaCoCo coverage](baseline_jacoco_coverage.png)
- [Post-integration JaCoCo coverage](post_integration_jacoco_coverage.png)
