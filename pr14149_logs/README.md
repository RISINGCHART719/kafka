# PR #14149 — Category 3: conventional integration evidence

Repository: https://github.com/RISINGCHART719/kafka/tree/pr-14149  
Upstream: https://github.com/apache/kafka/pull/14149  
Target baseline: `b66a8c827d6b8441a89ebf78eac38666bf0551cc`  
Upstream merge: `95e1cdc4efbc720687cefad5bacd053565d03614`

## Integration and design recovery

The upstream fix restricts temporary standby assignment during cooperative rebalancing to previously owned tasks and improves logging. Git cherry-pick conflicted in StreamsPartitionAssignor.java; ClientState.java and StreamsPartitionAssignorTest.java auto-merged. Manual conflict resolution produced `faae5b0e08`. Compatibility changes (Map.Entry.comparingByKey(), older three-argument Subscription constructor and test fixtures) were committed as `64ba056ac9`. The additional retention regression test was committed as `3b953fb5d9`. These adaptation details are reported in Final Report §4.3; the supplied screenshots show the changed-file scope and commit, not the complete adaptation diff.

## RePatch comparison — important correction

The earlier experiment `repatch_cs789_pr14149` reports 2/3/198 for both Git-CherryPick and RePatch. Its screenshot does not establish the target baseline. The corrected experiment `repatch_cs789_pr14149_corrected` explicitly shows the team baseline as left_parent and the upstream merge as right_parent; both tools report **1/2/27**. The final report currently attributes 2/3/198 to the team-baseline run; revise this to 1/2/27 based on the corrected metadata and verdict screenshot. Both experiments show no improvement in the reported verdict with RePatch. Manual resolution was required. The verdicts are the RePatch comparison output, not independently computed Git metrics.

## Evidence index

Original PNGs extracted without resizing from `pr-14149 screen shots(5).docx`. Image numbers below refer to internal Word media names, not page numbers. Duplicate, explanatory ChatGPT, broad module-only coverage and GitHub push/verification screenshots were excluded.

| File | Original media | Evidence |
|---|---|---|
| [cherry_pick_conflict.png](cherry_pick_conflict.png) | image1.png | Cherry-pick of upstream 95e1cdc; StreamsPartitionAssignor.java conflict; other files auto-merged. |
| [conflict_rebalance_logging.png](conflict_rebalance_logging.png) | image3.png | First logging conflict in the Git diff. |
| [conflict_assignment_logging.png](conflict_assignment_logging.png) | image4.png | Second logging conflict in the Git diff. |
| [repatch_earlier_verdict.png](repatch_earlier_verdict.png) | image6.png | Earlier experiment: both tools 2/3/198; baseline not established by this screenshot. |
| [repatch_corrected_baseline_and_verdict.png](repatch_corrected_baseline_and_verdict.png) | image32.png | Corrected experiment metadata identifies left parent b66a8c827d and upstream 95e1cdc; both tools 1/2/27. |
| [integration_changed_files.png](integration_changed_files.png) | image8.png | Three affected Java files in integration diff statistics. |
| [integration_commit.png](integration_commit.png) | image9.png | Integration commit and branch status; untracked auxiliary diff files shown. |
| [post_integration_compilation_command.png](post_integration_compilation_command.png) | image11.png | Production and test compilation command. |
| [post_integration_compilation_result.png](post_integration_compilation_result.png) | image12.png | Successful Gradle compilation output accompanying command. |
| [post_integration_test_results.png](post_integration_test_results.png) | image18.png | Successful targeted coverage-enabled test execution; tail of output. |
| [post_integration_class_coverage.png](post_integration_class_coverage.png) | image20.png | Class-level coverage, 85% instructions and 82% branches. |
| [post_integration_method_coverage.png](post_integration_method_coverage.png) | image22.png | Method-level report including buildStandbyTaskMap(). |
| [uncovered_standby_task_path.png](uncovered_standby_task_path.png) | image24.png | Source-level uncovered conditional path used to motivate new test. |
| [adaptation_staged_changes.png](adaptation_staged_changes.png) | image25.png | Two intended Java files staged; whitespace check. |
| [adaptation_commit.png](adaptation_commit.png) | image26.png | Compatibility adaptation commit 64ba056ac9. |
| [codescene_code_health.png](codescene_code_health.png) | image28.png | CodeScene file-level code health. |
| [codescene_code_violations.png](codescene_code_violations.png) | image29.png | Critical and advisory code-health violations. |
| [codescene_complexity_trend.png](codescene_complexity_trend.png) | image30.png | CodeScene complexity trend. |
| [codescene_change_coupling.png](codescene_change_coupling.png) | image31.png | CodeScene change coupling with tests and ClientState. |
| [baseline_class_coverage.png](baseline_class_coverage.png) | image35.png | Baseline package report, StreamsPartitionAssignor 86%/84%. |
| [baseline_method_coverage.png](baseline_method_coverage.png) | image36.png | Baseline class method listing; affected implementation not directly comparable. |
| [post_regression_test_results.png](post_regression_test_results.png) | image51.png | Successful targeted test rerun; output tail, not complete counts. |
| [post_regression_class_and_method_coverage.png](post_regression_class_and_method_coverage.png) | image58.png | Final class total 86%/83%; buildStandbyTaskMap 100%/87%. |
| [regression_test_draft_code_part1.png](regression_test_draft_code_part1.png) | image64.png | Pre-cleanup regression diff: test declaration and setup. |
| [regression_test_draft_code_part2.png](regression_test_draft_code_part2.png) | image65.png | Pre-cleanup regression diff: topology and subscriptions. |
| [regression_test_draft_code_part3.png](regression_test_draft_code_part3.png) | image66.png | Pre-cleanup regression diff: assignment and assertions; temporary debug statements still present. |
| [regression_test_commit.png](regression_test_commit.png) | image70.png | Final regression commit after cleanup, 3b953fb5d9. |

## Limitations

- The baseline exact test count and a dedicated baseline test-result screenshot are not established by the supplied figures. The final report documents baseline testing.
- The post-integration and final test-result screenshots show successful build tails; the complete counts (180 passed; then 181 passed, 2 skipped, 0 failed) are reported in the final report, not independently visible in these tails.
- Regression code images are pre-cleanup diffs; final commit is the authoritative code. No complete final adaptation diff or raw test logs were supplied in this screenshot document.
- Coverage results are targeted, not proof of full Streams module validation. The screenshot document describes broader test failures during report generation and subsequent targeted reruns; original broad failure logs are not included.

See [coverage_summary.md](coverage_summary.md) for validation details.
