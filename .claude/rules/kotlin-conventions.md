---
paths:
  - "**/*.kt"
  - "**/*.kts"
---

# Kotlin conventions

Follow the Kotlin coding conventions and `ktlint_official` style. `./gradlew detekt` is the arbiter; it must stay at zero findings.

## Names reveal the type

A name must tell the reader what kind of thing it holds, not only what it means.

| Kind | Convention | Example |
|---|---|---|
| `StateFlow` / `SharedFlow` / `Flow` | `xxxFlow` | `viewStateFlow` |
| Value after collection (UI layer) | drop the suffix | `val viewState by viewModel.viewStateFlow.collectAsStateWithLifecycle()` |
| Compose `State<T>` kept as a state object | `xxxState` | `scrollState` |
| Boolean | `is` / `has` / `can` / `should` prefix | `isSelected`, `isDarkTheme` |
| Collections | plural, or `xxxList` / `xxxSet` / `xxxMap` / `xxxById` when ambiguous | `tasks`, `taskById` |
| Callbacks / lambdas | `onXxx`, present tense | `onDestinationSelect`, not `onDestinationSelected` |
| Units | unit suffix | `itemWidthPx`, `PillWidthDp`, `slideMillis` |
| `Job`, `Deferred`, `Channel` | `xxxJob`, `xxxDeferred`, `xxxChannel` | `refreshJob` |
| Font / color / painter resources | type suffix | `bodyFontFamily`, `contentColor` |
| `const val` | `SCREAMING_SNAKE_CASE` | `PILL_SLIDE_MILLIS` |

Also: no `_` backing properties; use explicit backing fields (see below). Classes `PascalCase`, no abbreviations except universal ones (`Px`, `Dp`, `Id`), no `Impl` suffix unless there is a real interface, no Hungarian prefixes.
Composables are `PascalCase` nouns. Preview functions end in `Preview`.

## KDoc: short, useful, no noise

- Public classes and functions get a one-line KDoc **only when the name alone does not say what they are for**. State the purpose and the contract, never the implementation (no "uses X internally", "calls Y", "backed by Z").
- Always write KDoc across multiple lines, even when it is a single sentence: `/**` and `*/` on their own lines, one sentence per ` * ` line. Never `/** text */` on one line.
  ```kotlin
  /**
   * State of the main dashboard screen.
   * Task and tag data will be added here later.
   */
  ```
- Do not restate the name (`/** Returns the name. */`, shown single-line here only as a bad example). No `@param`/`@return` unless a parameter has a non-obvious constraint or unit.
- No KDoc on overrides, private members, previews, tests, or trivial data classes and properties.
- Inline comments explain **why**, never **what**. Delete comments that narrate the code. No commented-out code, no changelog comments.
- Keep it to one or two lines. If it needs a paragraph, the design is probably wrong.

## Implementation details

- Mutable flows use explicit backing fields, not `_xxx` properties:
  ```kotlin
  val viewStateFlow: StateFlow<DashboardViewState>
      field = MutableStateFlow(DashboardViewState())
  ```
  Inside the class `viewStateFlow` is smart-cast to `MutableStateFlow` (`viewStateFlow.update { ... }`); outside it is read-only.
- A function (or constructor) with two or more parameters declares them one per line, with a trailing comma. Enforced by ktlint `FunctionSignature` in `config/detekt/detekt.yml`; `./gradlew detekt --auto-correct` fixes it.
- Calls with two or more arguments also put one argument per line, with a trailing comma. This matters most for composables. Exempt: enum entries and collection builders such as `listOf(a, b)`. ktlint cannot enforce this for call sites, so apply it by hand and in review.
- One annotation per line, stacked above the declaration. Never `@Composable @ReadOnlyComposable` on one line.
- Prefer immutability: `val`, `data class`, read-only collections in public API. Expose `StateFlow`, never `MutableStateFlow`.
- Smallest visibility that works: `private`, then `internal`; public only for real API.
- Expression bodies for one-liners, early returns over nesting, `when` over `if` chains on enums/sealed types (exhaustive, no `else` on sealed/enum).
- No `!!`. No `lateinit` for things constructor injection can provide. No wildcard imports.
- No magic numbers outside Compose UI/theme code; extract named constants.
- Coroutines: inject dispatchers where logic needs them, use structured concurrency (`viewModelScope`), never `GlobalScope`.
- No platform APIs in `commonMain`. Use `expect`/`actual` or an injected interface (see `kmp.md`).
- Keep functions small and single-purpose; split before detekt's complexity thresholds force it.
