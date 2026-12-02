# PR #14177 — Category 4 conventional integration evidence

- Upstream: https://github.com/apache/kafka/pull/14177
- Upstream merge: `28858f3a3e2e6a8499944344b270bf33ca116503`
- Target: `RISINGCHART719/kafka`, branch `pr-14177`, baseline `b66a8c827d6b8441a89ebf78eac38666bf0551cc`.
- Manual integration: `8bb092204d` (one test file, 26 insertions and 12 deletions).

## Design and integration

The upstream fix moves parallel-capable registration into static initializers to avoid intermittent synchronization-test deadlocks. The target uses overridden creation methods rather than the upstream ClassLoaderFactory architecture. Both tools left one conflict in SynchronizationTest.java; the controlled RePatch verdict table reports 1/1/53 for both Git-CherryPick and RePatch. The initial baseline mismatch was corrected before the experiment; the result parent and direct file comparison support the controlled comparison. The direct diff shows only a conflict-marker label difference. Manual adaptation continued from Git cherry-pick, preserving List<String> pluginPaths, super(pluginPaths), and the overridden creation methods, while adopting static nested helpers, static registration and explicit breakpoint dependencies. No production code was changed.

## Validation

Both existing SynchronizationTest methods passed before and after adaptation. No additional regression tests were added. See coverage_summary.md. Passing targeted tests does not establish that all intermittent failures have been eliminated. The complete runtime suite was not rerun. CodeScene file-level health remained 9.53/10 (healthy); the pre-existing printStacktrace() Bumpy Road and Complex Method findings were left outside the scope of the change. CodeScene screenshots do not independently establish the exact analyzed revision.

## Figure index

Original embedded PNGs from PR 14177 screen shots.docx, with descriptive filenames. Image entry numbers below are 1-based in document order. Excluded ChatGPT summaries, redundant figures, routine remote verification and separate LLM experiments. The GitHub code diff excerpt is retained for its actual adaptation evidence rather than remote verification; it is not the complete final diff. The manual adaptation diff-check screenshot precedes staging and still shows UU in the index; the subsequent staged screenshot documents resolution.

| Figure | Source entry | Evidence |
|---|---:|---|
| `upstream_commit.png` | 28 | Upstream commit and change statistics |
| `baseline_test_results.png` | 15 | Both baseline synchronization tests pass |
| `baseline_jacoco_execution_data.png` | 18 | Baseline test.exec exists |
| `baseline_jacoco_generation.png` | 21 | Baseline report generation |
| `baseline_class_coverage.png` | 25 | Baseline isolation class coverage |
| `cherry_pick_conflict.png` | 35 | Cherry-pick content conflict |
| `git_conflict_target_design.png` | 38 | Target override and constructor architecture |
| `git_conflict_upstream_factory.png` | 39 | Incoming factory and static helper |
| `git_conflict_constructor.png` | 40 | Incoming superclass constructor and breakpoint |
| `repatch_initial_baseline_mismatch.png` | 44 | Initial comparison identifies mismatched revision; not final experiment |
| `repatch_baseline_correction.png` | 46 | RePatch checkout corrected to team baseline |
| `repatch_clean_baseline.png` | 49 | Clean detached target before execution |
| `repatch_execution_and_verdict.png` | 52 | Controlled experiment; both verdicts 1/1/53 |
| `repatch_result_parent.png` | 56 | Result commit and parent revision |
| `repatch_conflict_factory.png` | 60 | Unresolved factory conflict |
| `repatch_conflict_and_plugin_registration.png` | 61 | Remaining conflict and applied plugin helper registration |
| `repatch_plugin_constructor.png` | 62 | Applied plugin helper constructor dependency |
| `git_repatch_direct_comparison.png` | 128 | Direct diff differs only in conflict-marker label |
| `manual_adaptation_diff_check.png` | 75 | Working-tree diff check and stat; index still unmerged at this stage |
| `manual_adaptation_staged.png` | 98 | Staged adaptation and status |
| `manual_adaptation_partial_code_diff.png` | 113 | Committed code diff excerpt: setup dependency injection and static helper; not a standalone remote verification figure |
| `post_adaptation_test_results.png` | 77 | Both targeted tests pass after adaptation |
| `post_adaptation_jacoco_generation.png` | 81 | Final report generation |
| `post_adaptation_class_coverage.png` | 85 | Final isolation class coverage |
| `integration_commit_and_parent.png` | 104 | Final local commit, parent and status |
| `baseline_codescene_file_health.png` | 3 | Baseline file health |
| `baseline_codescene_bumpy_road.png` | 10 | Pre-existing Bumpy Road finding |
| `baseline_codescene_complex_method.png` | 11 | Pre-existing Complex Method finding |
| `post_adaptation_codescene_file_health.png` | 117 | Post-adaptation file health |
| `post_adaptation_codescene_findings.png` | 124 | Post-adaptation detailed findings |
