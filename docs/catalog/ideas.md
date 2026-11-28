# Component Idea Backlog

> A prioritized map of what is worth building on top of JavaFX. The point is not to rebuild the ecosystem — it is to identify the components that are (a) missing or weak in the built-ins, (b) not covered well by a maintained library, and (c) valuable across applications.

**Scoring**

- **Impact (1–5):** how often a typical business/desktop app needs it.
- **Effort:** `S` ≈ days, `M` ≈ weeks, `L` ≈ months.
- **Built-in?** ✅ yes, ⚠️ partial, ❌ no.
- **Existing:** the closest library/component, if any.

---

## Tier 0 — Foundations (build these first)

These make every later component cheaper. They are infrastructure, not widgets.

| # | Component | Family | Built-in? | Existing | Effort | Impact | Notes |
|---|---|---|---|---|---|---|---|
| 1 | `ThemeManager` | Foundation | ⚠️ | AtlantaFX, JMetro | M | 5 | Light/dark/system, accent tokens, live switch, persistence |
| 2 | `DesignTokens` | Foundation | ⚠️ | AtlantaFX | M | 5 | CSS variables for color, spacing, radius, typography, elevation |
| 3 | `IconRegistry` | Foundation | ❌ | Ikonli | S | 5 | One API over icon fonts/SVG; size/color tokens; no per-icon imports |
| 4 | `NotificationCenter` / `ToastHost` | Feedback | ❌ | ControlsFX, GemsFX | M | 5 | Queue, stacking, positions, actions, persistence, a11y |
| 5 | `DialogService` | Dialogs | ⚠️ | ControlsFX | S | 5 | Promise-like confirm/prompt/error; owner/modality; async |
| 6 | `FormField<T>` | Forms | ❌ | FormsFX | M | 5 | Label + control + help + error + required marker; bound to a property |
| 7 | `ValidationSupport` | Forms | ❌ | ValidatorFX | S | 5 | Validation state, message, decoration, focus-first-error |
| 8 | `EmptyState` | Feedback | ❌ | — | S | 4 | Graphic, title, description, primary/secondary actions |
| 9 | `Skeleton` / `Shimmer` | Feedback | ❌ | GemsFX | S | 4 | Text/circle/rect shapes; reduced-motion aware |
| 10 | `BusyOverlay` | Feedback | ❌ | GemsFX | S | 4 | Scrim, progress, cancel, message; blocks input |
| 11 | `AsyncButton` | Inputs | ❌ | — | S | 5 | Idle/loading/success/error; disable while running; cancel |
| 12 | `AccessibilityKit` | Foundation | ⚠️ | — | M | 4 | Roles, focus order, reduced motion, high contrast, screen-reader text |

---

## Tier 1 — Everyday app components

The components a CRUD/business app reaches for weekly.

| # | Component | Family | Built-in? | Existing | Effort | Impact | Notes |
|---|---|---|---|---|---|---|---|
| 13 | `SearchField` | Inputs | ⚠️ | GemsFX, ControlsFX | S | 5 | Debounce, clear, icon, suggestions, recent, keyboard nav |
| 14 | `TagField` / `TokenField` | Inputs | ❌ | GemsFX `TagsField` | M | 5 | Chips, autocomplete, paste-multi, duplicates, validation |
| 15 | `PasswordFieldEx` | Inputs | ❌ | GemsFX | S | 4 | Reveal, strength meter, caps-lock warning, rules |
| 16 | `NumberField` | Inputs | ⚠️ | — | S | 5 | Locale, min/max, step, grouping, empty state |
| 17 | `CurrencyField` | Inputs | ❌ | — | S | 4 | Locale currency, negative/parentheses, precision |
| 18 | `PercentField` | Inputs | ❌ | — | S | 3 | 0–100 vs 0–1, locale, precision |
| 19 | `MaskedField` | Inputs | ❌ | — | M | 4 | Phone/SSN/date masks, paste, validation |
| 20 | `PhoneField` | Inputs | ❌ | PhoneNumberFX | M | 3 | Country codes, formatting, E.164 |
| 21 | `EmailField` | Inputs | ❌ | GemsFX | S | 3 | Validation, multiple addresses, suggestions |
| 22 | `OTPField` / `PinField` | Inputs | ❌ | — | S | 3 | Auto-advance, paste, backspace, accessibility |
| 23 | `KeyCaptureField` | Inputs | ❌ | — | M | 3 | Shortcut capture, modifiers, conflicts |
| 24 | `ColorField` | Inputs | ⚠️ | `ColorPicker`, PickerFX | M | 3 | Palette, recent, alpha, hex, eyedropper |
| 25 | `FontField` | Inputs | ❌ | ControlsFX `FontSelector` | S | 2 | Preview, categories, search |
| 26 | `IconField` | Inputs | ❌ | Ikonli | S | 2 | Search, categories, preview |
| 27 | `EmojiPicker` | Inputs | ❌ | — | M | 2 | Categories, search, recent |
| 28 | `RatingField` | Inputs | ❌ | ControlsFX `Rating` | S | 3 | Half stars, read-only, keyboard |
| 29 | `RangeSlider` | Inputs | ❌ | ControlsFX | S | 3 | Two thumbs, labels, snap |
| 30 | `DateRangePicker` | Date/time | ❌ | GemsFX | M | 5 | Two calendars, hover range, presets, min/max |
| 31 | `TimePicker` | Date/time | ❌ | GemsFX, JFXtras `LocalTimePicker` | S | 4 | 12/24h, seconds, step, parsing |
| 32 | `DateTimePicker` | Date/time | ❌ | — | S | 4 | Combined date + time, time zones |
| 33 | `MonthPicker` | Date/time | ❌ | GemsFX | S | 3 | Month grid, year navigation |
| 34 | `YearPicker` | Date/time | ❌ | GemsFX | S | 3 | Decade grid |
| 35 | `DurationPicker` | Date/time | ❌ | GemsFX | S | 3 | H/M/S spinners, ISO-8601 |
| 36 | `TimeRangePicker` | Date/time | ❌ | GemsFX | S | 3 | Start/end, overnight, validation |
| 37 | `TimeZonePicker` | Date/time | ❌ | — | S | 3 | Search, offsets, favorites |
| 38 | `CronExpressionEditor` | Date/time | ❌ | — | M | 2 | Presets, validation, next-run preview |
| 39 | `SearchableComboBox` | Selection | ❌ | ControlsFX, GemsFX | S | 4 | Filter, keyboard, clear |
| 40 | `MultiSelectComboBox` | Selection | ❌ | ControlsFX `CheckComboBox` | M | 4 | Checkboxes, select-all, chips |
| 41 | `CheckListView` | Selection | ❌ | ControlsFX | S | 3 | Select-all, indeterminate |
| 42 | `DualList` / `TransferList` | Selection | ❌ | ControlsFX `ListSelectionView` | M | 3 | Search, reorder, transfer |
| 43 | `SegmentedControl` | Selection | ❌ | ControlsFX | S | 3 | Toggle group styling, icons |
| 44 | `ToggleSwitch` | Selection | ❌ | ControlsFX | S | 3 | Labels, sizes, a11y |
| 45 | `BreadcrumbBar` | Navigation | ❌ | ControlsFX | S | 3 | Overflow, icons, navigation |
| 46 | `Stepper` | Navigation | ❌ | MaterialFX, GemsFX | M | 4 | Horizontal/vertical, states, connectors |
| 47 | `InfoBar` / `Banner` | Feedback | ❌ | ControlsFX `NotificationPane` | S | 4 | Severity, actions, dismiss, stacking |
| 48 | `ConfirmDialog` | Dialogs | ⚠️ | — | S | 4 | Destructive styling, “don’t ask again”, async |
| 49 | `ProgressDialog` | Dialogs | ❌ | ControlsFX | S | 4 | Determinate/indeterminate, cancel, details |
| 50 | `Wizard` | Dialogs | ❌ | ControlsFX (older), or build | L | 4 | Steps, validation, branching, persistence |
| 51 | `Popover` | Overlays | ❌ | ControlsFX | M | 4 | Anchored, arrow, focus trap, auto-hide |
| 52 | `CoachMarks` / `Tour` | Onboarding | ❌ | — | M | 3 | Spotlight, steps, persistence, a11y |
| 53 | `CommandPalette` | Productivity | ❌ | — | M | 5 | Fuzzy search, categories, recent, shortcuts |
| 54 | `ContextHelp` | Onboarding | ❌ | — | S | 2 | Inline help popovers, docs links |
| 55 | `Snackbar` | Feedback | ❌ | JFoenix | S | 3 | Single action, queue, bottom placement |

---

## Tier 2 — Data-heavy and productivity

Where most business apps spend their time.

| # | Component | Family | Built-in? | Existing | Effort | Impact | Notes |
|---|---|---|---|---|---|---|---|
| 56 | `DataTableToolbar` | Data | ❌ | GemsFX `FilterView` | M | 5 | Search, filters, columns, density, export, refresh |
| 57 | `FilterBar` / `FilterChips` | Data | ❌ | — | M | 4 | Add/remove filters, operators, clear-all |
| 58 | `ColumnChooser` | Data | ❌ | — | S | 4 | Show/hide/reorder, reset, persistence |
| 59 | `TableDensityControl` | Data | ❌ | — | S | 2 | Compact/comfortable/spacious |
| 60 | `TableExport` | Data | ❌ | — | M | 4 | CSV, Excel, PDF; visible vs all rows |
| 61 | `PagingBar` | Data | ⚠️ | GemsFX | S | 3 | Page size, total, jump-to-page |
| 62 | `InlineEditTable` | Data | ⚠️ | — | L | 4 | Edit/commit/cancel, validation, keyboard |
| 63 | `MasterDetailPane` | Data | ❌ | ControlsFX | M | 3 | Responsive collapse, selection sync |
| 64 | `PropertySheet` / `Inspector` | Data | ❌ | — | L | 4 | Grouping, editors, search, reset |
| 65 | `JSONViewer` | Data | ❌ | — | M | 3 | Lazy parse, search, copy path |
| 66 | `LogViewer` | Data | ❌ | — | M | 3 | Levels, filter, follow tail, virtualized |
| 67 | `DiffViewer` | Data | ❌ | RichTextFX | L | 3 | Side-by-side/inline, hunk navigation |
| 68 | `Spreadsheet` | Data | ❌ | ControlsFX `SpreadsheetView` | L | 2 | Formulas, ranges, clipboard, undo |
| 69 | `DockableWorkspace` | Layout | ❌ | DockFX, WorkbenchFX | L | 3 | Drag/drop, floating, persistence |
| 70 | `DetachableTabPane` | Layout | ❌ | — | L | 3 | Drag-out, re-dock, overflow, persistence |
| 71 | `CollapsibleSidebar` | Layout | ⚠️ | ControlsFX `HiddenSidesPane` | M | 4 | Animated collapse, rails, persistence |
| 72 | `ResponsivePane` | Layout | ❌ | GemsFX | M | 3 | Breakpoints, container queries |
| 73 | `AppShell` | Layout | ❌ | WorkbenchFX | M | 4 | Header/sidebar/content/status slots |
| 74 | `NavigationRail` | Navigation | ❌ | — | S | 3 | Icons + labels, selected state |
| 75 | `Drawer` | Navigation | ❌ | GemsFX | S | 3 | Left/right/top/bottom, modal/non-modal |
| 76 | `StatusBar` | Layout | ❌ | ControlsFX, GemsFX | S | 3 | Sections, progress, messages |
| 77 | `WindowChrome` / `Decorator` | Layout | ❌ | JFoenix, AtlantaFX | M | 3 | Custom title bar, min/max/close, drag |
| 78 | `ToolbarOverflow` | Layout | ⚠️ | `ToolBar` | S | 2 | Priority-based collapse into menu |

---

## Tier 3 — Editors and visualization

High-effort, high-differentiation components. Adopt a library unless the editor *is* the product.

| # | Component | Family | Built-in? | Existing | Effort | Impact | Notes |
|---|---|---|---|---|---|---|---|
| 79 | `CodeEditor` | Editors | ❌ | RichTextFX | L | 3 | Syntax, line numbers, folding, search |
| 80 | `MarkdownEditor` | Editors | ❌ | RichTextFX, WebView | L | 3 | Split preview, sanitization, sync scroll |
| 81 | `RichTextEditor` | Editors | ⚠️ | `HTMLEditor` | L | 2 | Tables, images, paste cleanup, export |
| 82 | `RegexTester` | Editors | ❌ | — | S | 2 | Match highlight, groups, replace |
| 83 | `QueryBuilder` | Editors | ❌ | — | L | 3 | Schema-aware, groups/operators |
| 84 | `RuleBuilder` | Editors | ❌ | — | L | 3 | Conditions, groups, drag/drop |
| 85 | `ChartToolbar` | Viz | ❌ | ChartFX | M | 5 | Zoom, pan, reset, export, fullscreen |
| 86 | `CrosshairPlugin` | Viz | ❌ | ChartFX | M | 4 | Snap, labels, multi-series |
| 87 | `Sparkline` | Viz | ❌ | Medusa | S | 3 | Inline, no axes, tooltip |
| 88 | `KPITile` | Viz | ❌ | TilesFX | S | 4 | Value, delta, trend, sparkline |
| 89 | `Gauge` | Viz | ❌ | Medusa | M | 3 | Needle, ranges, thresholds, animation |
| 90 | `Heatmap` | Viz | ❌ | — | M | 3 | Color scale, tooltips, legend |
| 91 | `Treemap` | Viz | ❌ | — | M | 2 | Hierarchy, zoom, labels |
| 92 | `Sankey` | Viz | ❌ | — | L | 2 | Flow layout, hover |
| 93 | `NetworkGraph` | Viz | ❌ | — | L | 3 | Force layout, zoom, minimap |
| 94 | `Timeline` / `Gantt` | Viz | ❌ | CalendarFX, FlexGanttFX | L | 3 | Dependencies, zoom, drag |
| 95 | `KanbanBoard` | Viz | ❌ | — | L | 3 | Drag/drop, WIP limits, swimlanes |
| 96 | `CalendarView` | Viz | ❌ | CalendarFX | L | 2 | Day/week/month, events |
| 97 | `MapView` | Viz | ❌ | Gluon Maps, WebView | L | 2 | Tiles, markers, offline |
| 98 | `SignaturePad` | Specialized | ❌ | — | M | 2 | Smooth strokes, export PNG/SVG |
| 99 | `ImageCropper` | Specialized | ❌ | — | M | 3 | Handles, aspect ratio, export |
| 100 | `BeforeAfterView` | Specialized | ❌ | GemsFX | S | 2 | Slider clip, labels |
| 101 | `QRCodeView` | Specialized | ❌ | — | S | 3 | Encode, error correction, export |
| 102 | `BarcodeView` | Specialized | ❌ | — | S | 2 | Code128/EAN, export |
| 103 | `AvatarView` | Specialized | ❌ | GemsFX | S | 3 | Image/initials, status, sizes |
| 104 | `Badge` / `Chip` / `StatusDot` | Specialized | ❌ | GemsFX, MaterialFX | S | 4 | Counts, severities, removable |
| 105 | `PaymentCardField` | Specialized | ❌ | GemsFX | M | 2 | Brand detection, formatting, validation |
| 106 | `FileDropZone` | Specialized | ⚠️ | — | M | 4 | Drag/drop, multiple, validation, preview |
| 107 | `UploadProgress` | Specialized | ❌ | — | S | 3 | Per-file, cancel, retry, speed/ETA |
| 108 | `Terminal` / `Console` | Specialized | ❌ | — | L | 2 | ANSI, PTY, selection, history |
| 109 | `ChatView` | Specialized | ❌ | — | L | 3 | Bubbles, grouping, typing, attachments |
| 110 | `PDFViewer` | Specialized | ❌ | PDFViewFX | L | 2 | Render, search, annotations |
| 111 | `VideoPlayerControls` | Specialized | ⚠️ | `MediaView` | M | 2 | Seek, volume, fullscreen, captions |
| 112 | `AudioWaveform` | Specialized | ❌ | — | M | 2 | Waveform, scrubbing, zoom |

---

## Top 12 build candidates (with API sketches)

These are the highest leverage components: widely needed, missing from the built-ins, and either absent or weak in third-party libraries. Each sketch is deliberately small; the acceptance criteria are the real specification.

### 1. `ToastHost` / `NotificationCenter`

**Why:** notifications are a core UX surface, and every app reinvents them badly. ControlsFX gives you a toast; it does not give you a queue, a center, persistence, or accessibility.

```java
ToastHost host = ToastHost.install(rootStackPane);

host.show(Toast.info("Project saved")
    .duration(Duration.seconds(3))
    .action("Undo", this::undo));

host.show(Toast.error("Upload failed")
    .description("Check your connection and retry.")
    .action("Retry", this::retry)
    .sticky());
```

**Acceptance criteria**

- Stacking with max-visible and overflow queue.
- Positions: top-left/top-right/bottom-left/bottom-right/top-center/bottom-center.
- Auto-dismiss with pause-on-hover and manual close.
- Actions, descriptions, icons, severity.
- Keyboard dismiss (Escape) and focus management.
- Accessible text on the toast (`AccessibleRole.TEXT`); JavaFX has no ARIA live-region role, so announce errors by updating accessible text and moving focus only when the toast is actionable.
- Reduced-motion support; no layout jump.
- No leaks when the host is removed.

---

### 2. `SearchField`

**Why:** every data view needs one, and the built-in `TextField` gives you none of the behavior.

```java
SearchField search = new SearchField();
search.setPromptText("Search projects…");
search.setDelay(Duration.millis(250));
search.setSuggestionProvider(query -> repository.suggest(query));

search.textProperty().addListener((obs, old, text) -> reload(text));
search.setOnAction(e -> openFirstResult());
```

**Acceptance criteria**

- Debounced text changes (configurable delay).
- Clear button (Escape clears, then closes suggestions).
- Search icon slot; loading state.
- Suggestion popup with keyboard navigation (Up/Down/Enter/Escape).
- Recent searches (optional).
- Accessible role/text; announces result count.
- No popup when empty; no focus steal.

---

### 3. `TagField` / `TokenField`

**Why:** tags are ubiquitous (labels, recipients, filters) and JavaFX has nothing.

```java
TagField<String> tags = new TagField<>();
tags.setSuggestionProvider(query -> knownTags.stream()
    .filter(t -> t.startsWith(query))
    .toList());
tags.getTags().addAll("java", "javafx");
tags.setValidator(tag -> tag.isBlank() ? "Tag cannot be empty" : null);
```

**Acceptance criteria**

- Add via Enter/Tab/comma; remove via Backspace/click.
- Paste multi-value (“a, b, c”) splits correctly.
- Duplicate detection with a visible warning.
- Suggestion popup with keyboard navigation.
- Chips wrap (FlowPane) and remain editable.
- Min/max count, validation, read-only mode.
- Accessible: each chip has a remove action; field announces count.

---

### 4. `DateRangePicker`

**Why:** “from/to” is a top-five form control; JavaFX only has a single `DatePicker`.

```java
DateRangePicker range = new DateRangePicker();
range.setPresets(List.of(
    DateRangePreset.TODAY,
    DateRangePreset.LAST_7_DAYS,
    DateRangePreset.THIS_MONTH,
    DateRangePreset.LAST_30_DAYS
));
range.setMinDate(LocalDate.now().minusYears(5));
range.valueProperty().addListener((obs, old, value) -> reload(value));
```

**Acceptance criteria**

- Two-month calendar with hover range preview.
- Presets sidebar; clear; manual text entry with parsing.
- Min/max dates, disabled dates, locale/week-start.
- Validation: start ≤ end; empty state.
- Keyboard navigation and accessible labels.
- Value type: `DateRange` (start/end), not two loose properties.

---

### 5. `FormField<T>` + validation

**Why:** every form repeats label + control + help + error + required marker. A base class removes hundreds of lines and makes validation consistent.

```java
FormField<String> name = FormField.<String>builder()
    .label("Project name")
    .required(true)
    .help("Shown in the project list")
    .control(new TextField())
    .validator(value -> value == null || value.isBlank() ? "Required" : null)
    .build();

FormField<LocalDate> due = FormField.<LocalDate>builder()
    .label("Due date")
    .control(new DatePicker())
    .build();

Form form = Form.of(name, due);
saveButton.disableProperty().bind(form.validProperty().not());
```

**Acceptance criteria**

- Label, required marker, help text, error text, optional suffix.
- Validation state (`NONE/INFO/WARNING/ERROR/SUCCESS`) + message.
- Focus-first-error on submit.
- Works with any `Control` (generic) and with custom controls.
- Accessible: label association, `aria-invalid` equivalent, error announcement.
- CSS: `.form-field`, `:invalid`, `:required`, `:disabled`.

---

### 6. `AsyncButton`

**Why:** async actions are everywhere, and every app re-implements disable/spinner/error handling.

```java
AsyncButton save = new AsyncButton("Save");
save.setAction(() -> service.saveAsync());
save.setOnSucceeded(result -> toast.success("Saved"));
save.setOnFailed(error -> toast.error(error.getMessage()));
```

**Acceptance criteria**

- States: idle, running, success, error (with configurable durations).
- Disables while running; optional cancel.
- Keeps button width stable (no layout jump).
- Progress variant for long tasks.
- Keyboard activation and accessible state text.
- No unhandled exceptions; error state is visible, not just logged.

---

### 7. `EmptyState`

**Why:** empty screens are the first thing users see, and they are always hand-built.

```java
EmptyState empty = EmptyState.builder()
    .graphic(IconRegistry.get("folder-open", 48))
    .title("No projects yet")
    .description("Create a project to get started.")
    .primaryAction("New project", this::createProject)
    .secondaryAction("Import", this::importProject)
    .build();
```

**Acceptance criteria**

- Slots: graphic, title, description, primary/secondary actions, extra content.
- Compact and full layouts; max-width for description.
- Themeable via CSS; works in light/dark.
- Accessible heading/description; actions are real buttons.
- No hard-coded illustration; accepts any `Node`.

---

### 8. `Skeleton` / `Shimmer`

**Why:** perceived performance matters; spinners are worse than skeletons for content-shaped loading.

```java
Skeleton skeleton = new Skeleton();
skeleton.setShape(SkeletonShape.TEXT);
skeleton.setLines(3);
skeleton.setAnimated(true);

StackPane content = new StackPane(skeleton, realContent);
```

**Acceptance criteria**

- Shapes: text line, circle, rectangle, card.
- Multi-line text with varied widths.
- Shimmer respects theme colors and `isReducedMotion()`.
- No layout shift when real content replaces it.
- Composable into list/table placeholders.
- CSS: `.skeleton`, `.skeleton-block`, `:animated`.

---

### 9. `DataTableToolbar`

**Why:** every `TableView` in a real app grows a toolbar with search, filters, column visibility, density, and export. There is no standard.

```java
DataTableToolbar<Person> toolbar = new DataTableToolbar<>(table);

toolbar.addSearch(person -> person.getName() + " " + person.getEmail());
toolbar.addFilter(Filter.text("Name", Person::getName));
toolbar.addFilter(Filter.choice("Status", Person::getStatus, Status.values()));
toolbar.addColumnChooser();
toolbar.addDensityControl();
toolbar.addExport(ExportFormat.CSV);
toolbar.addRefreshButton(this::reload);
```

**Acceptance criteria**

- Search with debounce; filter chips with remove/clear-all.
- Column chooser with show/hide/reorder and reset.
- Density control (compact/comfortable/spacious) via CSS.
- Export visible vs all rows; CSV first, Excel/PDF optional.
- Persist state per table ID.
- Keyboard accessible; no toolbar overflow at small widths.

---

### 10. `CommandPalette`

**Why:** power users expect Ctrl/Cmd+K; it is a differentiator and surprisingly little code if designed well.

```java
CommandPalette palette = new CommandPalette();
palette.register(Command.of("New project", this::newProject)
    .accelerator(KeyCombination.keyCombination("Shortcut+N"))
    .category("Project"));
palette.register(Command.of("Open settings", this::openSettings)
    .category("Application"));

palette.install(scene); // Ctrl/Cmd+K
```

**Acceptance criteria**

- Fuzzy search over title, category, keywords.
- Grouped results; recent commands first.
- Keyboard navigation (Up/Down/Enter/Escape), no focus leaks.
- Disabled commands hidden or shown as disabled with reason.
- Accelerators displayed; conflicts detected.
- Accessible listbox semantics; announces result count.
- Extensible command model (runnable, enabled binding, category).

---

### 11. `Wizard`

**Why:** multi-step flows are common and `TabPane` is not a wizard.

```java
Wizard wizard = Wizard.builder()
    .title("New project")
    .page(Page.of("Details", detailsView)
        .validate(() -> detailsModel.isValid())
        .onNext(detailsModel::save))
    .page(Page.of("Team", teamView))
    .page(Page.of("Review", reviewView))
    .build();

wizard.showAndWait().ifPresent(result -> create(result));
```

**Acceptance criteria**

- Linear and branching flows.
- Per-page validation; Next disabled or shows errors.
- Back/Next/Finish/Cancel with correct button states.
- Optional skip, summary/review page, progress indicator.
- Persist draft state (optional).
- Keyboard navigation; focus first field on page enter.
- Accessible step announcements.

---

### 12. `ThemeManager`

**Why:** dark mode and brand accents are table stakes; JavaFX has no built-in theme switching.

```java
ThemeManager themes = new ThemeManager(scene);
themes.setTheme(Theme.DARK);
themes.setAccent(Color.web("#2563eb"));
themes.followSystem(true); // Platform.getPreferences().getColorScheme()

themes.themeProperty().addListener((obs, old, theme) -> savePreference(theme));
```

**Acceptance criteria**

- Light/dark/system; live switch without restart.
- Accent color token updates all components.
- Persistence (user preference overrides system).
- High-contrast mode support.
- Reduced-motion token.
- No flash of wrong theme on startup.
- Works with third-party controls (at least degrades gracefully).

---

## Anti-ideas — adopt, don't build

These are tempting and almost always a mistake unless they *are* your product:

| Don't build | Adopt instead | Why |
|---|---|---|
| Full spreadsheet | ControlsFX `SpreadsheetView` or embed a web grid | Formulas, ranges, clipboard, undo are years of work |
| Full IDE/code editor | RichTextFX + Monaco/Ace via WebView | Syntax, folding, search, multi-cursor |
| Full PDF renderer | PDFViewFX | PDF is a specification minefield |
| Full browser | JCEF or `WebView` | Chromium/WebKit is not a side project |
| Full calendar/scheduler | CalendarFX | Recurrence, time zones, drag/drop |
| Full Gantt | FlexGanttFX | Dependencies, zoom, resource planning |
| Full charting engine | HanSolo Charts, ChartFX, Medusa | Axes, scales, interaction, performance |
| Full docking framework | DockFX, WorkbenchFX | Drag/drop, floating windows, persistence |
| Full map | Leaflet/MapLibre in `WebView` | Tiles, projections, gestures |
| Full media player | `MediaView` + custom controls | Codecs, sync, captions |
| Full terminal | A PTY library + a canvas/text renderer | ANSI, escape sequences, performance |

---

## Suggested sequencing

| Phase | Theme | Components | Outcome |
|---|---|---|---|
| 1 | Foundation | ThemeManager, DesignTokens, IconRegistry, FormField, ValidationSupport, ToastHost, EmptyState, Skeleton, AsyncButton | Every later component is cheaper and consistent |
| 2 | Inputs | SearchField, TagField, DateRangePicker, TimePicker, NumberField, CurrencyField, PasswordFieldEx | Forms feel complete |
| 3 | Data | DataTableToolbar, FilterBar, ColumnChooser, PagingBar, TableExport, InlineEditTable | Data-heavy screens become productive |
| 4 | Productivity | CommandPalette, Wizard, Stepper, CoachMarks, KeyCaptureField | App feels polished and “pro” |
| 5 | Visualization | ChartToolbar, CrosshairPlugin, Sparkline, KPITile, Heatmap | Dashboards and reports |

Each phase should ship with: Javadoc, a sample in the demo app, a TestFX test, and CSS documentation. A component without a sample is not done.

---

## How to choose what to build next

Score each candidate:

```
Priority = (Impact × Frequency × Differentiation) / (Effort × Maintenance cost)
```

- **Impact:** does it remove real user friction?
- **Frequency:** how many screens/teams need it?
- **Differentiation:** does it encode your product's interaction model, or is it commodity?
- **Effort:** days/weeks/months, including tests and docs.
- **Maintenance:** will it track JavaFX releases, or rot?

Build the high-impact, high-frequency, low-effort items first. Adopt commodity components even if the effort is low, because someone else maintains them. Build the components that make your app *yours*.
