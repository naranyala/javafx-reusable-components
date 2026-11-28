# Third-Party JavaFX Libraries & Components

> Versions were verified against Maven Central on **2026-11-28** unless marked `—` (not published there, or distributed elsewhere). Licenses were checked against the repository `LICENSE`/POM where possible. **Verify before adopting** — versions, licenses, and maintenance status change.

JavaFX has a healthy but fragmented ecosystem. The libraries below are grouped by the problem they solve, not by popularity. Each entry states what it actually gives you and where it hurts.

---

## 0. At a glance

| Library | Category | Version | License | Status | JavaFX / JDK | Best for |
|---|---|---|---|---|---|---|
| **ControlsFX** | Control suite | `11.2.2` | BSD-3 | Active | 11+ | Notifications, dialogs, popovers, range slider, spreadsheet, validation decoration |
| **GemsFX** | Control suite | `4.17.0` | Apache-2.0 | Active | 17+ / Java 11+ | ~60 production controls: date/time, search, tags, tables, layout, progress |
| **MaterialFX** | Control suite + theme | `11.17.0` / `21.18.0-alpha` | LGPL-3.0 | Active | 11+ / 21 alpha | Material Design controls |
| **CalendarFX** | Calendar | `12.2.0` | Apache-2.0 | Active | 23+ / Java 21+ | Day/week/month/year calendars, agenda, scheduling |
| **FormsFX** | Forms | `11.6.0` | Apache-2.0 | Maintenance | 11+ | Declarative forms |
| **ValidatorFX** | Validation | `1.0.0` | Apache-2.0 | Active | 11+ | Observable-based validation |
| **PreferencesFX** | Settings | `11.19.0` | Apache-2.0 | Active | 11+ | Settings/preferences UI |
| **RichTextFX** | Text editor | `0.11.5` | BSD-2 | Active | 11+ | Code editors, styled text, inline nodes |
| **Ikonli** | Icons | `12.4.0` | Apache-2.0 | Active | 11+ | 30+ icon fonts as nodes |
| **Medusa** | Gauges | `21.0.9` | Apache-2.0 | Active | 21+ | Gauges, meters, clocks, sparklines |
| **TilesFX** | Dashboard | `21.0.9` | Apache-2.0 | Active | 21+ | Dashboard tiles |
| **HanSolo Charts** | Charts | `21.0.27` | Apache-2.0 | Active | 21+ | Advanced charts beyond JavaFX's built-ins |
| **ChartFX** | Charts | `11.3.1` | LGPL-3.0 | Active | 11+ | Scientific/engineering charts, plugins |
| **PDFViewFX** | Documents | `3.6.1` | Apache-2.0 | Active | 11+ | PDF rendering |
| **WorkbenchFX** | App shell | `11.3.1` | Apache-2.0 | Active | 11+ | IDE-like module workbench |
| **DockFX** | Docking | — | MPL-2.0 | Maintenance | 11+ | Dockable panes |
| **FXRibbon** | Ribbon | `1.2.2` | Apache-2.0 (verify) | Maintenance | 11+ | Office-style ribbon |
| **JFoenix** | Control suite | `9.0.10` | MIT | Legacy | 8/11 | Material controls on old JavaFX |
| **JFXtras** | Date/time + niche | `17-r1` | BSD-3 (verify) | Stale | 17 | Date/time, Agenda, Window, gauges |
| **BootstrapFX** | Theme | `0.4.0` | MIT | Stale | 8/11 | Bootstrap-like CSS classes |
| **JMetro** | Theme | — | — | Stale | 8/11/17 | Metro/Fluent styling |
| **AtlantaFX** | Theme | `3.0.0` | MIT | Active | 27+ / Java 25+ | Modern themes + extra controls |
| **AnimateFX** | Animation | `1.3.0` | Apache-2.0 | Active | 11+ | 70+ ready-made animations |
| **Transit** | Animation | `2.0.0` | Apache-2.0 (verify) | Maintenance | 11+ | Animation composition |
| **AnimatorFX** | Animation | — | Apache-2.0 | Active | 11+ | Keyframe editor + runtime |
| **ReactFX** | Reactive | `2.0-M5` | BSD-2 (verify) | Stale | 8+ | Reactive event streams |
| **EasyBind** | Binding | `1.0.3` | BSD (verify) | Stale | 8+ | Concise bindings |
| **UndoFX** | Undo | `2.1.1` | BSD-2 | Maintenance | 11+ | Undo/redo manager |
| **WellBehavedFX** | Events | `0.3.3` | BSD-2 | Stale | 8+ | Input event composition |
| **Flowless** | Virtualization | `0.7.4` | BSD-2 | Active | 11+ | Virtualized custom views |
| **VirtualizedFX** | Virtualization | — | — | Active | 11+ | Virtualized table/grid |
| **Afterburner.fx** | DI/MVP | `2.3.0` | Apache-2.0 | Maintenance | 11+ | Lightweight MVP + injection |
| **FXMLKit** | DI/FXML | `1.5.1` | Apache-2.0 | Active | 11+ | Automatic FXML wiring |
| **mvvmFX** | MVVM | `1.8.0` | Apache-2.0 | Stale | 8/11 | MVVM framework |
| **TornadoFX** | Kotlin framework | — | Apache-2.0 | Stale | 8/11 | Kotlin DSL (legacy) |
| **TestFX** | Testing | `4.0.18` | EUPL-1.1 | Maintenance | 11+ | UI tests |
| **Monocle** | Testing | `21.0.2` | GPL-2 + CPE | Maintenance | 21 | Headless UI tests |
| **ScenicView** | Tooling | — | GPL-3.0 | Maintenance | 11+ | Scene graph inspector |
| **CSSFX** | Tooling | — | Apache-2.0 | Stale | 11+ | Live CSS reload |
| **FXLauncher** | Packaging | — | Apache-2.0 | Stale | 8/11 | Auto-updating launcher |
| **FXTrayIcon** | System tray | — | MIT | Active | 11+ | Tray icon/menu |
| **Gluon Maps** | Maps | `2.0.0-ea+6` | GPL-3.0 | Stale | 11+ | MapView with layers |
| **GMapsFX** | Maps | — | — | Stale | 8/11 | Google Maps via WebView |
| **PickerFX** | Pickers | `1.3.1` | Apache-2.0 | Active | 11+ | Touch picker controls |
| **KeyboardFX** | On-screen keyboard | `1.3.0` | Apache-2.0 | Active | 11+ | Touch keyboards |
| **PhoneNumberFX** | Input | `1.14.0` | Apache-2.0 | Active | 11+ | International phone input |
| **UnitFX** | Input | `1.0.10` | Apache-2.0 | Active | 11+ | Unit-of-measure input |
| **Carousel** | Carousel | `1.2.0` | Apache-2.0 | Active | 11+ | 3D carousel |
| **ShowcaseFX** | Tooling | — | Apache-2.0 | Active | 11+ | CSS showcase view |
| **RetrofitFX** | Networking | — | Apache-2.0 | Active | 11+ | Retrofit ↔ FX thread bridge |
| **jsvg** | SVG | `2.2.0` | MIT | Active | Java 11+ | Pure-Java SVG rendering |
| **JFreeChart** | Charts | `1.5.6` | LGPL-2.1 | Active | Swing bridge | Mature chart types |
| **XChart** | Charts | — | Apache-2.0 | Active | Swing bridge | Simple Swing charts |
| **Orson Charts** | 3D charts | — | GPL-3.0 / commercial | Active | 11+ | 3D charts |
| **FlexGanttFX** | Gantt | Commercial | Commercial | Active | 11+ | Professional Gantt |
| **Gluon Charm** | Mobile suite | Commercial | Commercial | Active | 11+ | Mobile/embedded controls |
| **JPro** | Web deployment | Commercial | Commercial | Active | 11+ | Run JavaFX in browser |
| **JCEF** | Browser | — | Apache-2.0/BSD (verify) | Active | 11+ | Chromium embedding |

---

## 1. Full control suites

### 1.1 ControlsFX

**Coordinates:** `org.controlsfx:controlsfx:11.2.2` · **License:** BSD-3-Clause · **Status:** Active (last push Nov 2026) · **JavaFX:** 11+

The classic “missing controls” library. Still the fastest way to get notifications, popovers, and a range slider.

| Component | What it gives you |
|---|---|
| `Notifications` | Toast-like notifications: title, text, graphic, position (`Pos`), actions, progress, auto-hide |
| `NotificationPane` | In-window notification bar with show/hide animation |
| `PopOver` | Anchored popup with arrow, title, content, auto-hide, detached mode |
| `Dialogs` / `CommandLinksDialog` / `ProgressDialog` | Dialog builders and specialized dialogs |
| `Wizard` | Multi-page wizard dialog (older API) |
| `BreadCrumbBar` | Hierarchical breadcrumb navigation |
| `CheckComboBox` | Multi-select combo box with checkboxes |
| `CheckListView` / `CheckTreeView` | Multi-select list/tree with checkboxes |
| `SearchableComboBox` | Combo box with search/filter |
| `SegmentedButton` | Segmented control built from toggle buttons |
| `RangeSlider` | Two-thumb range slider |
| `Rating` | Star rating control |
| `ToggleSwitch` | iOS-style switch |
| `StatusBar` | Status bar with left/center/right sections |
| `MasterDetailPane` | Master list + detail view with animated divider |
| `HiddenSidesPane` | Collapsible side panels around a center node |
| `GridView` | Virtualized grid of arbitrary nodes |
| `SpreadsheetView` | Spreadsheet-like grid with rows/columns/cells |
| `ListSelectionView` | Dual-list transfer control |
| `TaskProgressView` | List of running `Task`s with progress |
| `MaskerPane` | Disables content behind a progress overlay |
| `InfoOverlay` | Overlay with title/text over a node |
| `SnapshotView` | Shows a snapshot of a node |
| `PlusMinusSlider` | Slider with plus/minus buttons |
| `FontSelector` | Font family/size picker |
| `WorldMapView` | Simple world map with markers |
| `CustomTextField` / `ExpandableTextField` / `HyperlinkLabel` | Small input/label helpers |
| `PropertySheet` | Property sheet/inspector for editing bean properties |
| `ListActionView` | List view with per-row action buttons |
| `SegmentedBar` / `SegmentedButton` | Segmented controls |
| `PrefixSelectionComboBox` / `PrefixSelectionChoiceBox` | Prefix-based selection |
| `ValidationDecoration` | Decorates controls with validation feedback |

**Strengths:** broad coverage, permissive license, battle-tested, good for prototypes and internal tools.

**Caveats:** visual style is dated in places; many components need CSS tuning; not every control is actively polished; check compatibility with JavaFX 25–27. Some older APIs (e.g., `Dialogs`) are deprecated in favor of standard `Dialog`.

---

### 1.2 GemsFX

**Coordinates:** `com.dlsc.gemsfx:gemsfx:4.17.0` · **License:** Apache-2.0 · **Status:** Active (Nov 2026) · **JavaFX:** 17+ (library targets Java 11)

The strongest general-purpose suite for business applications. Around 60 controls, each with a developer manual, a showcase app, and a consistent API style.

| Category | Controls |
|---|---|
| Date & time | `CalendarView`, `CalendarPicker`, `DateRangeView`, `DateRangePicker`, `YearView`, `YearPicker`, `YearMonthView`, `YearMonthPicker`, `TimePicker`, `TimeRangePicker`, `DurationPicker`, `DayOfWeekPicker` |
| Text & input | `SearchTextField`, `SearchField`, `EnhancedPasswordField`, `EmailField`, `TagsField`, `ChipView`, `SelectionBox`, `ExpandingTextArea`, `ResizableTextArea`, `LimitedTextArea`, `TextView`, `HistoryButton` |
| Lists & tables | `AdvancedTableView`, `AutoscrollListView`, `FilterView`, `GridTableView`, `MultiColumnListView`, `PagingListView`, `PagingGridTableView`, `PagingControls`, `StripView` |
| Layout | `DialogPane`, `DrawerStackPane`, `HiddenSidesPane`, `MaskedView`, `PowerPane`, `ResponsivePane`, `ThreeItemsPane`, `StretchingTilePane`, `Spacer` |
| Images & graphics | `PhotoView`, `AvatarView`, `SVGImageView`, `PaymentOptionView`, `BeforeAfterView` |
| Feedback & progress | `CircleProgressIndicator`, `ArcProgressIndicator`, `SemiCircleProgressIndicator`, `InfoCenterPane`, `LoadingPane`, `Skeleton` |
| Utilities | `SessionManager`, `StageManager`, `HistoryManager`, `ResourceBundleManager`, `ScreensView`, converters/helpers |

**Strengths:** production-grade, excellent documentation, active maintenance, modern API (properties + bindings), covers the “everyday app” gap better than any other suite.

**Caveats:** JavaFX 17+ baseline; some controls are opinionated; the full library is a sizable dependency (you can depend on it and use a subset, but it is one module). Check the license of any optional dependencies (PDF/image).

---

### 1.3 MaterialFX

**Coordinates:** `io.github.palexdev:materialfx:11.17.0` (stable) / `21.18.0-alpha` · **License:** **LGPL-3.0** · **Status:** Active (Oct 2026) · **JavaFX:** 11+ / 21 alpha

Material Design components with a strong visual identity and a large component set.

| Category | Components |
|---|---|
| Buttons & toggles | `MFXButton`, `MFXToggleButton`, `MFXCheckbox`, `MFXRadioButton`, `MFXIconWrapper`, `MFXCircleToggleNode`, `MFXRectangleToggleNode` |
| Text input | `MFXTextField`, `MFXPasswordField`, `MFXTextArea`, `MFXComboBox`, `MFXFilterComboBox`, `MFXDatePicker`, `MFXSpinner` |
| Data views | `MFXListView`, `MFXTableView`, `MFXTreeView`, `MFXPaginatedTableView`, `MFXTableColumn`, `MFXTableRow` |
| Progress | `MFXProgressBar`, `MFXProgressSpinner` |
| Layout/navigation | `MFXStepper`, `MFXStepperToggle`, `MFXPagination`, `MFXScrollPane`, `MFXLabeled` |
| Overlays | `MFXPopup`, `MFXTooltip`, `MFXDialogs`, `MFXGenericDialog`, `MFXStageDialog` |
| Feedback | `MFXNotificationCenter`, `MFXSimpleNotification` |
| Utilities | `MFXValidator`, `MFXFilterPane`, `MFXMagnifierPane`, `MFXContextMenu` |

**Strengths:** cohesive Material look, rich controls, good for consumer-facing apps that want Material.

**Caveats:** **LGPL-3.0** — legal review required for closed-source distribution; the styling system changed significantly in 11.14+ (read the migration notes); the 21.x line is alpha; theming is opinionated and can fight custom design systems.

---

### 1.4 JFoenix

**Coordinates:** `com.jfoenix:jfoenix:9.0.10` · **License:** MIT · **Status:** Legacy (last release 2020, last push 2023) · **JavaFX:** 8/11

The original Material Design library. Still found in older codebases.

| Components | Notes |
|---|---|
| `JFXButton`, `JFXCheckBox`, `JFXRadioButton`, `JFXToggleButton`, `JFXSlider`, `JFXSpinner`, `JFXProgressBar` | Material-styled basics |
| `JFXTextField`, `JFXPasswordField`, `JFXTextArea`, `JFXComboBox`, `JFXDatePicker`, `JFXTimePicker`, `JFXColorPicker` | Floating-label inputs |
| `JFXListView`, `JFXTreeView`, `JFXTabPane` | Data/navigation |
| `JFXDialog`, `JFXAlert`, `JFXSnackbar`, `JFXPopup`, `JFXTooltip` | Overlays |
| `JFXBadge`, `JFXChip`, `JFXHamburger`, `JFXDrawer`, `JFXMasonryPane`, `JFXNodesList` | Decoration/layout |
| `JFXDepthManager`, `JFXScrollPane`, `JFXDecorator` | Elevation, scrolling, window chrome |

**Caveats:** uses internal JavaFX APIs; known breakage on newer JavaFX; no JPMS module; no dark mode; effectively unmaintained. **Do not start new projects with JFoenix** — use MaterialFX or AtlantaFX + custom controls.

---

### 1.5 JFXtras

**Coordinates:** `org.jfxtras:jfxtras-controls:17-r1` · **License:** BSD-3 (verify; POM silent) · **Status:** Stale (last release 2021, repo pushed 2024) · **JavaFX:** 17

A collection of date/time and niche controls accumulated over a decade. The 17-r1 line is smaller than older 8.x releases; many legacy controls were removed or moved to separate modules.

Notable in 17-r1:

- Date/time: `LocalDatePicker`, `LocalDateTextField`, `LocalDateTimePicker`, `LocalDateTimeTextField`, `LocalTimePicker`, `LocalTimeTextField`, `CalendarPicker`, `CalendarTextField`, `CalendarTimePicker`, `CalendarTimeTextField`.
- Other: `ListSpinner`, `AccordionPane`, `ImageViewButton`, `ListView`, `ToggleGroupValue`.
- Separate modules: `jfxtras-agenda` (`Agenda` calendar), `jfxtras-gauge-linear` (linear/round gauges), `jfxtras-menu` (`CornerMenu`, `CirclePopupMenu`), `jfxtras-window` (`Window`), `jfxtras-icalendarfx` (iCalendar).

**Caveats:** inconsistent quality and styling; the 17-r1 artifact is not the old grab-bag; license metadata is ambiguous; test carefully on modern JavaFX.

---

### 1.6 CalendarFX

**Coordinates:** `com.calendarfx:view:12.2.0` · **License:** Apache-2.0 · **Status:** Active (Nov 2026) · **JavaFX:** 23+ / Java 21+

The reference calendar/scheduling library for JavaFX.

| Component | What it gives you |
|---|---|
| `CalendarView` | Container that switches between views |
| `DayView`, `WeekView`, `MonthView`, `YearView`, `AgendaView`, `MonthSheetView` | Calendar layouts |
| `SourceView` | Calendar source list (multiple calendars) |
| `Calendar`, `CalendarSource` | Model for calendars and events |
| `Entry` | Event model (timed/all-day/recurring via properties) |
| Recurrence, time zones, drag/drop, resizing | Built-in scheduling behavior |

**Strengths:** mature, feature-rich, active, Apache-2.0, commercial support available.

**Caveats:** large API/dependency; styling is a project of its own; JavaFX 23+/Java 21+ baseline for 12.x. If you only need a date picker, use GemsFX instead.

---

### 1.7 FlexGanttFX

**License:** Commercial · **Status:** Active · **JavaFX:** 11+

Professional Gantt/resource-planning control: rows, activities, dependencies, drag/drop, zoom, printing, calendar integration. Use it when Gantt is a core product feature; building this yourself is a multi-month project.

---

### 1.8 Gluon Charm

**License:** Commercial (Gluon) · **Status:** Active · **JavaFX:** 11+

Gluon’s mobile/embedded UI suite: `CharmListView`, `CharmActionBar`, `CharmNavigationDrawer`, `CharmProgressBar`, `CharmTextField`, and more. Relevant if you target Gluon Mobile/embedded; not a general desktop suite.

---

## 2. Theming and design systems

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **AtlantaFX** | `3.0.0` | MIT | Modern themes: Primer, Cupertino, Nord, Dracula; light/dark; accent color tokens; extra controls; validation API; window decorations; Scene Builder integration | 3.x requires Java 25+/JavaFX 27+; use 2.0.1 for older stacks |
| **JMetro** | — | — | Metro/Fluent-inspired theme for JavaFX 8/11/17 | Stale; verify JavaFX version |
| **BootstrapFX** | `0.4.0` | MIT | Bootstrap-like CSS classes (`.btn`, `.btn-primary`, `.panel`, …) | Stale (2020); limited components |
| **FXThemes** | `1.6.0` | — | Theme primitives/additional themes from Pixel Duke | Small ecosystem; verify |
| **FXSkins** | `1.1.5` | — | Extra skins for built-in controls | Niche; verify |
| **FXComponents** | `1.6.2` | — | Small set of extra components | Verify component list |
| **MaterialFX** | see above | LGPL-3.0 | Material theme + controls | LGPL; opinionated |
| **JFoenix** | see above | MIT | Material theme + controls | Legacy |

**Recommendation:** pick **one** theme foundation (AtlantaFX or a custom token layer on Modena), then build your components against its looked-up colors. Do not mix two design systems in one app.

---

## 3. Icons, SVG, and graphics

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **Ikonli** | `12.4.0` | Apache-2.0 | `FontIcon` + 30+ icon packs: FontAwesome 5/6, Material Design 2, Material Design Icons, Bootstrap Icons, Feather, Devicons, Entypo, Fontelico, Ionicons, Jam Icons, Linearicons, Octicons, Simple Line Icons, Typicons, Weather Icons, … | Font loading/classpath; icon pack size; licensing of individual icon sets |
| **FontAwesomeFX** | `8.9` | — | FontAwesome icons for older JavaFX | Unmaintained; use Ikonli |
| **jsvg** | `2.2.0` | MIT | Pure-Java SVG renderer; can render to `BufferedImage`/JavaFX `Image` | Not a scene-graph SVG loader; raster output |
| **SVG Salamander** | — | BSD | SVG → JavaFX `Group`/`Node` | Old; limited SVG feature support |
| **`SVGPath`** | ✅ built-in | — | Render SVG path data as a shape | Path data only, no full SVG documents |
| **`Canvas`** | ✅ built-in | — | Custom drawing, charts, signatures, whiteboards | Manual hit-testing/repaint |

**Icon strategy:** use a single icon font (Ikonli) for consistency and size, or inline SVG paths for a small custom set. Avoid mixing icon fonts with raster images at different DPIs.

---

## 4. Text, code, and documents

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **RichTextFX** | `0.11.5` | BSD-2 | `CodeArea`, `StyleClassedTextArea`, `InlineCssTextArea`, `GenericStyledArea`; styled ranges, inline nodes, virtualized rendering | Not a full editor: syntax highlighting, search/replace, line numbers, folding are demos/your job |
| **`HTMLEditor`** | ✅ built-in | — | WYSIWYG rich text on WebView | Heavy, limited API, HTML cleanup needed |
| **`TextArea`** | ✅ built-in | — | Plain multi-line text | No styling, line numbers, or syntax |
| **Monaco / Ace via WebView** | — | MIT | Full code editor in a browser control | WebView/WebKit limitations, JS bridge, memory |
| **RSyntaxTextArea via `SwingNode`** | — | BSD | Mature Swing code editor | Swing interop, threading, not native JavaFX |
| **PDFViewFX** | `3.6.1` | Apache-2.0 | PDF rendering (`PDFView`, `PDFDocument`) | PDFBox dependency; annotations/search may need custom work |
| **Markdown editors** | — | — | Build on RichTextFX + a parser (commonmark-java) + WebView preview | Sanitize HTML; sync scroll |
| **Diff viewers** | — | — | Build on RichTextFX: side-by-side or inline | Hunk navigation and whitespace handling are the hard parts |
| **JSON/YAML/XML viewers** | — | — | Build on `TreeView` + parser, or RichTextFX | Lazy parsing for large documents |

**Rule:** use `TextArea` for plain text, RichTextFX for styled/code text, `HTMLEditor` only when you need a browser-grade WYSIWYG and can accept the weight, and `WebView` + Monaco/Ace when you need a full IDE experience and can afford the JS bridge.

---

## 5. Forms, validation, and settings

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **FormsFX** | `11.6.0` | Apache-2.0 | Declarative `Form`, `Group`, `Section`, `Field`; validation; localization; automatic bindings | Older API; styling; not actively feature-developed |
| **ValidatorFX** | `1.0.0` | Apache-2.0 | `Validator`, `Check`, decorations; validates arbitrary observables and nodes; immediate or on-demand | Small API; you build the form layout |
| **PreferencesFX** | `11.19.0` | Apache-2.0 | Settings dialog with categories, groups, search, persistence | Opinionated layout; styling |
| **ControlsFX `ValidationDecoration`** | `11.2.2` | BSD-3 | Visual validation decoration for controls | Basic; tied to ControlsFX |
| **FXForm2** | — | — | Annotation-driven form generation | Old; verify JavaFX compatibility |
| **GemsFX fields** | `4.17.0` | Apache-2.0 | `EmailField`, `TagsField`, `EnhancedPasswordField`, `SearchTextField`, date/time fields | Part of the larger GemsFX dependency |
| **UnitFX** | `1.0.10` | Apache-2.0 | `QuantityInputField` with unit-of-measure validation/conversion | Niche; source-only docs |
| **PhoneNumberFX** | `1.14.0` | Apache-2.0 | International phone input with formatting/validation | Large `libphonenumber` dependency |

**Recommendation:** ValidatorFX + your own `FormField<T>` base is the most flexible modern combination. FormsFX is good if you want a schema-first form and can live with its styling.

---

## 6. Charts, gauges, and dashboards

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **JavaFX charts** | ✅ built-in | — | 8 chart types, axes, legend, animation | No zoom/pan, crosshair, tooltips, export, streaming |
| **Medusa** | `21.0.9` | Apache-2.0 | `Gauge`, `LinearGauge`, `RadialGauge`, `Battery`, `Clock`, `Dashboard`, `DigitalClock`, `Indicator`, `Led`, `Meter`, `Odometer`, `RadialBargraph`, `RadialProgressIndicator`, `SimpleGauge`, `SparkLine`, `Sunburst`, `Tile`, `XYChart` | Visual style; JavaFX 21+; gauges are canvas-heavy |
| **TilesFX** | `21.0.9` | Apache-2.0 | Dashboard `Tile` variants: sparkline, gauge, bar/donut/line chart, radial distribution, status, switch, text, time, weather, world map, leaderboard, plus/minus | JavaFX 21+; dashboard-specific |
| **HanSolo Charts** | `21.0.27` | Apache-2.0 | Advanced chart types and skins beyond JavaFX charts | Separate API from JavaFX charts; JavaFX 21+ |
| **ChartFX** | `11.3.1` | **LGPL-3.0** | Scientific/engineering charts: zoom, pan, crosshair, plugins, histograms, 3D, large datasets | LGPL; steeper learning curve; not a drop-in JavaFX chart |
| **Orson Charts** | — | GPL-3.0 / commercial | 3D charts: pie, bar, line, scatter, surface | GPL or paid; verify JavaFX support |
| **JFreeChart** | `1.5.6` | LGPL-2.1 | Mature 2D chart library | Swing; embed via `SwingNode`; LGPL |
| **XChart** | — | Apache-2.0 | Simple Swing charts | Swing; embed via `SwingNode` |
| **Custom `Canvas`** | ✅ built-in | — | Heatmaps, sankey, treemap, network graphs, candlesticks, gauges | You build axes, hit-testing, tooltips, accessibility |

**Recommendation:** start with JavaFX charts + a small plugin layer (zoom, crosshair, tooltip, export). Reach for Medusa/TilesFX for gauges/dashboard tiles, HanSolo Charts or ChartFX for scientific charts, and `Canvas` for bespoke visualizations.

---

## 7. Calendars, scheduling, and time

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **CalendarFX** | `12.2.0` | Apache-2.0 | Full calendar/scheduling suite | Large; JavaFX 23+ |
| **GemsFX** | `4.17.0` | Apache-2.0 | `CalendarView`, `CalendarPicker`, `DateRangePicker`, `TimePicker`, `TimeRangePicker`, `DurationPicker`, `YearMonthPicker`, `DayOfWeekPicker` | Part of GemsFX |
| **JFXtras** | `17-r1` | BSD-3 (verify) | `LocalTimePicker`, `CalendarPicker`, `Agenda` | Stale |
| **FlexGanttFX** | Commercial | Commercial | Gantt/resource planning | Paid |
| **PickerFX** | `1.3.1` | Apache-2.0 | Touch-friendly picker controls | Source-only docs |
| **`DatePicker`** | ✅ built-in | — | Date selection | No time/range/month-year |
| **`Spinner`** | ✅ built-in | — | Time via `ListSpinnerValueFactory` | You build parsing/validation |

---

## 8. Docking, layout, and navigation

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **DockFX** | — | MPL-2.0 | `DockPane`, `DockNode`, floating/docked panes, drag/drop, persistence | Maintenance; forks differ; styling |
| **WorkbenchFX** | `11.3.1` | Apache-2.0 | IDE-like workbench: modules, navigator, toolbar, content, preferences | Opinionated; JavaFX 11+ |
| **AnchorFX** | — | LGPL-3.0 | Docking framework | Stale (2019); LGPL |
| **ControlsFX `HiddenSidesPane`** | `11.2.2` | BSD-3 | Collapsible left/right/top/bottom panels | Basic animation |
| **ControlsFX `MasterDetailPane`** | `11.2.2` | BSD-3 | Master list + detail with divider | Basic |
| **GemsFX `DrawerStackPane`, `ResponsivePane`, `ThreeItemsPane`** | `4.17.0` | Apache-2.0 | Drawers, responsive layout, three-item layout | Part of GemsFX |
| **Carousel** | `1.2.0` | Apache-2.0 | 3D carousel | Niche; verify API |
| **FXRibbon** | `1.2.2` | Apache-2.0 (verify) | Office-style ribbon | Maintenance; styling |
| **KeyboardFX** | `1.3.0` | Apache-2.0 | On-screen keyboard for touch | Touch-focused |

**Recommendation:** for a desktop IDE-like app, evaluate WorkbenchFX first; for a general dockable workspace, DockFX (or a custom `SplitPane` tree with persisted dividers). Detachable tabs are usually a custom build.

---

## 9. Dialogs, notifications, and overlays

| Library | Component | What it gives you | Caveats |
|---|---|---|---|
| **ControlsFX** | `Notifications` | Toast queue, positions, actions, progress | Styling; not a full notification center |
| **ControlsFX** | `NotificationPane` | In-window notification bar | Basic |
| **ControlsFX** | `PopOver` | Anchored popup with arrow | Interaction/focus quirks |
| **ControlsFX** | `Dialogs`, `ProgressDialog`, `CommandLinksDialog` | Dialog builders | Some APIs deprecated |
| **GemsFX** | `InfoCenterPane` | Notification/info center | Part of GemsFX |
| **GemsFX** | `LoadingPane`, `MaskedView`, `Skeleton` | Busy/loading states | Part of GemsFX |
| **JFoenix** | `JFXSnackbar`, `JFXDialog`, `JFXAlert`, `JFXPopup` | Material overlays | Legacy |
| **FXTrayIcon** | Tray icon/menu | System tray integration | Platform-specific behavior |
| **Custom** | `ToastHost` | Full control over stacking, persistence, actions, accessibility | You build queue/positioning/animation |

**Recommendation:** ControlsFX `Notifications` for a quick toast, GemsFX `InfoCenterPane` for a notification center, or a custom `ToastHost` if notifications are a core UX surface (they usually are).

---

## 10. Data, tables, and lists

| Library | Component | What it gives you | Caveats |
|---|---|---|---|
| **ControlsFX** | `SpreadsheetView` | Spreadsheet grid with rows/columns/cells | Performance/styling; not a full spreadsheet |
| **ControlsFX** | `GridView` | Virtualized grid of nodes | Basic |
| **ControlsFX** | `CheckListView`, `CheckComboBox`, `CheckTreeView` | Multi-select with checkboxes | Styling |
| **ControlsFX** | `ListSelectionView` | Dual-list transfer | Basic |
| **ControlsFX** | `StatusBar` | Status bar | Basic |
| **ControlsFX** | `TaskProgressView` | Running task list | Tied to `Task` |
| **GemsFX** | `AdvancedTableView`, `GridTableView`, `PagingListView`, `PagingGridTableView`, `PagingControls`, `MultiColumnListView`, `FilterView`, `StripView` | Paging, filtering, multi-column, grid tables | Part of GemsFX |
| **VirtualizedFX** | Virtualized table/grid | Large data sets | Verify API/version |
| **Flowless** | `VirtualFlow` | Virtualized custom views | Low-level; you build cells |
| **RichTextFX** | `GenericStyledArea` | Virtualized styled text | Text-specific |
| **JFXtras** | `ListView`, `ListSpinner` | Older list helpers | Stale |

**Build-your-own opportunity:** a `DataTableToolbar` (search, filter chips, column chooser, density, export, refresh) is still missing from every suite. GemsFX `FilterView` and `AdvancedTableView` are the closest starting points.

---

## 11. Maps and geospatial

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **Gluon Maps** | `2.0.0-ea+6` | **GPL-3.0** | `MapView`, layers, markers, overlays, OpenStreetMap tiles | GPL; stale early-access release; check commercial licensing |
| **GMapsFX** | — | — | Google Maps via WebView | Requires API key; stale; WebView |
| **MapJFX** | — | — | OpenStreetMap via WebView | Old |
| **`WebView` + Leaflet/MapLibre** | ✅ built-in | BSD/MIT | Full map stack in a browser control | JS bridge, offline tiles, WebView performance |

**Recommendation:** for a commercial closed-source app, avoid GPL map libraries unless you have legal clearance; use `WebView` + Leaflet/MapLibre with a tile provider, or a commercial map SDK.

---

## 12. Media and documents

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **`MediaView` / `MediaPlayer`** | ✅ built-in | — | Audio/video playback | Codec coverage, no built-in controls/captions |
| **PDFViewFX** | `3.6.1` | Apache-2.0 | PDF rendering | PDFBox dependency; search/annotations custom |
| **JCEF** | — | Apache-2.0/BSD (verify) | Chromium embedding | Native binaries, packaging, size |
| **`WebView`** | ✅ built-in | — | WebKit browser | Old engine, security, memory |
| **jsvg** | `2.2.0` | MIT | SVG rendering | Raster output |
| **`ImageView`** | ✅ built-in | — | Image display | Zoom/pan/crop custom |

---

## 13. Animation and motion

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **JavaFX transitions** | ✅ built-in | — | Fade, fill, stroke, rotate, scale, translate, path, pause, sequential, parallel, timeline | No spring physics |
| **AnimateFX** | `1.3.0` | Apache-2.0 | 70+ ready-made animations (bounce, fade, flip, slide, zoom, …) | Preset-driven; check reduced-motion |
| **Transit** | `2.0.0` | Apache-2.0 (verify) | Animation composition/DSL | Small community |
| **AnimatorFX** | — | Apache-2.0 | Keyframe animation editor + `AnimationView` runtime | Tool + runtime split; `.afx` files |
| **Custom `Timeline`/`AnimationTimer`** | ✅ built-in | — | Any motion, physics, particles | You own timing/lifecycle |

**Accessibility:** honor `Platform.getPreferences().isReducedMotion()` and provide a “reduce motion” setting. None of the libraries do this automatically.

---

## 14. Reactive and binding utilities

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **ReactFX** | `2.0-M5` | BSD-2 (verify) | Event streams, subscriptions, reactive operators | Stale (2016); still used by RichTextFX |
| **EasyBind** | `1.0.3` | BSD (verify) | Concise `monadic`/`select`/`map` bindings | Stale |
| **UndoFX** | `2.1.1` | BSD-2 | Undo/redo manager with merging | Maintenance |
| **WellBehavedFX** | `0.3.3` | BSD-2 | Composable event handlers | Stale |
| **Flowless** | `0.7.4` | BSD-2 | Virtualized scrolling for custom views | Low-level |
| **VirtualizedFX** | — | — | Virtualized table/grid | Verify API/version |

**Recommendation:** use plain JavaFX properties/bindings first. Add UndoFX if you need undo, Flowless if you need a custom virtualized view, and ReactFX only if you are already in that ecosystem.

---

## 15. Architecture, DI, and MVVM

| Library | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **Afterburner.fx** | `2.3.0` | Apache-2.0 | Lightweight MVP + dependency injection for FXML | Maintenance; small community |
| **FXMLKit** | `1.5.1` | Apache-2.0 | Automatic FXML wiring/DI | Newer; verify fit |
| **mvvmFX** | `1.8.0` | Apache-2.0 | MVVM framework with views/view-models | Stale (2023) |
| **TornadoFX** | — | Apache-2.0 | Kotlin DSL/framework | Unmaintained; Kotlin only |
| **Spring Boot + JavaFX** | — | Apache-2.0 | DI, configuration, lifecycle | Integration is manual; no official starter |
| **Guice / CDI / Dagger** | — | Apache-2.0 | DI containers | FXML controller factory wiring |
| **RetrofitFX** | — | Apache-2.0 | Retrofit calls back on the FX thread | Niche |

**Recommendation:** for most apps, a tiny `ControllerFactory` + constructor injection is enough. Adopt a framework only if it removes real boilerplate.

---

## 16. Testing, tooling, and packaging

| Tool | Version | License | What it gives you | Caveats |
|---|---|---|---|---|
| **TestFX** | `4.0.18` | EUPL-1.1 | UI testing: click, type, find nodes, assertions | Maintenance; EUPL license |
| **Monocle** | `21.0.2` | GPL-2 + CPE | Headless JavaFX platform for CI | GPL + Classpath Exception; version match |
| **ScenicView** | — | GPL-3.0 | Scene graph/CSS inspector | GPL; separate tool |
| **CSSFX** | — | Apache-2.0 | Live CSS reload during development | Stale |
| **FXLauncher** | — | Apache-2.0 | Auto-updating app launcher | Stale |
| **`jpackage`** | JDK | — | Native installers (MSI, DMG, DEB, RPM, AppImage) | JDK tool; per-platform builds |
| **Gluon Substrate** | — | Gluon | GraalVM native-image for JavaFX | Gluon toolchain; reflection config |
| **Scene Builder** | — | Free | Visual FXML editor | Gluon; separate download |
| **JFXCentral** | — | — | Community library/showcase directory | Reference site |
| **ShowcaseFX** | — | Apache-2.0 | `CssShowcaseView` for theme previews | Small utility |

---

## 17. Deployment targets

| Target | Approach | Notes |
|---|---|---|
| Desktop (Windows/macOS/Linux) | `jpackage`, JPMS, JavaFX SDK | Most mature path |
| Native image | Gluon Substrate / GraalVM | Reflection config, JavaFX modules, platform-specific |
| Web | JPro (commercial) | Runs JavaFX server-side, streams to browser |
| Mobile | Gluon Mobile + Charm (commercial) | iOS/Android; Charm controls |
| Embedded | Gluon Embedded / custom | ARM boards, kiosk |
| Headless CI | Monocle | No display required |

---

## 18. Cautions and legacy watchlist

| Library | Why to be careful |
|---|---|
| **JFoenix** | Uses internal APIs; no releases since 2020; breaks on modern JavaFX |
| **JFXtras** | Stale; inconsistent quality; license metadata unclear |
| **BootstrapFX** | Last release 2020; limited to CSS classes |
| **ReactFX** | Last release 2016; only use if already invested |
| **EasyBind** | Stale; plain bindings may be enough |
| **WellBehavedFX** | Stale; JavaFX event APIs improved since |
| **TornadoFX** | Unmaintained; Kotlin-only |
| **mvvmFX** | Stale; consider plain MVVM or FXMLKit |
| **Afterburner.fx** | Maintenance mode; tiny enough to fork |
| **GMapsFX / MapJFX** | Stale; WebView + Leaflet is more future-proof |
| **Gluon Maps** | GPL-3.0; early-access release |
| **ChartFX / JFreeChart / Orson** | LGPL/GPL/commercial — check your distribution model |
| **MaterialFX** | LGPL-3.0 — legal review for closed-source |
| **TestFX** | EUPL-1.1; maintenance mode |
| **ScenicView / Monocle** | GPL-family licenses |
| **WebView** | Old WebKit; security and modern-web limitations |

---

## 19. Selection guide by app type

| App type | Start with | Add |
|---|---|---|
| **CRUD / business app** | JavaFX built-ins + AtlantaFX | GemsFX, ValidatorFX, Ikonli, ControlsFX notifications |
| **Dashboard / monitoring** | JavaFX charts + AtlantaFX | Medusa, TilesFX, HanSolo Charts, custom Canvas |
| **IDE / editor** | RichTextFX + WorkbenchFX/DockFX | Ikonli, UndoFX, Flowless, custom command palette |
| **Scheduling / planning** | CalendarFX | FlexGanttFX (if Gantt), GemsFX date/time |
| **Document / media** | PDFViewFX + MediaView | JCEF (if modern web), jsvg, custom viewers |
| **Touch / mobile** | Gluon Mobile + Charm | KeyboardFX, PickerFX, GemsFX |
| **Data science / engineering** | HanSolo Charts / ChartFX | Medusa, custom Canvas, JFreeChart via SwingNode |
| **Legacy migration** | Keep JFoenix/JFXtras temporarily | Plan migration to AtlantaFX/GemsFX/MaterialFX |
| **Web deployment** | JPro | Same UI code; server-side rendering |

---

## 20. Dependency hygiene

- **Pin versions** in a Gradle version catalog or Maven `dependencyManagement`.
- **Check the JavaFX baseline.** A library built for JavaFX 11 may run on 27, but test it.
- **Check JPMS.** Look for `module-info.class` or a stable automatic module name.
- **Check transitive dependencies.** PDF (PDFBox), phone (libphonenumber), maps (tile SDKs), and WebView wrappers can be heavy.
- **Check licenses** before shipping: LGPL (MaterialFX, ChartFX, JFreeChart), GPL (Gluon Maps, Orson, ScenicView), EUPL (TestFX), MPL (DockFX), commercial (FlexGanttFX, Charm, JPro).
- **Prefer libraries that expose properties and CSS.** Closed black boxes are hard to theme and test.
- **Keep a fallback.** For critical components, wrap the library behind your own interface so you can replace it.
