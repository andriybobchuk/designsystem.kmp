# CLAUDE.md

## Project Overview

**designsystem.kmp** is a shared Kotlin Multiplatform design system used across Bobchuk apps (Time, Mooney). It provides Compose Multiplatform components, theme, typography, colors, and design tokens.

This module is consumed as a **git submodule** named `core/` in consuming projects. It does NOT build standalone — it requires a parent project's `settings.gradle.kts` to include it.

## Package: `com.andriybobchuk.core`

### Structure
- `designsystem/DesignSystem.kt` — Central `AppDesignSystem` object with all tokens
- `designsystem/components/` — Shared components (`AppButton`, `AppCard`, `AppBottomSheet`, `MeshGradientBackground`)
- `theme/Color.kt` — Light/dark color definitions
- `theme/Theme.kt` — `AppTheme()` composable with Material3 color schemes
- `theme/Typography.kt` — Poppins font family + `AppTypography()`
- `presentation/PulseAnimation.kt` — `rememberPulseAlpha()` for active indicators
- `presentation/UiText.kt` — String/resource text abstraction

### Naming Convention
All shared components use the `App` prefix: `AppButton`, `AppCard`, `AppDesignSystem`, `AppTheme`.
App-specific wrappers in consuming projects use their own prefix (e.g., `TimeButton`, `MooneyTransactionCard`).

## Consumer Apps
- **Time** (github.com/andriybobchuk/Time) — OE time tracker
- **Mooney** (github.com/andriybobchuk/Mooney) — Personal finance app

## Build
```bash
# From a consuming project root:
./gradlew :core:compileKotlinIosSimulatorArm64  # Verify compilation
```

## Rules
- **Generated resource namespace:** `mooney.core.generated.resources` (because root project is still named "Mooney" in Time's settings.gradle.kts — legacy naming)
- **Keep components generic.** No Time-specific or Mooney-specific logic in this module.
- **Font:** Poppins (5 weights bundled in composeResources/font/)
- **Theme approach:** Minimal black/white with accent color. `inverseSurface` for CTA buttons.
- Do NOT add app-specific dependencies (Room, Koin, Ktor, etc.) to this module.
