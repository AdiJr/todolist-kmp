---
paths:
  - "shared/src/**/*.kt"
  - "androidApp/src/**/*.kt"
---

# Compose and architecture

## Layers and state

- Pattern: UI (composables) -> `ViewModel` -> (later) use cases/repositories. Business logic lives in ViewModels and below, never in composables.
- A screen has a stateful wrapper and a stateless content composable:
  `MainScreen(viewModel = koinViewModel())` collects `viewStateFlow` and passes plain values and callbacks to `MainScreenContent(...)`. Previews and tests target the stateless one.
- Each ViewModel exposes one immutable `XxxViewState` data class through `viewStateFlow: StateFlow<XxxViewState>` and receives user actions as `onXxx` functions. One-off events get their own explicit mechanism, not a field in the view state.
- Collect with `collectAsStateWithLifecycle()`.

## Composables

- Every composable that emits UI takes `modifier: Modifier = Modifier` as the first optional parameter and applies it to its root. Enforced by compose-rules.
- Composable calls with two or more arguments put one argument per line (see `kotlin-conventions.md`).
- Callback parameters are present tense (`onDestinationSelect`).
- Use Material 3 components, but read design tokens only through `TidyTheme.colors` and `TidyTheme.typography`. No hard-coded colors or text styles outside `ui/theme`, and do not use `MaterialTheme.colorScheme` for design tokens.
- Add a light and dark `@Preview` for each stateless screen content composable. Previews are `private`.
- New `CompositionLocal`s are discouraged (detekt allowlist exists only for the theme ones).

## DI (Koin)

- Start Koin with `KoinApplication` inside `App()` (common code). Do not add an `Application` subclass or iOS init unless a platform context is required.
- Modules live in `di/`. Register ViewModels with `viewModelOf(::XxxViewModel)`; inject with `koinViewModel()`.
- Constructor injection only; no service locator calls (`get()`, `inject()`) inside classes.

## Resources

- Images and icons: vector XML in `commonMain/composeResources/drawable`, `ic_` prefix, loaded via `painterResource(Res.drawable.x)` and tinted by `Icon`.
- Do not add `material-icons-extended`; add a vector XML instead.
- Fonts in `composeResources/font` (variable TTFs, weights via `FontVariation.weight`), strings later in `composeResources/values/strings.xml`. Lowercase snake_case names.
