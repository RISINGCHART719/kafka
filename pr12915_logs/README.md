# PR #12915 — Integration and validation evidence

- **Student:** Yu Chen, CS 789 Group 2
- **Category:** 1
- **Upstream PR:** [apache/kafka#12915](https://github.com/apache/kafka/pull/12915)
- **Upstream merge commit:** `5aad085a8e7514c14a17121d316a2e2b2add8bcc`
- **Target:** LinkedIn Kafka 3.0-li, baseline `b66a8c827d6b8441a89ebf78eac38666bf0551cc`
- **Integration branch:** `pr-12915`
- **Integration commit:** `e231a81458`
- **Test API adaptation commit:** `e5f319b865`

## Integration outcome

The upstream change improves the handling of retriable transaction-request errors and makes `ConcurrentTransactionsException` extend `RetriableException`. Cherry-pick completed without textual conflicts. The imported test initially failed compilation because the target did not provide `maybeAddPartition()`. The call was adapted to `maybeAddPartitionToTransaction(tp0)`, preserving the existing test assertions. No manual production-code adaptation was needed. RePatch was not used.

## Testing and coverage

The same targeted test class, `TransactionManagerTest`, was used before integration and after adaptation. The baseline run passed 115/115 tests, and the final run passed 120/120 tests. The intermediate compilation failure prevented test execution at that stage. See [coverage summary](coverage_summary.md) for commands and before/after JaCoCo results.

## Evidence index

The eight PNG files are extracted directly from the Intermediate Report, Section 4.1 (Yu Chen), figures Yu_1–Yu_8, pages 19–24. Embedded image bytes are preserved without resampling.

| File | Evidence |
|---|---|
| [commit_history.png](commit_history.png) | Yu_1: target baseline, integration and adaptation commits |
| [cherry_pick_result.png](cherry_pick_result.png) | Yu_2: successful cherry-pick |
| [test_api_compilation_error.png](test_api_compilation_error.png) | Yu_3: unavailable imported test method |
| [test_api_adaptation.png](test_api_adaptation.png) | Yu_4: test API correction and successful validation |
| [baseline_test_results.png](baseline_test_results.png) | Yu_5: baseline validation |
| [post_integration_test_results.png](post_integration_test_results.png) | Yu_6: post-integration validation |
| [baseline_jacoco_coverage.png](baseline_jacoco_coverage.png) | Yu_7: baseline coverage |
| [post_integration_jacoco_coverage.png](post_integration_jacoco_coverage.png) | Yu_8: coverage after integration and adaptation |

## Validation limits

Validation was limited to the targeted test class; the full Kafka test suite was not rerun. The screenshots and summaries document the original work. Raw execution logs and complete JaCoCo HTML/XML reports are not included in this package; no execution logs have been reconstructed. A separate GitHub verification screenshot is omitted.
