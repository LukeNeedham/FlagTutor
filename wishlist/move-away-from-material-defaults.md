# Move away from the Material defaults

`AppTheme` in `ui/theme/Theme.kt` wraps the UI in `MaterialTheme` and feeds it a colour scheme made from the app's colours (`toMaterialColorScheme`) and a set of shapes (`MaterialShapes`), so that Material components that are not given colours or shapes still look right.

The Theme convention ([`docs/app-conventions.md`](https://github.com/LukeNeedham/ci-workflows/blob/main/docs/app-conventions.md) in ci-workflows) says the app does not rely on Material for its look: every Material component is given its colours explicitly from `AppTheme.current`. **The goal is to delete the function that converts the app's colours into Material colours, `toMaterialColorScheme`**, and the `MaterialTheme` wrapper it feeds, so that no app needs a `toMaterial` function any more. For now they are tolerated.

A scan of the code (approximate) finds 124 Material component calls, of which about 50 do not set their own colours: `IconButton` 14 of 14, `Icon` 19 of 28, `Text` 11 of 49, `Button` 3 of 5, and one each of `TextButton`, `OutlinedButton` and `SegmentedButton`.

What to do:

1. **Give every Material component its colours explicitly** from `AppTheme.current`, as the Theme convention asks ("If a Material 3 component is used, give it its colours explicitly from the app theme. The component must not fall back to `MaterialTheme` defaults"). Shared helpers such as `appButtonColors()` and `appTextFieldColors()` keep that short; the numbers above show where the defaults are still used.
2. **Provide what the wrapper supplies besides colours**, as composition locals set from the app theme: the ripple (`LocalIndication`), the text selection colours (`LocalTextSelectionColors`), the content colour (`LocalContentColor`) and the default text style (`LocalTextStyle`).
3. **Delete the `toMaterialColorScheme` function** (in `ui/theme/Theme.kt`), which converts the app's colours (`AppThemeValues.Colors`) into a Material `ColorScheme`, together with the `MaterialShapes` it is paired with and the `MaterialTheme` wrapper in `AppTheme` (with its `@Suppress("NoMaterialTheme")`).
4. Check the previews comparison of the PR: the app should look the same.

The same goal is tracked in the wishlist of `ci-workflows` (`no-materialtheme-bridge.md`) for every app.
