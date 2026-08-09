# Expense Tracker Design System

The design system provides shared visual foundations for the Android and iOS
applications. It lives in `commonMain`, so feature UI uses the same colors,
typography, shapes, spacing, and reusable components on both platforms.

## Structure

```text
designsystem/
├── component/
│   └── AppButton.kt
└── theme/
    ├── AppColors.kt
    ├── AppFonts.kt
    ├── AppShapes.kt
    ├── AppSpacing.kt
    ├── AppTheme.kt
    └── AppTypography.kt
```

The Montserrat font files are stored in:

```text
shared/src/commonMain/composeResources/font/
```

Compose Multiplatform packages these resources for both Android and iOS. No
Android `Context`, Android `Typeface`, or iOS `UIFont` bridge is required.

## Applying the theme

Wrap the application content once, near the root of the shared UI:

```kotlin
@Composable
fun App() {
    ExpenseTrackerTheme {
        AppContent()
    }
}
```

`ExpenseTrackerTheme` automatically selects the light or dark color scheme from
the system setting and supplies the shared typography, shapes, and spacing.
Tests and previews can select a scheme explicitly:

```kotlin
ExpenseTrackerTheme(darkTheme = true) {
    AppContent()
}
```

## Typography

`AppFonts` maps all bundled Montserrat files into one `FontFamily`:

| Resource | Compose weight |
| --- | --- |
| `montserrat_light.ttf` | `FontWeight.Light` |
| `montserrat_regular.ttf` | `FontWeight.Normal` |
| `montserrat_medium.ttf` | `FontWeight.Medium` |
| `montserrat_semibold.ttf` | `FontWeight.SemiBold` |
| `montserrat_bold.ttf` | `FontWeight.Bold` |
| `montserrat_extrabold.ttf` | `FontWeight.ExtraBold` |

`AppTypography` applies this family to every Material 3 typography role. Feature
UI should use semantic styles rather than loading a font resource directly:

```kotlin
Text(
    text = "Recent transactions",
    style = MaterialTheme.typography.titleLarge,
)

Text(
    text = "No transactions yet",
    style = MaterialTheme.typography.bodyMedium,
)
```

Choose a role based on the text's purpose. If the visual specification changes,
update the role in `AppTypography.kt` instead of overriding it across screens.

## Colors

Use semantic colors from `MaterialTheme.colorScheme`:

```kotlin
Text(
    text = "Expense Tracker",
    color = MaterialTheme.colorScheme.onBackground,
)

Card(
    colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface,
    ),
) {
    // Content
}
```

Light and dark palettes are defined in `AppColors.kt`. Feature code should not
repeat brand color literals such as `Color(0xFF...)`.

## Spacing

The shared spacing scale is available through `MaterialTheme.spacing`:

```kotlin
Column(
    modifier = Modifier.padding(MaterialTheme.spacing.medium),
    verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.small),
) {
    // Content
}
```

Available tokens are `extraSmall`, `small`, `medium`, `large`, and `extraLarge`.
Prefer these tokens over repeated `dp` values in feature UI.

## Shapes

Use the shapes supplied by Material Theme:

```kotlin
Card(
    shape = MaterialTheme.shapes.medium,
) {
    // Content
}
```

The shared corner-radius scale is defined in `AppShapes.kt`.

## Reusable components

Place branded or behaviorally consistent components in `designsystem/component`.
Good candidates include primary buttons, amount displays, transaction cards, and
empty-state views. Avoid wrapping a Material component unless the wrapper adds a
meaningful visual or behavioral contract.

Feature UI should prefer these public components and Material theme tokens. The
underlying font resources, raw palettes, and token construction should remain
implementation details of the design system.

## Contribution guidelines

- Use `MaterialTheme.typography` instead of constructing feature-level
  `TextStyle` objects with `AppFonts`.
- Use `MaterialTheme.colorScheme` instead of raw brand colors.
- Use `MaterialTheme.spacing` for recurring layout spacing.
- Use `MaterialTheme.shapes` for component corner radii.
- Add a new token only when it represents a reusable design decision.
- Verify theme changes in both light and dark previews.
- Build Android and compile the iOS simulator target after changing shared
  resources or theme code.

Useful verification commands:

```shell
./gradlew :androidApp:assembleDebug
./gradlew :shared:compileKotlinIosSimulatorArm64
```

As the application grows, this package can be moved into a dedicated
`:core:designsystem` KMP module. Feature modules should depend on its public theme
and component APIs, not its internal token implementation.
