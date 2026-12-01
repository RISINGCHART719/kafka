# Part B Final Coverage Analysis

Selected PR: #13917 (Category 2)
Measurement scope: UtilsTest
Coverage tool: JaCoCo

## Before and after LLM-assisted testing

| Metric | Pre-LLM | Post-LLM |
|---|---:|---:|
| Tests passed | 46 | 48 |
| Utils instruction coverage | 56% | 59% |
| Utils branch coverage | 61% | 62% |
| Target method instruction coverage | 0% | 72% |
| Target method branch coverage | 0% | 50% |
| Target method covered lines | 0/12 | 9/12 |

Target method:
atomicMoveWithFallback(Path, Path, boolean)

## Source-level findings

- The newly introduced WARN statement at line 932
  is fully covered.
- Successful atomic movement is covered.
- Exception suppression and propagation are covered.
- Successful non-atomic fallback and subsequent
  DEBUG logging remain uncovered.
- Only one outcome of needFlushParentDir is covered.
- The two-parameter overload achieves 100%
  instruction coverage.

## Final assessment

Both retained tests passed compilation, Checkstyle,
runtime validation, and negative validation.

Attempt 03 detected a deliberately introduced
copy-instead-of-move defect.

Attempt 07 passed with PR #13917, failed when the
change was reverted, and passed after restoration.

Coverage was measured using the same UtilsTest scope
before and after test generation.

The improvements resulted from human-assisted
LLM-generated tests, not unmodified model outputs.

Full clients module regression validation remained
limited by Conscrypt and SSL-related failures.
