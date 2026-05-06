# Smart Mirror - Skincare Intake Form

Multi-step dermatologist onboarding form for a smart mirror Android app.

## Tech Stack
- **Kotlin + Jetpack Compose** with Material 3 dark theme
- **Room DB** for local persistence
- **MVVM** architecture
- **D-pad navigation** — designed for smart mirror with no touchscreen

## Input Types
- **Single select** — vertical card list, one selection
- **Multi-select** — vertical card list, multiple selections with checkmarks
- **Dropdown** — Material 3 `ExposedDropdownMenuBox`
- **Text input** — `OutlinedTextField`
- **Image + thumbnail** — card with leading thumbnail image
- **Image + hero** — large image above with text cards below (image updates based on selection)

## Form Structure
4 steps, 7 questions total:
1. **Skin Profile** — primary concern (single select), skin type (image thumbnail)
2. **Current Routine** — products used (multi-select), routine frequency (dropdown)
3. **Skin Conditions** — problem areas (image hero), allergies (text input)
4. **Goals** — desired outcome (single select)

## D-pad Navigation
- **Up/Down** — move focus between option cards
- **Center click** — select/toggle the focused card
- Focus indicator: highlighted border on the focused element
- Auto-focus lands on the first option when a new question appears

## Layout
Form content occupies the left half of the screen. The right half stays dark (smart mirror display area).

## Key Files
| File | Purpose |
|------|---------|
| `domain/model/SampleFormData.kt` | All form questions and options — edit here to change content |
| `viewmodel/IntakeFormViewModel.kt` | Form state, navigation, validation |
| `ui/components/OptionCard.kt` | Core selectable card component with D-pad focus |
| `ui/screens/IntakeFormScreen.kt` | Main screen that dispatches question types |
| `ui/theme/Color.kt` | Dark theme color palette |

## Building
Open in Android Studio and run on an Android TV emulator (has built-in D-pad remote) or a standard emulator with keyboard arrows.

## Notes for Developer
- Placeholder vector drawables are included for skin type icons and face zone diagrams — replace with real assets
- Text input on a D-pad-only device may need a custom on-screen keyboard
- Test `ExposedDropdownMenuBox` D-pad behavior on target hardware — may need a custom card-list fallback
- The `onExit` callback in `IntakeFormScreen` is a no-op — wire to your main mirror screen
