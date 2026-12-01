# Module-Level Regression Testing Limitation

## Observed failures
Full clients module testing was attempted on the original
baseline commit b66a8c827d before PR #13917 integration.

The test run encountered:
- UnsatisfiedLinkError involving the unavailable Conscrypt
  macOS ARM64 native library.
- SSL handshake and certificate validation failures.
- SSL connection readiness assertion failures.

## Failure analysis
These failures were observed before integration and therefore
were not introduced by PR #13917.

The Conscrypt dependency (conscrypt-openjdk-uber:2.2.1)
could not load conscrypt_openjdk_jni-osx-aarch_64.
The remaining SSL-related failures were not fully investigated.

## Decision and rationale
The full module test run was discontinued.
The existing Java 11 ARM64 environment was retained for
consistency with the earlier conventional PR #13917 analysis.

Targeted regression validation using UtilsTest was selected
instead, with identical before- and after-integration scopes.

All 46 existing baseline UtilsTest tests passed.

## Limitation
Full module-level regression validation was not completed.
The targeted results cannot establish the absence of
regressions throughout the entire clients module.
