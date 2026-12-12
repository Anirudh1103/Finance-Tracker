# Copilot review instructions

When reviewing changes in this repository, prioritize correctness, security, data integrity, and user impact. Report actionable findings with the affected file and lines, explain the scenario and impact, and suggest a focused fix. Do not report style preferences as defects.

## Kotlin and Android

- Follow idiomatic Kotlin: prefer immutable values, clear null handling, small cohesive functions, and the repository's existing naming and formatting conventions.
- Check Android lifecycle and configuration changes, correct state ownership, and accessibility when reviewing UI changes.
- For Jetpack Compose, keep composables side-effect-light, hoist state to the right owner, use stable keys for lazy lists, and use `remember`, `derivedStateOf`, and effects only with correct keys and lifecycle semantics. Flag unnecessary recomposition or expensive work on the main thread.
- Preserve MVVM and Clean Architecture boundaries. Keep presentation logic in ViewModels, domain rules in appropriate domain components, and persistence or network details behind data-layer abstractions. Avoid leaking Android framework types into domain logic.

## Concurrency and persistence

- Review coroutine scope ownership, cancellation, dispatcher selection, exception propagation, and structured concurrency. Work tied to a screen should respect its lifecycle and should not outlive its owner unintentionally.
- Check Flow collection for lifecycle awareness, cancellation, buffering, replay, and sharing behavior. UI collection should use lifecycle-aware APIs where appropriate.
- For Room changes, check schema and migration correctness, transaction boundaries, query consistency, foreign keys, and invalidation behavior. Preserve data across upgrades and avoid partially applied multi-step updates.
- Look for memory leaks, retained references to Activities or Views, unclosed resources, unbounded collections, redundant work, and performance regressions in database or UI paths.

## Security and financial data

- Identify injection, unsafe deserialization, insecure storage or transport, weak authentication or authorization checks, and accidental exposure of secrets.
- Treat balances, transactions, account identifiers, and other financial or personal data as sensitive. Minimize collection and retention, protect data at rest and in transit, and never place sensitive values in logs, analytics, crash reports, screenshots, or user-visible error messages.
- Check that errors do not reveal credentials, tokens, internal implementation details, or sensitive transaction data.

## Reliability and tests

- Check that errors are handled at the right boundary, surfaced to users in a safe and useful way, and do not silently corrupt or discard financial data. Avoid swallowing exceptions or presenting success after a failed operation.
- Assess unit and integration test coverage for changed behavior, including coroutine and Flow edge cases, Room migrations and transactions, failure paths, and relevant lifecycle transitions.
- Call out regression risks in existing flows and require focused tests for bug fixes or behavior changes where practical. Prefer deterministic unit tests for domain and ViewModel logic, with integration tests for persistence contracts.
