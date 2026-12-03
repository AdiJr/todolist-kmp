# TodoListKmp

A Todoist-inspired task app ("Tidy") built with Kotlin Multiplatform and Compose Multiplatform, targeting Android and iOS.
UI design source: https://claude.ai/artifact/LmQmfgoqSdhkfqGiU4TB4T (tokens already ported to `ui/theme`).

Scoped rules live in `.claude/rules/` and load automatically for matching files:
- `kotlin-conventions.md`: naming, KDoc, style (all Kotlin).
- `compose-and-architecture.md`: UI, state, DI, resources (`shared/src/**`).
- `testing.md`: unit test requirements (test source sets).
- `kmp.md`: multiplatform and Gradle specifics.

## Layout

- `shared/`: all app code. Package `com.adijr.todolist`. `commonMain` holds UI, ViewModels, DI. `iosMain` only has the iOS entry point.
- `androidApp/`: thin Android shell (`MainActivity` calls `App()`).
- `iosApp/`: thin SwiftUI shell hosting the Compose view controller.
- `config/detekt/detekt.yml` and `.editorconfig`: lint and format rules. Treat them as the source of truth.

## Commands (run before declaring work done)

```bash
./gradlew detekt                      # lint + ktlint formatting; add --auto-correct to fix formatting
./gradlew :shared:testAndroidHostTest # unit tests (commonTest runs here on the JVM)
./gradlew :androidApp:assembleDebug :shared:compileKotlinIosSimulatorArm64   # both platforms must compile
```

Never claim something compiles or passes without running the matching command. Report failures verbatim.

## Working agreements

- Keep changes small and focused. No drive-by refactors, no speculative abstractions, no unused code or dependencies.
- Linting uses detekt 2.x (`dev.detekt`) with the ktlint wrapper. Do not downgrade it to 1.x.
- Do not suppress detekt or ktlint findings (`@Suppress`, baseline files) to get green. Fix the code, or change `config/detekt/detekt.yml` only when the rule is wrong for this project, and say why.
- All logic is covered by unit tests (see `.claude/rules/testing.md`). New logic without tests is unfinished.
- Dependencies: add through `gradle/libs.versions.toml` only, latest stable versions. Verify the version exists on Maven Central or Google Maven rather than guessing. Remove a library when its last use goes away.
- Do not commit, push, or open PRs unless asked.
- Ask before downloading files. State filename, source and size.
