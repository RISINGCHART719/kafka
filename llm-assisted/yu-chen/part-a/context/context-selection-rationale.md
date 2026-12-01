# PR #14177 - Context Selection Rationale

## Source-target design divergence

The upstream version uses `ClassLoaderFactory` to create the synchronized class loaders. Its delegating class loader constructor accepts a `ClassLoader parent`.

The target version creates class loaders through overridden methods in `Plugins` and `DelegatingClassLoader`. Its delegating class loader constructor accepts `List<String> pluginPaths`. No `ClassLoaderFactory` file was found in the target isolation package.

Both target production class loaders already register as parallel capable through static initializers, while the synchronized test helpers use instance initializers.

## Selected context

- `upstream-patch.diff`: Contains the original three patch hunks and establishes the behavioral intent.
- `target-local-context.java`: Contains 90 original source lines selected from the 471-line target file. Includes breakpoint declarations, `setup()`, relevant `Breakpoint` declarations, and both synchronized class-loader implementations.
- `target-api-signatures.txt`: Contains relevant target constructors, creation methods, and superclass registration blocks to establish available APIs.

## Deliberately excluded context

- Complete Kafka source files.
- Unrelated test method implementations.
- Internal breakpoint barrier-management logic.
- Unrelated production-code implementations.
- RePatch logs and unrelated refactoring records.
- Previously completed manual integration.

These materials were excluded because they are not necessary for the initial adaptation attempt or, in the case of the previous manual integration, could compromise the independence of the LLM experiment.

## Reengineering pattern

Refactor to Understand (OORP, p.127):The prior design recovery and focused source-code inspection informed the selection of relevant context. Understanding the source-target architectural divergence allowed us to provide focused code excerpts rather than entire source files.
