# PR #17203 — Category 4

Conventional integration evidence for Apache Kafka [PR #17203](https://github.com/apache/kafka/pull/17203), target branch `pr-17203` in RISINGCHART719/kafka.

- Upstream commit: `aaf3fc05f8e7cb6b8c79f8471f68faa3a994e1e5`
- Target baseline: `b66a8c827d6b8441a89ebf78eac38666bf0551cc`
- Manual integration commit: `ced27bf041`

## Design recovery and failure analysis

The upstream change addresses raw-type warnings in StandbyTask, StandbyTaskCreator and StandbyTaskTest. Git cherry-pick conflicted in the two production files; the test file applied automatically. Four regions concern the StandbyTask context field and accessor, and the creator's local context variable and method parameter. RePatch reported the same 2/4/18 verdict for Git-CherryPick and RePatch, with unresolved markers in both files. The detached worktree screenshot documents the intended baseline; no separate RePatch state metadata screenshot is supplied.

## Manual adaptation

The report describes retaining the private context field with wildcard generics, retaining processorContext() because ActiveTaskCreator still calls it, and adapting the creator's context declarations while preserving target logic. The manual changes were made on the original cherry-pick branch, not the RePatch output. The supplied screenshots show conflict regions, diff check, staged resolution, completed cherry-pick and successful compilation, but not a complete final code diff or direct screenshot of the accessor caller. The committed code is the authoritative source for these details.

## Validation

The source document captions record 22/22 StandbyTaskTest passes before and after integration. Terminal screenshots show successful builds and portions of passing tests rather than complete counts. Three additional existing StreamThreadTest cases passed after integration, making 25 post-integration tests across two runs. No new tests were added. See [coverage_summary.md](coverage_summary.md).

## Evidence index

Original screenshots extracted from `PR 17203 screen shots(1).docx`, in document order. Repeated conflict inspections, ChatGPT summaries, general module-level coverage views and push-verification screenshots were omitted. No original text logs were supplied in this document.

- [upstream_commit.png](upstream_commit.png) — upstream commit
- [baseline_test_results.png](baseline_test_results.png) — baseline test results
- [baseline_jacoco_generation.png](baseline_jacoco_generation.png) — baseline jacoco generation
- [baseline_class_coverage.png](baseline_class_coverage.png) — baseline class coverage
- [cherry_pick_conflicts.png](cherry_pick_conflicts.png) — cherry pick conflicts
- [cherry_pick_conflict_status.png](cherry_pick_conflict_status.png) — cherry pick conflict status
- [conflict_standby_task_field.png](conflict_standby_task_field.png) — conflict standby task field
- [conflict_standby_task_accessor.png](conflict_standby_task_accessor.png) — conflict standby task accessor
- [conflict_creator_context_variable.png](conflict_creator_context_variable.png) — conflict creator context variable
- [conflict_creator_context_parameter.png](conflict_creator_context_parameter.png) — conflict creator context parameter
- [repatch_baseline_worktree.png](repatch_baseline_worktree.png) — repatch baseline worktree
- [repatch_execution.png](repatch_execution.png) — repatch execution
- [repatch_verdict.png](repatch_verdict.png) — repatch verdict
- [repatch_result_artifacts.png](repatch_result_artifacts.png) — repatch result artifacts
- [repatch_unresolved_markers.png](repatch_unresolved_markers.png) — repatch unresolved markers
- [manual_adaptation_diff_check.png](manual_adaptation_diff_check.png) — manual adaptation diff check
- [resolved_files_staged.png](resolved_files_staged.png) — resolved files staged
- [integration_commit.png](integration_commit.png) — integration commit
- [post_adaptation_compilation.png](post_adaptation_compilation.png) — post adaptation compilation
- [post_adaptation_test_results.png](post_adaptation_test_results.png) — post adaptation test results
- [post_adaptation_class_coverage.png](post_adaptation_class_coverage.png) — post adaptation class coverage
- [additional_stream_thread_tests.png](additional_stream_thread_tests.png) — additional stream thread tests
