---
paths:
  - "**/src/*Test/**"
  - "**/*Test.kt"
---

# Testing

**All logic must be covered by unit tests.** If you add or change behavior in a ViewModel, mapper, reducer, use case, repository, formatter or any non-trivial function, add or update tests in the same change. Untested logic is unfinished work.

Not required: pure layout composables with no logic, theme token definitions, DI module wiring, generated code.

## Where and how

- Put tests in `shared/src/commonTest/kotlin`, mirroring the production package, so they run on every target. Use `androidHostTest` or `iosTest` only for platform-specific code.
- Framework: `kotlin.test` (`@Test`, `assertEquals`, `assertTrue`, ...). Add libraries only when a test needs them, through the version catalog:
  `kotlinx-coroutines-test` for suspend or `viewModelScope` logic (`runTest`, `Dispatchers.setMain`) and `turbine` for flow emissions.
- Prefer hand-written fakes over mocking libraries. Inject fakes through constructors.
- Name tests `subject_condition_expectedResult` (e.g. `onDestinationSelect_sameDestinationTwice_keepsViewStateUnchanged`). Underscores are allowed in test names only.
- Structure each test as arrange, act, assert, separated by blank lines. One behavior per test.
- Tests must be deterministic: no real time, network, randomness or shared mutable state between tests. Create the subject per test (a new instance per test method).
- Assert on observable state (`viewStateFlow.value`, emitted values, returned results), not on implementation details.
- Cover the edge cases: empty, duplicate, boundary, error paths.
- Tests follow the same naming rules as production code and must pass `./gradlew detekt`.

## Run

```bash
./gradlew :shared:testAndroidHostTest          # fast JVM run of commonTest
./gradlew :shared:iosSimulatorArm64Test        # when an iOS simulator is available
```

Do not delete or weaken a failing test to get green; fix the cause or ask.
