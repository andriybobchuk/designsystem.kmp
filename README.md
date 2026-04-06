# designsystem.kmp

Shared Kotlin Multiplatform design system used across Bobchuk apps (**Time**, **Mooney**, and future projects). Compose Multiplatform components, theme, typography, and design tokens — change once, update everywhere.

## What's Inside

```
src/commonMain/kotlin/com/andriybobchuk/core/
├── designsystem/
│   ├── DesignSystem.kt              # Central tokens (AppDesignSystem)
│   └── components/
│       ├── AppButton.kt             # Button (5 variants, 3 sizes), FAB, IconButton
│       ├── AppCard.kt               # Card (filled/outlined/elevated), SummaryCard
│       ├── AppBottomSheet.kt        # Modal bottom sheet
│       └── MeshGradientBackground.kt # Decorative gradient blobs
├── theme/
│   ├── Color.kt                     # Light/dark color definitions
│   ├── Theme.kt                     # AppTheme() composable + Material3 schemes
│   └── Typography.kt               # Poppins font family + Material3 typography
└── presentation/
    ├── PulseAnimation.kt            # Pulsing alpha for active indicators
    └── UiText.kt                    # String/resource text abstraction
```

## Design Tokens (`AppDesignSystem`)

| Token Group | Examples |
|------------|---------|
| **Colors** | Primary, Accent, Success/Warning/Error, Surface light/dark, Divider, Disabled |
| **Typography** | Display/Headline/Title/Body/Label (S/M/L) + AmountLarge/Medium/Small |
| **Spacing** | xxs(4) xs(8) sm(12) md(16) lg(24) xl(32) xxl(48) xxxl(64) |
| **Shapes** | extraSmall(4) small(8) medium(12) large(16) extraLarge(20) full(100) |
| **Elevation** | none(0) level1-5, card(0), dialog(24), bottomSheet(16) |
| **Animation** | Fast(150ms) Medium(300ms) Slow(500ms), FadeIn/Out, Expand/Collapse |
| **ComponentHeight** | button(48) buttonSmall(36) buttonLarge(56) textField(56) appBar(56) |

## Setup

### As a git submodule (recommended)

```bash
# Add to your project
git submodule add git@github.com:andriybobchuk/designsystem.kmp.git core

# In settings.gradle.kts
include(":core")

# In your app's build.gradle.kts (commonMain.dependencies)
implementation(project(":core"))
```

### After cloning a project that uses this submodule

```bash
git submodule update --init --recursive
```

### Updating to latest

```bash
cd core
git pull origin main
cd ..
git add core
git commit -m "Update design system"
```

## Making Changes

Edit files directly in `core/` inside any consuming project, then push from there:

```bash
cd core
git add -A && git commit -m "Add new component"
git push origin main
```

Then update the submodule reference in the parent project:

```bash
cd ..
git add core
git commit -m "Update design system submodule"
```

## Component API

### AppButton
```kotlin
AppButton(text = "Start Tracking", onClick = { }, variant = ButtonVariant.PRIMARY, size = ButtonSize.MEDIUM)
AppButton(text = "Delete", onClick = { }, variant = ButtonVariant.DESTRUCTIVE, loading = isDeleting)
AppFab(onClick = { }, icon = Icons.Default.Add)
```

### AppCard
```kotlin
AppCard(variant = CardVariant.FILLED, onClick = { }) { Text("Content") }
AppSummaryCard(title = "Total Hours", value = "42.5h", trend = 12f, trendLabel = "vs last week")
```

### AppTheme
```kotlin
// Use directly
AppTheme { /* your app content */ }

// Or wrap with app-specific overrides
@Composable
fun TimeTheme(content: @Composable () -> Unit) {
    AppTheme { content() }  // add app-specific composition locals here
}
```

## Tech Stack

- Kotlin Multiplatform (Android + iOS)
- Compose Multiplatform + Material3
- Poppins font (5 weights bundled)

## Apps Using This

- [Time](https://github.com/andriybobchuk/Time) — Time tracker for overemployed professionals
- [Mooney](https://github.com/andriybobchuk/Mooney) — Personal finance app
