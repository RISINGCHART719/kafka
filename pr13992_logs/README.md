# PR #13992 — Category 2 integration evidence

CS 789 Software Reengineering, Group 2 — Yu Chen

## Repository and change

- Upstream PR: https://github.com/apache/kafka/pull/13992
- Upstream merge commit: `8d24716f27b307da79a819487aefb8dec79b4ca8`
- Target repository: `RISINGCHART719/kafka`, branch `pr-13992`
- Target baseline: `b66a8c827d6b8441a89ebf78eac38666bf0551cc`
- Integration commit: `a41b50d286`
- Regression-test commit: `e90b9d56dd`

The upstream change optimizes `MirrorSourceConnector.refreshTopicPartitions()` by using HashSet-based partition comparisons. Cherry-pick succeeded without conflicts; no manual production-code adaptation was required. RePatch was not used. The separately committed `testRefreshTopicPartitionsAfterSourceChanges()` checks initial discovery, partition addition, partition removal and unchanged refreshes, including task reconfiguration behavior.

## Evidence index

A = `intermediate report screen shot(5).docx`; B = `CS789 Group2 Intermediate Report(6).docx`. Page numbers refer to the rendered source documents. PNGs are original embedded images, not reconstructed terminal output.

| File | Source | Evidence |
|---|---|---|
| [upstream_commit.png](upstream_commit.png) | A p.13 Fig. 2 | Upstream commit metadata and changed file |
| [upstream_code_diff.png](upstream_code_diff.png) | A p.13 Fig. 3 | Partition-set optimization diff |
| [baseline_test_results.png](baseline_test_results.png) | A p.14 Fig. 4 | Baseline test output and successful build |
| [baseline_jacoco_coverage.png](baseline_jacoco_coverage.png) | B p.31 Yu_16 | Baseline class coverage in package report |
| [cherry_pick_result.png](cherry_pick_result.png) | A p.15 Fig. 6 | Successful cherry-pick |
| [post_integration_git_status.png](post_integration_git_status.png) | A p.15 Fig. 7 | Integration revision and clean working tree |
| [post_integration_test_results.png](post_integration_test_results.png) | A p.16 Fig. 9 | Post-integration coverage-enabled test output |
| [post_integration_jacoco_coverage.png](post_integration_jacoco_coverage.png) | A p.17 Fig. 10 | Post-integration class coverage |
| [post_integration_method_coverage.png](post_integration_method_coverage.png) | A p.18 upper image | Method coverage before new test |
| [new_regression_test_code_part1.png](new_regression_test_code_part1.png) | B p.29 Yu_14 first image | Test setup and initial discovery |
| [new_regression_test_code_part2.png](new_regression_test_code_part2.png) | B p.30 Yu_14 second image | Addition, removal and unchanged refresh assertions |
| [new_regression_test_results.png](new_regression_test_results.png) | A p.19 Fig. 11 | Independent regression test passed |
| [post_regression_test_results.png](post_regression_test_results.png) | A p.20 bottom | Final coverage-enabled test output |
| [post_regression_jacoco_coverage.png](post_regression_jacoco_coverage.png) | A p.22 Fig. 12 | Final class coverage |
| [post_regression_method_coverage.png](post_regression_method_coverage.png) | A p.22 Fig. 13 | Final affected-method coverage |
| [commit_history.png](commit_history.png) | A p.23 Fig. 14 | Integration and regression-test commits, baseline, clean tree |

See [coverage_summary.md](coverage_summary.md) for reported test counts, commands, coverage comparisons and evidence limitations. Performance benchmarking was not conducted. No original raw execution logs or separate GitHub verification screenshot are included in this package.
