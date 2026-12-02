# PR #13917 — Category 2 conventional integration evidence

- Upstream: https://github.com/apache/kafka/pull/13917
- Team branch: `pr-13917` in `RISINGCHART719/kafka`
- Target baseline: `b66a8c827d`
- Integration: `d9457524f1` (clean cherry-pick; no production adaptation; RePatch not used)
- Initial regression tests: `34b77c33c1`
- Additional regression tests and test configuration: `7c805d80ba`

The upstream change logs an atomic move failure at WARN with the original exception before retrying a non-atomic move. Successful fallback remains logged at DEBUG. Four conventional regression tests cover successful movement, missing-source failure, WARN logging and successful fallback. Log4j test compile dependency and Checkstyle ImportControl suppression support the added logging test. The final targeted execution passed all four tests.

## Screenshot index

A = `intermediate report screen shot(6).docx`; C = `pr-13917 new screen shots(1).docx`. The PR #13917 section of `CS789 Group2 Intermediate Report(7).docx` was also screened; its repeated images were excluded in favor of higher-resolution originals from A. No other PRs, ChatGPT summary screenshots, GitHub verification images or LLM Part B artifacts are included.

| File | Source | Evidence |
|---|---|---|
| `upstream_code_diff.png` | A, p.27, Fig.21 | Upstream commit and logging diff |
| `baseline_test_results.png` | A, p.27, Fig.22 | Existing UtilsTest passes |
| `baseline_jacoco_coverage.png` | A, p.30, Fig.24 | Baseline method 0%/0% |
| `cherry_pick_result.png` | A, p.31, Fig.25 | Clean cherry-pick and integration history |
| `post_integration_compilation.png` | A, p.31, bottom | Successful clients compilation |
| `post_integration_test_results.png` | A, p.32, Fig.26 | Existing UtilsTest passes after integration |
| `post_integration_jacoco_coverage.png` | A, p.33, Fig.27 | Method 0%/0% after integration |
| `full_clients_test_limitation.png` | A, p.28, lower terminal | Broader clients run failed; cause not established by this image |
| `initial_regression_tests_code.png` | A, p.42, second image | Successful-move and missing-source tests |
| `atomic_move_success_test_results.png` | A, p.37, Fig.29 | First test passes independently |
| `first_regression_jacoco_coverage.png` | A, p.38, Fig.30 | Method 22%/50% |
| `missing_source_test_results.png` | A, p.40, Fig.31 | Missing-source test passes independently |
| `two_regression_tests_results.png` | A, p.40, Fig.32 | Both initial targeted tests pass |
| `two_regression_tests_jacoco_coverage.png` | A, p.41, Fig.33 | Method 63%/50% |
| `initial_commit_history.png` | A, p.42, bottom | Baseline, integration, initial test commit |
| `log4j_and_checkstyle_adjustments.png` | C, p.3, top | Test dependency and import-control suppression diff |
| `warn_logging_test_code_part1.png` | C, p.4, top | WARN test setup |
| `warn_logging_test_code_part2.png` | C, p.4, middle | Appender, assertions and cleanup |
| `warn_logging_test_results.png` | C, p.1, top | WARN test passes with Checkstyle tasks |
| `non_atomic_fallback_test_code.png` | C, p.4, bottom | WARN cleanup continuation and fallback test |
| `non_atomic_fallback_test_results.png` | C, p.1, bottom | Fallback test passes with Checkstyle tasks |
| `four_regression_tests_results.png` | C, p.2, top | All four targeted tests pass |
| `final_jacoco_coverage.png` | C, p.2, bottom | Method 91%/50% |
| `final_regression_test_commit.png` | C, p.5, top | Final local commit and changed files |

## Limitations

Some terminal images show only the tail of the existing UtilsTest runs. Exact baseline and post-integration test counts are not independently established by them. The broader clients test run failed; the Intermediate Report identifies a macOS Conscrypt native-library issue, but the selected screenshot does not establish the cause of every failure. The final run is four targeted regression tests, not the full UtilsTest or clients suite. Coverage scope varies across stages; see coverage_summary.md. No raw execution logs were supplied in these three documents.
