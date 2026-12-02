# PR #13887 — Category 4 evidence

Upstream: https://github.com/apache/kafka/pull/13887  
Merge: `af678a563d9b89e8bd87f77d400b693bd47829c4`  
Target: `b66a8c827d6b8441a89ebf78eac38666bf0551cc`; branch `pr-13887`.

## Diagnosis and manual adaptation
Git cherry-pick encountered a content conflict in KafkaEventQueueTest and a modify/delete conflict in MetadataVersion. The target lacks the upstream helper and MetadataVersion; BaseHashTableTest resides in metadata. RePatch was rerun against the controlled baseline: both Git-CherryPick and RePatch verdicts are `1/1/171`. The earlier Intermediate Report run used a different revision and is retained only for its conflict/replay analysis, not as the controlled comparison. The controlled result corrects applicable names but also retains conflict markers and introduces an unnecessary MetadataVersion enum. It was not adopted wholesale.

Manual changes were limited to the event queue test method and queue label (`a32377760f`) and relocated hash table test method (`3c233e593f`). No helper or enum was introduced. Existing assertions were preserved.

## Evidence index
- [upstream_commit.png](upstream_commit.png) — Intermediate Report, PR #13887 section; embedded image 1 in selected section.
- [upstream_code_diff.png](upstream_code_diff.png) — Intermediate Report, PR #13887 section; embedded image 2 in selected section.
- [target_missing_helper.png](target_missing_helper.png) — Intermediate Report, PR #13887 section; embedded image 3 in selected section.
- [target_file_relocation_and_absence.png](target_file_relocation_and_absence.png) — Intermediate Report, PR #13887 section; embedded image 4 in selected section.
- [cherry_pick_conflicts.png](cherry_pick_conflicts.png) — Intermediate Report, PR #13887 section; embedded image 6 in selected section.
- [repatch_earlier_conflict_analysis.png](repatch_earlier_conflict_analysis.png) — Intermediate Report, PR #13887 section; embedded image 7 in selected section.
- [repatch_controlled_verdict.png](repatch_controlled_verdict.png) — final screenshot document; embedded image 1 in selected section.
- [repatch_baseline_metadata.png](repatch_baseline_metadata.png) — final screenshot document; embedded image 2 in selected section.
- [repatch_diff_stat.png](repatch_diff_stat.png) — final screenshot document; embedded image 3 in selected section.
- [repatch_changed_files.png](repatch_changed_files.png) — final screenshot document; embedded image 5 in selected section.
- [repatch_hash_table_correction.png](repatch_hash_table_correction.png) — final screenshot document; embedded image 6 in selected section.
- [repatch_event_queue_correction.png](repatch_event_queue_correction.png) — final screenshot document; embedded image 8 in selected section.
- [repatch_unresolved_markers.png](repatch_unresolved_markers.png) — final screenshot document; embedded image 9 in selected section.
- [repatch_metadata_inspection_command.png](repatch_metadata_inspection_command.png) — final screenshot document; embedded image 10 in selected section.
- [repatch_unnecessary_metadata_enum.png](repatch_unnecessary_metadata_enum.png) — final screenshot document; embedded image 11 in selected section.
- [manual_event_queue_diff.png](manual_event_queue_diff.png) — Intermediate Report, PR #13887 section; embedded image 9 in selected section.
- [event_queue_adaptation_commit.png](event_queue_adaptation_commit.png) — Intermediate Report, PR #13887 section; embedded image 10 in selected section.
- [manual_hash_table_diff.png](manual_hash_table_diff.png) — final screenshot document; embedded image 13 in selected section.
- [hash_table_adaptation_commit.png](hash_table_adaptation_commit.png) — final screenshot document; embedded image 15 in selected section.
- [baseline_hash_table_tests.png](baseline_hash_table_tests.png) — Intermediate Report, PR #13887 section; embedded image 11 in selected section.
- [initial_spotbugs_limitation.png](initial_spotbugs_limitation.png) — Intermediate Report, PR #13887 section; embedded image 12 in selected section.
- [post_adaptation_event_queue_targeted_tests.png](post_adaptation_event_queue_targeted_tests.png) — Intermediate Report, PR #13887 section; embedded image 13 in selected section.
- [post_adaptation_hash_table_targeted_tests.png](post_adaptation_hash_table_targeted_tests.png) — final screenshot document; embedded image 14 in selected section.
- [post_adaptation_metadata_module_tests.png](post_adaptation_metadata_module_tests.png) — final screenshot document; embedded image 17 in selected section.
- [post_adaptation_server_common_module_tests.png](post_adaptation_server_common_module_tests.png) — final screenshot document; embedded image 19 in selected section.
- [baseline_event_queue_coverage.png](baseline_event_queue_coverage.png) — final screenshot document; embedded image 26 in selected section.
- [baseline_hash_table_coverage.png](baseline_hash_table_coverage.png) — final screenshot document; embedded image 28 in selected section.
- [post_adaptation_event_queue_coverage.png](post_adaptation_event_queue_coverage.png) — final screenshot document; embedded image 22 in selected section.
- [post_adaptation_hash_table_coverage.png](post_adaptation_hash_table_coverage.png) — final screenshot document; embedded image 24 in selected section.

## Limitations
The baseline event queue count (8/8) is reported in the Intermediate Report but no dedicated original baseline test-output image was found in these two documents. Baseline hash table output shows six passes. Initial event queue validation stopped at SpotBugs; the subsequent targeted run excluded that task and succeeded. Later module runs show successful builds. The metadata module screenshot shows only the tail of the output, not a complete module test count. No original text logs are supplied. Coverage screenshots are separately labeled by stage in the final screenshot document; they do not independently encode revisions or exact test filters. No new tests were added for these spelling corrections.
