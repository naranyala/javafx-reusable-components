# Awesome JavaFX Reusable Components

> A field guide to every reusable GUI building block in the JavaFX ecosystem — what ships in the box, what the community has already built, and what is still missing.

JavaFX is a strong UI toolkit with a deliberately small core. That is both its strength and its frustration: you get a solid set of controls, layouts, charts, and CSS theming, but modern application furniture — toasts, date-range pickers, tag fields, wizards, command palettes, data-grid toolbars, docking, skeleton loaders — is either third-party or something you build yourself.

This repository is a **catalog of those building blocks**, organized so you can answer three questions quickly:

1. **Does JavaFX already have it?**
2. **Is there a maintained library that does it well?**
3. **If not, what should I build, and how should I build it so it is genuinely reusable?**

It is documentation, not a framework. The code here is deliberately small, self-contained, and meant to be copied into your own project and adapted.

---

## Contents

- [Why a component layer?](#why-a-component-layer)
- [What “reusable” means](#what-reusable-means)
- [The three layers of reuse](#the-three-layers-of-reuse)
- [Start here](#start-here)
- [Code examples](#code-examples)
- [The 60-second tour](#the-60-second-tour)
- [Component families at a glance](#component-families-at-a-glance)
- [More component ideas](#more-component-ideas)
- [Components by abstraction level](#components-by-abstraction-level)
- [Quick picks](#quick-picks)
- [Build vs. buy](#build-vs-buy)
- [Anatomy of a reusable component](#anatomy-of-a-reusable-component)
- [Component contracts and lifecycle](#component-contracts-and-lifecycle)
- [Smallest useful component](#smallest-useful-component)
- [When to promote to a skinnable control](#when-to-promote-to-a-skinnable-control)
- [Choosing the shape](#choosing-the-shape)
- [Recipes](#recipes)
- [The missing-component map](#the-missing-component-map)
- [Theming and design tokens](#theming-and-design-tokens)
- [Accessibility baseline](#accessibility-baseline)
- [Testing and headless CI](#testing-and-headless-ci)
- [Packaging and JPMS](#packaging-and-jpms)
- [Performance rules of thumb](#performance-rules-of-thumb)
- [Anti-patterns](#anti-patterns)
- [Ecosystem snapshot (November 2026)](#ecosystem-snapshot-november-2026)
- [Roadmap](#roadmap)
- [FAQ](#faq)
- [Conventions](#conventions)
- [Contributing](#contributing)
- [License](#license)

---

## Why a component layer?

Every non-trivial JavaFX application eventually grows one. It starts with a `VBox` and a few `TextField`s. Then someone needs a “search box with a clear button”, then a tag input, then a toast, then a date range. Each is built in a different controller, with slightly different colors, different keyboard behavior, and different error handling.

A component layer is the deliberate version of that growth:

- **Consistency.** One badge, one empty state, one dialog style — not five.
- **Behavior reuse.** Debounce, keyboard navigation, validation, and focus management are written once and tested once.
- **Themeability.** Components consume design tokens, so dark mode and brand themes are a stylesheet change, not a rewrite.
- **Accessibility.** Roles, labels, focus order, and reduced-motion handling are part of the component contract instead of an afterthought.
- **Upgrade safety.** A third-party library can be wrapped behind your API, so replacing it later is a localized change.
- **Velocity.** New screens compose known parts instead of re-inventing interaction details.

The goal is not to build a framework. The goal is to make the **third or fourth** use of a pattern cheaper than the first, and to make the result consistent.

---

## What “reusable” means

“Reusable” is not a synonym for “extracted into a class”. A component is reusable when it satisfies most of these:

| Property | What it means in practice | Smell when missing |
|---|---|---|
| **Composable** | Works inside `HBox`, `VBox`, `GridPane`, `BorderPane`, or a custom pane without special setup. | Requires a specific parent or a full-page layout. |
| **Bindable** | State is exposed as JavaFX properties with a property triplet. | Callers must poll getters or wire listeners manually. |
| **Themeable** | Colors, spacing, radii, and fonts come from CSS or looked-up colors. | Hex colors and magic numbers in Java. |
| **Accessible** | Role, accessible text/help, focus traversal, keyboard operation, visible focus. | Mouse-only interaction; screen reader says “pane”. |
| **Localizable** | No user-visible literals; locale-aware formatting. | Hard-coded “Cancel”, “Loading…”, date formats. |
| **Testable** | Logic is separable from rendering; primary interaction has a TestFX test. | Tests require a real screen and a human. |
| **Disposable** | Listeners, timers, and animations are removed when the component goes away. | Memory grows as screens open and close. |
| **Packaged** | Clear module boundary, semantic version, published sources/Javadoc. | Copy-paste fork with no owner. |

A useful rule: **if you cannot use it twice without editing it, it is not reusable yet.**

---

## The three layers of reuse

### 1. Built-in — compose, don’t reinvent

Most “missing” components are a small composition of built-ins plus CSS. A tag field is a `TextField` + `FlowPane` + `HBox` chips. A toast is a `Popup`/`Stage` + `Timeline`. A skeleton is a `Region` + `Timeline`. Start here: fewer dependencies, better theming, full control.

### 2. Third-party — buy the hard parts

Use libraries where the hard part is genuinely hard or commodity: text editing (RichTextFX), calendars (CalendarFX), gauges (Medusa), PDF (PDFViewFX), icons (Ikonli), theming (AtlantaFX), validation (ValidatorFX). Prefer libraries that expose JavaFX properties and CSS, not closed black boxes.

### 3. Build-your-own — the differentiators

Build the components that encode *your* product’s interaction model: command palette, data-grid toolbar, filter builder, onboarding tour, domain-specific editors. The catalog’s [`ideas.md`](docs/catalog/ideas.md) ranks these by impact and effort.

```
                    ┌──────────────────────────────┐
                    │  Does JavaFX already have it? │
                    └──────────────┬───────────────┘
                           yes ────┴──── no
                            │             │
                 compose + CSS       ┌─────▼──────────────────────┐
                 (cheapest)          │ Is a maintained library a  │
                                     │ good fit (license, JavaFX, │
                                     │ a11y, performance)?        │
                                     └─────┬───────────────┬──────┘
                                       yes │               │ no
                                           │               │
                                    adopt + wrap      ┌────▼─────────────┐
                                    behind your API   │ Is it core to    │
                                                      │ your product?    │
                                                      └────┬────────┬────┘
                                                        yes│        │no
                                                           │        │
                                                        build    compose
```

---

## Start here

| Document | What it answers |
|---|---|
| [`docs/catalog/builtin.md`](docs/catalog/builtin.md) | Every built-in control, pane, chart, dialog, effect, and platform service — with the gaps each one leaves. |
| [`docs/catalog/third-party.md`](docs/catalog/third-party.md) | 55+ libraries: components, coordinates, versions, licenses, maintenance status, and caveats. |
| [`docs/catalog/patterns.md`](docs/catalog/patterns.md) | How to build reusable components the JavaFX way: `Control` + `Skin`, `fx:root`, CSS metadata, properties, validation, accessibility, i18n, testing, JPMS. |
| [`docs/catalog/ideas.md`](docs/catalog/ideas.md) | A prioritized backlog of 110+ components worth building, with API sketches and acceptance criteria. |
| [`docs/catalog/evaluation.md`](docs/catalog/evaluation.md) | A scorecard for choosing a library or deciding to build: license, maintenance, JavaFX compatibility, a11y, performance, packaging. |
| [`docs/catalog/README.md`](docs/catalog/README.md) | Index, legend, glossary, and the 60-second tour. |

## Build, demo launcher, and GUI smoke tests

Run the single-window gallery containing all 15 examples. It has a fuzzy-search field and a ranked demo list on the left; selecting an item opens its interactive preview on the right. Demos are created lazily when selected. Requires a graphical display:

```sh
./run.sh
# or: mvn javafx:run
```

Compile the examples and run the JavaFX smoke test (Java 21, JavaFX 21.0.13):

```sh
mvn test
```

`tests/java/ComponentSmokeTest.java` creates controls on the JavaFX Application Thread and checks basic state/behavior. It requires a working graphical display; this is a real JavaFX toolkit test, not a screenshot or pixel-level interaction suite. Dialog behavior is excluded because modal dialogs need an interaction driver. Add richer behavioral tests as component-specific cases.

## Code examples

The repository includes copyable JavaFX implementations in [`examples/javafx/`](examples/javafx/). Each example directory contains source code and a short README; examples with visual styling also include CSS. These are standalone samples, not a published library. The shared build targets JDK 21 and JavaFX 21.0.13.

| Example | What it demonstrates |
|---|---|
| [`search/`](examples/javafx/search/) | Search field with clear button, bindable text, and debounced callback. |
| [`toast/`](examples/javafx/toast/) | Transient notification overlay with fade animation and cleanup. |
| [`empty-state/`](examples/javafx/empty-state/) | Empty-state composition with title, message, and optional action. |
| [`form-field/`](examples/javafx/form-field/) | Text-field validation with inline error feedback and CSS invalid state. |
| [`progress-overlay/`](examples/javafx/progress-overlay/) | Blocking loading overlay for a content pane. |
| [`async-search/`](examples/javafx/async-search/) | Debounced background search with cancellation and stale-result protection. |
| [`dialog-service/`](examples/javafx/dialog-service/) | Owner-aware confirmation and error dialogs using JavaFX `Alert`. |
| [`keyboard-shortcuts/`](examples/javafx/keyboard-shortcuts/) | Scene-scoped shortcut registration, conflict detection, and cleanup. |
| [`tag-input/`](examples/javafx/tag-input/) | Tag chips with duplicate prevention and basic keyboard interaction. |
| [`wizard/`](examples/javafx/wizard/) | Multi-step flow with validation guards, navigation, and progress. |
| [`autosave/`](examples/javafx/autosave/) | Debounced background saving with status, retry, and disposal. |
| [`demo/ValidatedFormDemo.java`](examples/javafx/demo/ValidatedFormDemo.java) | Multi-field validation, submit gating, and first-invalid focus. |
| [`demo/CommandPaletteDemo.java`](examples/javafx/demo/CommandPaletteDemo.java) | Keyboard-opened command palette with filtering and navigation. |
| [`demo/PaginatedSearchTableDemo.java`](examples/javafx/demo/PaginatedSearchTableDemo.java) | Async search, paging, sorting, loading, and empty results. |
| [`demo/ThemeSwitcherDemo.java`](examples/javafx/demo/ThemeSwitcherDemo.java) | Runtime light/dark CSS theme with persisted preference. |

See [`TODOS.md`](TODOS.md) for the implementation roadmap and remaining validation work.

### Reading paths

| If you are… | Read, in order |
|---|---|
| **Building an app now** | [Quick picks](#quick-picks) → [Recipes](#recipes) → [`third-party.md`](docs/catalog/third-party.md) |
| **Building a design system** | [Theming](#theming-and-design-tokens) → [`patterns.md`](docs/catalog/patterns.md) → [`evaluation.md`](docs/catalog/evaluation.md) |
| **Publishing a component library** | [`patterns.md`](docs/catalog/patterns.md) → [Packaging](#packaging-and-jpms) → [Testing](#testing-and-headless-ci) |
| **Choosing between libraries** | [`evaluation.md`](docs/catalog/evaluation.md) → [`third-party.md`](docs/catalog/third-party.md) |
| **Filling an ecosystem gap** | [`builtin.md` § Gap map](docs/catalog/builtin.md#12-gap-map--built-in-vs-what-you-build) → [`ideas.md`](docs/catalog/ideas.md) |

---

## The 60-second tour

**Built into JavaFX (as of JavaFX 27):**

- ~40 controls: buttons, text inputs, combo boxes, list/table/tree views, tab panes, split panes, pagination, date picker, color picker, spinner, slider, progress indicators, menus, toolbars, dialogs.
- 10 layout panes: `Pane`, `Region`, `StackPane`, `HBox`, `VBox`, `FlowPane`, `TilePane`, `GridPane`, `BorderPane`, `AnchorPane`.
- 8 charts: line, area, stacked area, bar, stacked bar, scatter, bubble, pie.
- Graphics: `Canvas`, shapes, `SVGPath`, effects, transitions, `AnimationTimer`, `Timeline`.
- Media and web: `MediaView`, `WebView` (WebKit), `HTMLEditor`.
- Platform services: clipboard, drag-and-drop, file choosers, `Screen`, `Robot`, system menu bar.
- Data plumbing: observable properties, bindings, filtered/sorted lists, `Task`/`Service`, FXML, `ResourceBundle`, CSS theming.

**Not built in (the interesting part):**

- Toasts, snackbars, notification centers, banners.
- Date-range pickers, time pickers, duration pickers, month/year pickers.
- Tag/token fields, search fields with suggestions, password strength meters, masked/number/currency fields.
- Wizards, steppers, command palettes, coach marks, onboarding tours.
- Data-grid filter bars, column choosers, density controls, export, inline editing, empty states.
- Docking frameworks, detachable tabs, collapsible side panels, responsive breakpoints.
- Skeleton loaders, shimmer, busy overlays, async/loading buttons.
- Rich text/code editors, diff viewers, markdown editors, JSON viewers.
- Gantt charts, calendars, kanban boards, gauges, dashboards, heatmaps, network graphs.
- Theming beyond Modena: dark mode, design-system tokens, live theme switching.

---

## Component families at a glance

The catalog is easier to navigate by **family** than by class name. This is the whole surface, including the gaps.

| Family | What JavaFX gives you | Typical gaps | Where to look |
|---|---|---|---|
| **Inputs** | `TextField`, `TextArea`, `PasswordField`, `ComboBox`, `ChoiceBox`, `DatePicker`, `ColorPicker`, `Spinner`, `Slider`, `CheckBox`, `RadioButton` | Tag/token, search, number/currency, time, date range, multi-select, password strength | GemsFX, ControlsFX, build |
| **Feedback** | `ProgressBar`, `ProgressIndicator`, `Tooltip`, `Alert` | Toast, banner, empty state, skeleton, busy overlay, async button | ControlsFX, GemsFX, build |
| **Navigation** | `TabPane`, `Accordion`, `TitledPane`, `SplitPane`, `MenuBar`, `ToolBar`, `Pagination`, `Hyperlink` | Wizard, stepper, command palette, breadcrumbs, docking, drawer | ControlsFX, DockFX, WorkbenchFX, build |
| **Data** | `ListView`, `TableView`, `TreeView`, `TreeTableView` | Filter bar, column chooser, inline editing, master-detail, property sheet | GemsFX, build |
| **Editors** | `TextArea`, `HTMLEditor`, `ColorPicker` | Code editor, diff, markdown, JSON/log viewer, rich text | RichTextFX, build |
| **Visualization** | 8 chart types, `Canvas`, shapes, `SVGPath` | Zoom/pan, crosshair, heatmap, network, Gantt, gauges, maps | ChartFX, Medusa, TilesFX, CalendarFX, build |
| **Windows & overlays** | `Stage`, `Popup`, `Dialog`, `Tooltip`, `ContextMenu` | Toast, popover, drawer, coach marks, tray, notification center | ControlsFX, FXTrayIcon, build |
| **Platform** | Clipboard, drag-and-drop, `FileChooser`, `Screen`, `Robot`, preferences | File drop zone, recent files, global shortcuts, single-instance | Build |
| **Theming & layout** | CSS, Modena, 10 layout panes | Design tokens, dark mode, density, RTL, responsive breakpoints | AtlantaFX, build |

---

## More component ideas

The catalog focuses on reusable building blocks, not only standalone controls. The ideas below are prompts for product-specific components and useful subvariants that can be easy to overlook. They are inspiration, not claims that every item needs a dedicated library or a custom control; many are compositions of built-ins. Check the linked catalog pages and evaluate current libraries before adopting one.

### Inputs and forms

- **Autocomplete and typeahead:** suggestions from local or remote data, loading/no-match states, keyboard selection, and clearable search.
- **Multi-select with chips:** selected values displayed as removable tokens, with accessible keyboard navigation and overflow handling.
- **Masked and locale-aware fields:** phone, postal code, currency, percentage, and numeric inputs that respect locale conventions and validation.
- **Range sliders:** dual-thumb selection with readable values, keyboard support, and minimum-gap constraints.
- **File and path pickers:** recent locations, validation, drag-and-drop, and clear display of long paths; wrap native choosers where appropriate.
- **Color palettes:** swatches, recent colors, opacity, and accessible names in addition to a basic color picker.
- **Date/time variants:** date and time ranges, month/year selection, duration entry, presets, and timezone-aware display.

### Feedback and application state

- **Inline validation summary:** a form-level list of errors that links or focuses the corresponding fields.
- **Confirmation patterns:** destructive-action confirmation, typed confirmation for high-impact actions, and non-modal alternatives where suitable.
- **Cancelable progress:** determinate/indeterminate progress with cancellation, completion, and failure states.
- **Connectivity status:** offline, reconnecting, and stale-data indicators for applications that depend on remote services.
- **Undoable notifications:** a notification with a time-bounded undo action, distinct from a passive toast.

### Navigation and commands

- **Breadcrumbs:** hierarchical navigation with overflow behavior for deep paths.
- **Navigation drawers and nested navigation:** collapsible navigation for dense apps, preserving selection and keyboard behavior.
- **View history:** back/forward navigation, recently visited views, and state restoration where the app has meaningful navigation history.
- **Tab variants:** tab overflow menus, close/reorder behavior, detachable tabs, and persistence of selected tabs.
- **Keyboard help:** shortcut overlays, searchable command/help menus, and discoverable key bindings.

### Data and content views

- **Grouped, pivot, and tree-grid views:** hierarchical or summarized data presentations beyond a flat `TableView`.
- **Timeline views:** virtualized event/activity timelines and scheduling views, with zoom and range navigation where needed.
- **Reusable query builders:** filter and sort builders, saved views, and clear/reset affordances.
- **Bulk-action toolbars:** selection counts, select-all semantics, and actions that adapt to mixed selections.
- **Image and attachment viewers:** preview, zoom, crop, rotate, download, and file metadata for common attachment workflows.
- **Rich-text toolbars and markdown preview:** editing actions and synchronized source/preview modes around an editor component.
- **Media controls:** play/pause, seek, volume, captions, and playback status for audio/video content.

### Visualization

- **Specialized charts:** funnel, histogram, candlestick, and distribution plots when the domain requires them.
- **Geo visualizations:** maps with markers, layers, selection, and accessible alternatives to map-only information.
- **Graph/network views:** node and edge exploration, selection, layout, zoom, and navigation for relationship data.
- **Timeline and Gantt variants:** resource scheduling, dependencies, milestones, and zoomable time ranges.

### Layout, windows, and cross-cutting behavior

- **Adaptive layouts:** responsive breakpoints and compact/expanded arrangements for resizable desktop windows and embedded displays.
- **Persistent split panes:** remembered divider positions and sensible minimum sizes.
- **Floating palettes and utility windows:** detachable tools, inspectors, and multi-window workflows with ownership and focus rules.
- **Window management:** restore size and position, handle multiple monitors, and recover safely when a display configuration changes.
- **Drag-and-drop affordances:** insertion markers, drop targets, validation feedback, and keyboard-accessible alternatives.
- **Localization-aware formatting:** reusable date, number, currency, and pluralized-message presentation.
- **Motion preferences:** transitions that respect reduced-motion settings and still communicate state changes without animation.

For a prioritized build backlog and acceptance criteria, see [`ideas.md`](docs/catalog/ideas.md). For library options and caveats, see [`third-party.md`](docs/catalog/third-party.md).

---

## Components by abstraction level

A component catalog is easier to apply when it distinguishes **primitives** from **composed features**. Primitives provide one reusable behavior or visual building block. Composed features combine primitives, domain logic, and application state into a workflow. Many useful components sit between these levels; the distinction is a design aid, not a strict taxonomy.

### Low-level primitives

These are small building blocks that can be reused across screens and larger components. Keep their APIs focused and avoid tying them to one product workflow.

- **Overlays and focus:** popovers, anchored tooltips, overlay positioning, focus traps, and focus restoration after dialogs or popups close.
- **Layout mechanics:** resizable dividers, split-pane handles, draggable/reorderable items, and helpers for persisting layout state.
- **Selection:** reusable selection models, tri-state selection, range selection, and selection synchronization across views.
- **Data rendering:** cell editors and renderers, validation decorations, and consistent empty/loading/error cell states.
- **Keyboard and focus utilities:** focus management, roving tab index, keyboard navigation helpers, and a shortcut registry.
- **Scrolling and virtualization:** scroll-to-item helpers, virtual-flow utilities, and viewport-aware loading for large content.
- **System integrations:** clipboard copy/paste adapters and drag-and-drop adapters with clear validation and drop feedback.
- **Shared state primitives:** loading, empty, error, retry, and status presentations that can be composed into screens.

### High-level composed components

These combine multiple controls and behaviors to deliver a recognizable user task. Prefer composition and configurable slots over one large, inflexible control.

- **Application shell:** coordinated navigation, top bar, workspace, status bar, and window-level commands.
- **Master-detail and dashboard templates:** reusable page structures for selecting an item, viewing details, and arranging summary panels.
- **Search-and-results experiences:** query input, filters, sort, result list/table, pagination or incremental loading, and no-results states.
- **Data browsers:** filterable datasets, saved views, bulk actions, selection summaries, and column configuration.
- **Multi-step workflows:** wizard steps, progress, validation, back/next behavior, and recovery from interrupted work.
- **Approval and onboarding flows:** review/confirm actions, coach marks, guided tours, and contextual help.
- **Import/export workflows:** file selection, field mapping, validation summaries, progress, cancellation, and downloadable error reports.
- **Authentication and session UI:** sign-in states, expired-session handling, and permission-aware actions. Keep authentication and authorization policy in application services; the UI reflects their state rather than acting as the security boundary.
- **Chat and activity feeds:** chronological updates, attachments, reactions, grouping, and incremental loading.

### Choosing the right level

- Start with a **primitive** when the behavior repeats across unrelated screens or needs its own focused testing.
- Build a **composed component** when it represents a complete, repeated user task and has a stable configuration surface.
- Keep domain-specific policy in services or view models; let UI components present state and report user intent.
- Avoid both extremes: duplicating the same workflow on every screen, and building a generic framework before real use cases establish the right API.

Several entries above are already mentioned elsewhere in this guide—for example, master-detail, onboarding, drag-and-drop, and loading/empty states. This section groups them by level of composition rather than introducing a separate inventory. See [`ideas.md`](docs/catalog/ideas.md) for prioritization and [`patterns.md`](docs/catalog/patterns.md) for implementation patterns.

---

## Quick picks

| I need… | Reach for… | Layer |
|---|---|---|
| A standard form | `TextField`, `ComboBox`, `DatePicker`, `Spinner` | Built-in |
| A toast/notification | ControlsFX `Notifications`, GemsFX `InfoCenterPane`, or build a `ToastHost` | Third-party / build |
| A date range | GemsFX `DateRangePicker` | Third-party |
| A time picker | GemsFX `TimePicker`, JFXtras `LocalTimePicker` | Third-party |
| A tag/token input | GemsFX `TagsField` | Third-party |
| A search box with suggestions | GemsFX `SearchTextField`, ControlsFX `SearchableComboBox` | Third-party |
| A wizard | ControlsFX `Wizard` (in `org.controlsfx.dialog`), or build one | Third-party / build |
| A modern theme | AtlantaFX (JavaFX 27) or a custom token layer; JMetro/BootstrapFX for legacy stacks | Third-party |
| Icons | Ikonli (FontAwesome, Material, Feather, Bootstrap, …) | Third-party |
| A code editor | RichTextFX `CodeArea` | Third-party |
| A form framework | FormsFX + ValidatorFX | Third-party |
| A settings screen | PreferencesFX | Third-party |
| A calendar | CalendarFX | Third-party |
| A gauge/dashboard tile | Medusa + TilesFX | Third-party |
| A PDF viewer | PDFViewFX | Third-party |
| A map | Gluon Maps, GMapsFX, or `WebView` + Leaflet | Third-party |
| A dockable workspace | DockFX, WorkbenchFX | Third-party |
| A ribbon | FXRibbon | Third-party |
| A system tray icon | FXTrayIcon | Third-party |
| Charts with zoom/crosshair/tooltips | ChartFX or build chart plugins | Third-party / build |
| A virtualized custom list | Flowless (or built-in virtualized cells) | Third-party |
| A command palette | Build it (no dominant library) | Build |
| A data-grid toolbar/filter bar | Build it (GemsFX `FilterView` helps) | Build |
| A skeleton loader | GemsFX `Skeleton`, or build one | Third-party / build |
| A kanban board | Build it (no mature JavaFX library) | Build |
| A diff viewer | Build it on RichTextFX | Build |
| A JSON tree viewer | Build it on `TreeView`/RichTextFX | Build |
| A whiteboard/canvas editor | Build it on `Canvas` | Build |

---

## Build vs. buy

The default should be **compose**, not depend. Dependencies are not free: they bring licenses, transitive jars, JavaFX compatibility constraints, security surface, and upgrade work. Adopt when the hard part is genuinely hard, and wrap the library behind your own API so you can leave later.

| Situation | Do | Why |
|---|---|---|
| The built-in control is 80% right | Compose it and add CSS/behavior | No dependency; full theme control |
| The hard part is a domain engine (text layout, PDF, calendars, charts) | Adopt a proven library | Re-implementing is months of work |
| The library is unmaintained but small | Vendor the source, or rebuild the 20% you need | Avoid a dead dependency with a license |
| The component encodes your product’s workflow | Build it | It is a differentiator, not commodity |
| You need one feature from a large suite | Check for a smaller alternative first | Transitive weight and version conflicts |
| The library is LGPL/GPL/commercial | Evaluate distribution and legal constraints before prototyping | License can invalidate the design |
| You are unsure | Prototype both for a day; score with [`evaluation.md`](docs/catalog/evaluation.md) | Cheap evidence beats opinion |

**Wrapping rule.** Even when you adopt, expose your own type:

```java
// Do not leak the library type through your whole app.
public final class Notifications {
    private final NotificationPane pane; // ControlsFX, internal

    public void success(String message) { /* map to library API */ }
    public void error(String message, Throwable cause) { /* ... */ }
}
```

If the library disappears, you change one class, not two hundred call sites.

---

## Anatomy of a reusable component

A production component usually has four parts, even if they live in one file at first:

```
┌──────────────────────────────────────────────────────────────┐
│  Public API                                                  │
│  properties · style classes · pseudo-classes · events        │
├──────────────────────────────────────────────────────────────┤
│  Behavior / rendering                                        │
│  skin or composite nodes · input · layout · animation        │
├──────────────────────────────────────────────────────────────┤
│  Style                                                       │
│  tokens · states · sizes · focus ring                        │
├──────────────────────────────────────────────────────────────┤
│  Contract                                                    │
│  module exports · accessibility · i18n · tests · semver      │
└──────────────────────────────────────────────────────────────┘
```

The five rules that matter most:

1. **No-arg constructor.** FXML, Scene Builder, and reflection need it.
2. **Property triplet.** `xxxProperty()`, `getXxx()`, `setXxx()`; never expose the backing field.
3. **Style class in the constructor.** Callers and CSS need a stable hook.
4. **State in pseudo-classes.** `:invalid`, `:loading`, `:empty`, `:read-only` — not inline styles.
5. **Dispose what you create.** Listeners, timelines, executors, and popups.

---

## Component contracts and lifecycle

A reusable component needs a contract for more than its getters and setters. Decide which state is caller-owned, what happens when inputs are invalid, how events are reported, and who owns work that outlives a screen. These decisions prevent subtle surprises when a component is composed into a larger application.

### Design the public API around state

Expose stable state as JavaFX properties when callers may bind to it. Keep implementation nodes private: returning the internal `TextField` or `Label` lets callers bypass validation and makes future skin changes breaking changes. Prefer semantic properties and events over exposing child controls.

```java
public final class SearchField extends HBox {
    private final TextField input = new TextField();

    public SearchField() {
        getStyleClass().add("search-field");
        input.setOnAction(event -> fireEvent(new ActionEvent(this, this)));
        getChildren().add(input);
    }

    public StringProperty queryProperty() { return input.textProperty(); }
    public String getQuery() { return input.getText(); }
    public void setQuery(String query) { input.setText(query); }
}
```

This sketch forwards the text field's action as an action event from the composite; a complete component should define the event contract explicitly (for example, a dedicated event type or documented action event). Document whether `null` is allowed, whether properties are writable, and when events fire. Do not provide both a property and a second source of truth for the same state.

### Define bounds, ownership, and failure behavior

- **Constrain values at the boundary.** Clamp, reject, or normalize values consistently; document which policy applies. Do not silently change caller input without a clear contract.
- **Respect bindings.** A bound property is read-only to its owner; avoid calling `set()` on a property that may be bound. Use `isBound()` only when the API explicitly needs to handle both ownership modes.
- **Keep validation observable.** Expose validity and messages as state; do not make callers scrape CSS classes or labels to discover errors.
- **Keep failures visible.** Background task exceptions should reach an error callback/property or application-level service, not be swallowed or logged without context.
- **Make defaults useful.** A freshly constructed component should be safe to display and should not require a sequence of undocumented initialization calls.

### Treat disposal as part of the API

JavaFX has no universal component-disposal hook. A parent removing a node does not automatically stop a `Timeline`, detach listeners registered elsewhere, or cancel a task. If a component owns those resources, give it an explicit lifecycle (for example, `close()` or `dispose()`) and document who calls it. Make disposal idempotent.

```java
public final class TimedStatus extends StackPane implements AutoCloseable {
    private final PauseTransition timeout = new PauseTransition(Duration.seconds(4));
    private boolean closed;

    public TimedStatus() {
        timeout.setOnFinished(event -> setVisible(false));
    }

    public void showFor(Duration duration) {
        if (closed) throw new IllegalStateException("Component is closed");
        timeout.setDuration(duration);
        setVisible(true);
        timeout.playFromStart();
    }

    @Override public void close() {
        if (closed) return;
        closed = true;
        timeout.stop();
        timeout.setOnFinished(null);
    }
}
```

This example uses explicit ownership: the owner calls `close()` when the component is permanently retired. Removing a node from a scene is not always equivalent to permanent disposal because some applications detach and later reuse views. If you choose to dispose on detachment, document that behavior and account for reattachment. Avoid relying on `finalize()` or garbage collection for cleanup.

### Guard asynchronous results

For asynchronous components, define cancellation and stale-result behavior. Canceling a `Task` is cooperative; the work must check cancellation where appropriate. A query sequence number is a simple way to prevent an older request from overwriting newer results:

```java
private long requestVersion;
private boolean disposed;

private void search(String query) {
    long version = ++requestVersion;
    Task<List<Row>> task = new Task<>() {
        @Override protected List<Row> call() throws Exception {
            return repository.search(query);
        }
    };
    task.setOnSucceeded(event -> {
        if (version == requestVersion && !disposed) {
            rows.setAll(task.getValue());
        }
    });
    executor.execute(task);
}
```

Run scene-graph updates on the JavaFX Application Thread, and shut down any executor the component itself created. Prefer an injected/shared executor when task ownership belongs to the application. The surrounding view should cancel or invalidate pending work during disposal.

---

## Smallest useful component

A badge is a good first component: visual, stateful, themeable, and small enough to read in one sitting.

**`Badge.java`**

```java
package com.example.ui.badge;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class Badge extends StackPane {

    private static final PseudoClass DOT = PseudoClass.getPseudoClass("dot");

    private final Label label = new Label();
    private final BooleanProperty dot = new SimpleBooleanProperty(this, "dot") {
        @Override protected void invalidated() {
            pseudoClassStateChanged(DOT, get());
        }
    };

    public Badge() {
        getStyleClass().add("badge");
        label.getStyleClass().add("badge-label");
        getChildren().add(label);

        setAccessibleRole(AccessibleRole.TEXT);
        accessibleTextProperty().bind(label.textProperty());
    }

    public final StringProperty textProperty() { return label.textProperty(); }
    public final String getText() { return label.getText(); }
    public final void setText(String value) { label.setText(value); }

    public final BooleanProperty dotProperty() { return dot; }
    public final boolean isDot() { return dot.get(); }
    public final void setDot(boolean value) { dot.set(value); }
}
```

**`badge.css`**

```css
.badge {
    -fx-background-color: -fx-accent;
    -fx-background-radius: 999;
    -fx-padding: 2 8 2 8;
}

.badge .badge-label {
    -fx-text-fill: white;
    -fx-font-size: 11px;
    -fx-font-weight: bold;
}

.badge:dot {
    -fx-padding: 0;
    -fx-min-width: 10;
    -fx-min-height: 10;
    -fx-pref-width: 10;
    -fx-pref-height: 10;
}

.badge:dot .badge-label {
    -fx-opacity: 0;
}

.badge-success { -fx-background-color: #16a34a; }
.badge-warning { -fx-background-color: #d97706; }
.badge-danger  { -fx-background-color: #dc2626; }
```

**Usage**

```java
Badge count = new Badge();
count.setText("12");

Badge online = new Badge();
online.setDot(true);
online.getStyleClass().add("badge-success");

HBox row = new HBox(8, new Label("Inbox"), count, online);
```

Why this is reusable:

- It works in any `Parent` because it is a `StackPane`.
- `text` and `dot` are bindable properties.
- Colors come from `-fx-accent` or a variant style class.
- `:dot` is a state, so CSS can restyle it without Java changes.
- Accessible text tracks the label automatically.

---

## When to promote to a skinnable control

Use a composite (`HBox`/`VBox`/`StackPane` subclass) while the component is a fixed arrangement. Promote to `Control` + `Skin` when you need:

- custom rendering or layout that CSS cannot express,
- a replaceable skin (third parties re-skin without forking),
- CSS metadata for themeable values,
- behavior that is easier to test separately from the scene graph.

The public half stays small:

```java
public class Rating extends Control {

    private static final PseudoClass EMPTY = PseudoClass.getPseudoClass("empty");
    private final IntegerProperty value = new SimpleIntegerProperty(this, "value", 0);

    public Rating() {
        getStyleClass().add("rating");
        setAccessibleRole(AccessibleRole.SLIDER);
        setFocusTraversable(true);

        value.addListener((obs, old, v) ->
            pseudoClassStateChanged(EMPTY, v.intValue() == 0));
    }

    public final IntegerProperty valueProperty() { return value; }
    public final int getValue() { return value.get(); }
    public final void setValue(int value) { this.value.set(value); }

    @Override protected Skin<?> createDefaultSkin() {
        return new RatingSkin(this);
    }
}
```

The skin builds the stars, handles clicks, and listens to the control’s properties. The control never adds children — `Control` is not a `Parent`. See [`patterns.md` § 2](docs/catalog/patterns.md#2-pattern-a--control--skin-recommended-for-real-controls) for the full implementation, CSS metadata, and pseudo-class wiring.

---

## Choosing the shape

Most component mistakes are shape mistakes. Pick the simplest shape that can express the behavior:

| Shape | Use when | Cost | Examples |
|---|---|---|---|
| **Compose built-ins** (`HBox`, `VBox`, `StackPane`) | Fixed arrangement, no custom rendering | Lowest | Empty state, toolbar, form row, badge |
| **`fx:root` FXML composite** | Fixed layout that designers should edit | Low | Search box, dialog content, settings page |
| **`Control` + `Skin`** | Custom rendering, CSS metadata, replaceable skin | Medium | Rating, tag field, date-range picker |
| **Custom `Pane`** | New layout algorithm | Medium | Equal columns, masonry, radial layout |
| **`Canvas` + `AnimationTimer`** | Dense or per-pixel visuals | High | Charts, heatmap, signature pad, particle effects |

Rules of thumb:

- If it is a **fixed composition**, start with a composite. Do not pay the `Control`/`Skin` tax early.
- If it needs **CSS metadata** or third-party re-skinning, use `Control` + `Skin`.
- If it is **mostly drawing**, use `Canvas` inside a `Region`; do not create thousands of nodes.
- If it is **mostly layout**, extend `Pane` and implement `layoutChildren()`.
- If it needs **FXML**, use `fx:root` with the composite as both root and controller, and expose properties instead of raw nodes.

---

## Recipes

Short, copyable compositions for the gaps you hit first. Each recipe is intentionally minimal; the linked catalog sections cover the production details.

### Toast without a library

```java
public static void toast(StackPane host, String message) {
    Label toast = new Label(message);
    toast.getStyleClass().add("toast");
    toast.setAccessibleRole(AccessibleRole.TEXT);
    StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
    StackPane.setMargin(toast, new Insets(0, 0, 24, 0));
    host.getChildren().add(toast);

    FadeTransition in = new FadeTransition(Duration.millis(150), toast);
    in.setFromValue(0);
    in.setToValue(1);

    PauseTransition stay = new PauseTransition(Duration.seconds(3));
    stay.setOnFinished(e -> {
        FadeTransition out = new FadeTransition(Duration.millis(200), toast);
        out.setFromValue(1);
        out.setToValue(0);
        out.setOnFinished(done -> host.getChildren().remove(toast));
        out.play();
    });

    in.play();
    stay.play();
}
```

**Production notes:** queue messages, cap visible toasts, pause on hover, add actions, and honor `Platform.getPreferences().isReducedMotion()`. See [`ideas.md` § ToastHost](docs/catalog/ideas.md#1-toasthost--notificationcenter).

### Debounced search with cancellation

```java
private Task<List<Row>> running;

private void installSearch() {
    PauseTransition debounce = new PauseTransition(Duration.millis(250));

    debounce.setOnFinished(e -> {
        if (running != null) {
            running.cancel();
        }
        Task<List<Row>> task = new Task<>() {
            @Override protected List<Row> call() throws Exception {
                return repository.search(field.getText());
            }
        };
        task.setOnSucceeded(ev -> table.getItems().setAll(task.getValue()));
        task.setOnFailed(ev -> errors.show(task.getException()));
        running = task;
        Thread.startVirtualThread(task);
    });

    field.textProperty().addListener((obs, old, text) -> debounce.playFromStart());
}
```

**Production notes:** ignore stale results (compare the query), show a loading state, and cancel on dispose. `Thread.startVirtualThread` requires Java 21+.

### Invalid form field state

```java
private static final PseudoClass INVALID = PseudoClass.getPseudoClass("invalid");

validator.validProperty().addListener((obs, wasValid, valid) -> {
    pseudoClassStateChanged(INVALID, !valid);
    setAccessibleHelp(valid ? null : "Fix the highlighted fields");
});
```

```css
.form-field:invalid .text-field {
    -fx-border-color: -fx-error;
}
```

**Production notes:** show a message, not just a red border; focus the first invalid field on submit; announce the error. See [`patterns.md` § 8](docs/catalog/patterns.md#8-validation).

### Theme tokens and system dark mode

```css
.root {
    -app-bg: #ffffff;
    -app-surface: #f8fafc;
    -app-text: #0f172a;
    -app-muted: #64748b;
    -app-border: #e2e8f0;
    -app-accent: #2563eb;
    -app-error: #dc2626;

    -fx-base: -app-bg;
    -fx-background: -app-bg;
    -fx-control-inner-background: -app-surface;
    -fx-text-base-color: -app-text;
    -fx-accent: -app-accent;
    -fx-focus-color: -app-accent;
    -fx-faint-focus-color: transparent;
}
```

```java
import javafx.application.ColorScheme;
import javafx.application.Platform;
import javafx.scene.Scene;

public final class ThemeManager {

    private final Scene scene;
    private final String lightCss;
    private final String darkCss;

    public ThemeManager(Scene scene, String lightCss, String darkCss) {
        this.scene = scene;
        this.lightCss = lightCss;
        this.darkCss = darkCss;
    }

    public void apply(boolean dark) {
        scene.getStylesheets().setAll(dark ? darkCss : lightCss);
    }

    public void followSystem() {
        var prefs = Platform.getPreferences();
        apply(prefs.getColorScheme() == ColorScheme.DARK);
        prefs.colorSchemeProperty().addListener((obs, old, scheme) ->
            apply(scheme == ColorScheme.DARK));
    }
}
```

**Production notes:** a manual override must win over the system listener; persist it; re-apply on scene changes. `Platform.getPreferences()` is available on JavaFX 22+, with color-scheme and reduced-motion properties on JavaFX 24+.

### Accessible custom control

```java
setAccessibleRole(AccessibleRole.BUTTON);
setAccessibleText("Add item");
setAccessibleHelp("Press Enter to add the current text");
setFocusTraversable(true);

setOnKeyPressed(e -> {
    switch (e.getCode()) {
        case ENTER, SPACE -> { addItem(); e.consume(); }
        default -> { }
    }
});
```

**Production notes:** keep a visible focus ring, do not rely on color alone, and test with keyboard only before testing with a screen reader.

### Virtualized list cell

```java
listView.setFixedCellSize(32);
listView.setCellFactory(view -> new ListCell<>() {
    @Override protected void updateItem(Row row, boolean empty) {
        super.updateItem(row, empty);
        setText(empty || row == null ? null : row.title());
    }
});
```

**Production notes:** create nodes in the cell constructor, not in `updateItem`; avoid bindings per cell; use `Flowless` for custom virtualized views.

### Empty state

```java
VBox empty = new VBox(8,
    new Label("No projects yet"),
    new Label("Create a project to get started."),
    new Button("New project"));
empty.getStyleClass().add("empty-state");
empty.setAlignment(Pos.CENTER);
```

**Production notes:** make the title/description/action configurable, use an illustration slot, and keep the primary action keyboard-focusable. See [`ideas.md` § EmptyState](docs/catalog/ideas.md#7-emptystate).

### Keyboard shortcut

```java
scene.getAccelerators().put(
    new KeyCodeCombination(KeyCode.K, KeyCombination.SHORTCUT_DOWN),
    palette::show);
```

**Production notes:** use `SHORTCUT_DOWN` so the modifier maps to Command on macOS and Control elsewhere; show shortcuts in menus and tooltips.

---

## The missing-component map

A curated view of the gaps. ✅ built-in, ⚠️ partial, ❌ missing. “Verdict” is the default recommendation, not a rule.

### Everyday app furniture

| Need | In the box | Best starting point | Verdict |
|---|---|---|---|
| Toast / snackbar | ❌ `Popup` only | ControlsFX `Notifications`, GemsFX `InfoCenterPane` | Adopt or build a host |
| Inline banner | ⚠️ | ControlsFX `NotificationPane` | Compose |
| Dialog service | ⚠️ `Alert`/`Dialog` | ControlsFX dialogs | Wrap behind your API |
| Wizard | ❌ | ControlsFX `Wizard` | Adopt or build |
| Command palette | ❌ | — | Build |
| Date range | ❌ | GemsFX `DateRangePicker` | Adopt |
| Time picker | ❌ | GemsFX `TimePicker`, JFXtras | Adopt |
| Month/year picker | ❌ | — | Build |
| Tag / token field | ❌ | GemsFX `TagsField` | Adopt |
| Search field | ⚠️ `TextField` | GemsFX `SearchTextField` | Adopt or wrap |
| Number / currency field | ⚠️ `TextFormatter` | Build | Build |
| Password strength | ❌ | — | Build |
| Multi-select combo | ❌ | ControlsFX `CheckComboBox` | Adopt |
| Stepper | ❌ | — | Build |
| Empty state | ❌ | — | Build |
| Skeleton / shimmer | ❌ | GemsFX `Skeleton` | Adopt or build |
| Busy overlay | ❌ | GemsFX | Build |
| Async / loading button | ❌ | — | Build |
| File drop zone | ⚠️ drag-and-drop | Build | Build |
| Coach marks / tour | ❌ | `Popup` | Build |

### Data and productivity

| Need | In the box | Best starting point | Verdict |
|---|---|---|---|
| Data-grid toolbar | ❌ | GemsFX `FilterView` | Build |
| Column chooser | ❌ | — | Build |
| Inline editing | ⚠️ `TableView` | Build | Build |
| Master-detail | ❌ | `SplitPane` | Build |
| Property sheet / inspector | ❌ | — | Build |
| Settings screen | ❌ | PreferencesFX | Adopt |
| Form framework | ❌ | FormsFX + ValidatorFX | Adopt |
| Code editor | ⚠️ `TextArea` | RichTextFX | Adopt |
| Diff viewer | ❌ | RichTextFX | Build |
| JSON / log viewer | ❌ | `TreeView`, RichTextFX | Build |
| Markdown editor | ⚠️ `WebView` | CommonMark + `WebView` | Build |
| PDF viewer | ❌ | PDFViewFX | Adopt |
| Calendar / agenda | ❌ | CalendarFX | Adopt |
| Gantt | ❌ | FlexGanttFX (commercial) | Buy or build |
| Kanban | ❌ | — | Build |
| Docking / detachable tabs | ❌ | DockFX, WorkbenchFX | Adopt |
| Ribbon | ❌ | FXRibbon | Adopt |
| System tray | ❌ | FXTrayIcon | Adopt |
| Undo / redo | ❌ | UndoFX | Adopt |
| Virtualized custom view | ⚠️ cell factories | Flowless | Adopt |

### Visualization and domain

| Need | In the box | Best starting point | Verdict |
|---|---|---|---|
| Gauges / KPI tiles | ❌ | Medusa, TilesFX | Adopt |
| Advanced charts | ⚠️ basic charts | ChartFX | Adopt |
| Heatmap / treemap / sankey | ❌ | `Canvas` | Build |
| Network / node graph | ❌ | `Canvas` | Build |
| Map | ❌ | Gluon Maps, GMapsFX, `WebView` + Leaflet | Adopt |
| Barcode / QR | ❌ | `Canvas` + encoder | Build |
| Signature pad | ❌ | `Canvas` | Build |
| 3D viewer | ⚠️ `SubScene` | Build | Build |
| Chat / comments | ❌ | `ListView` | Build |
| Terminal / console | ❌ | `TextArea` | Build |

The full gap map, including “what is missing” per row, is in [`builtin.md` § 12](docs/catalog/builtin.md#12-gap-map--built-in-vs-what-you-build).

---

## Theming and design tokens

A theme is two things: **tokens** (colors, spacing, radii, typography) and **component styles** that consume them. Keep tokens in one stylesheet and component CSS in the component’s package.

```css
/* tokens-light.css */
.root {
    -app-bg: #ffffff;
    -app-surface: #f8fafc;
    -app-text: #0f172a;
    -app-muted: #64748b;
    -app-border: #e2e8f0;
    -app-accent: #2563eb;
    -app-success: #16a34a;
    -app-warning: #d97706;
    -app-error: #dc2626;

    -app-radius: 10;
    -app-space-1: 4;
    -app-space-2: 8;
    -app-space-3: 16;

    -fx-base: -app-bg;
    -fx-background: -app-bg;
    -fx-control-inner-background: -app-surface;
    -fx-text-base-color: -app-text;
    -fx-accent: -app-accent;
    -fx-focus-color: -app-accent;
    -fx-faint-focus-color: transparent;
}
```

```css
/* tokens-dark.css */
.root {
    -app-bg: #0b1220;
    -app-surface: #111a2e;
    -app-text: #e2e8f0;
    -app-muted: #94a3b8;
    -app-border: #1e293b;
    -app-accent: #60a5fa;
    -app-success: #4ade80;
    -app-warning: #fbbf24;
    -app-error: #f87171;

    -fx-base: -app-bg;
    -fx-background: -app-bg;
    -fx-control-inner-background: -app-surface;
    -fx-text-base-color: -app-text;
    -fx-accent: -app-accent;
    -fx-focus-color: -app-accent;
    -fx-faint-focus-color: transparent;
}
```

Rules that keep theming from becoming a rewrite:

- **Never hard-code colors in Java.** Use looked-up colors or CSS metadata.
- **Never invert the whole scene** for dark mode; define a dark token set.
- **Use semantic names** (`-app-error`), not literal ones (`-app-red`).
- **Respect OS preferences** (`ColorScheme`, `reducedMotion`, `reducedTransparency`) but let users override.
- **Test contrast** at 4.5:1 for body text and 3:1 for large text.
- **Keep selectors shallow**; deep descendant selectors are slow and brittle.

---

## Accessibility baseline

Accessibility is not a later pass. It is part of the component API.

- [ ] Set an `AccessibleRole` that matches the interaction.
- [ ] Set `accessibleText` (the name) and `accessibleHelp` (how to use it).
- [ ] Make it focus-traversable and reachable with Tab.
- [ ] Support keyboard activation (Space/Enter) and arrows where relevant.
- [ ] Keep a visible focus indicator; do not remove `:focused` styling.
- [ ] Do not encode state in color alone; add text, icon, or pattern.
- [ ] Announce dynamic errors and status changes via accessible text.
- [ ] Honor `Platform.getPreferences().isReducedMotion()` for non-essential animation.
- [ ] Test with keyboard only, then with NVDA/VoiceOver/Orca.

```java
setAccessibleRole(AccessibleRole.BUTTON);
setAccessibleText("Add item");
setAccessibleHelp("Press Enter to add the current text");
setFocusTraversable(true);
```

JavaFX has no ARIA live-region role. For toasts and inline status, update accessible text and move focus only when the message is actionable; for modal dialogs, use `AccessibleRole.DIALOG` (JavaFX 20+) and trap focus.

---

## Testing and headless CI

Split tests into **logic** and **interaction**:

```java
// Logic: no toolkit, fast, runs everywhere.
@Test void value_is_bindable() {
    Rating rating = new Rating();
    IntegerProperty mirror = new SimpleIntegerProperty();
    mirror.bind(rating.valueProperty());

    rating.setValue(3);

    assertThat(mirror.get()).isEqualTo(3);
}
```

```java
// Interaction: TestFX + Monocle in CI.
@ExtendWith(ApplicationExtension.class)
class BadgeTest {

    @Start void start(Stage stage) {
        Badge badge = new Badge();
        badge.setText("12");
        stage.setScene(new Scene(badge, 200, 80));
        stage.show();
    }

    @Test void exposes_text(FxRobot robot) {
        Badge badge = robot.lookup(".badge").queryAs(Badge.class);
        assertThat(badge.getText()).isEqualTo("12");
    }
}
```

Headless CI configuration:

```properties
testfx.robot=glass
testfx.headless=true
prism.order=sw
glass.platform=Monocle
monocle.platform=Headless
```

Use the Monocle version that matches your JavaFX version. Test property clamping, bindings, keyboard/focus behavior, pseudo-class transitions, accessibility attributes, and disposal — not pixel-perfect screenshots.

---

## Packaging and JPMS

A library should be usable on the module path and the classpath. Export only public packages, and open only what FXML needs.

```java
module com.example.ui {
    requires transitive javafx.controls;
    requires transitive javafx.fxml;
    requires java.prefs;

    exports com.example.ui.badge;
    exports com.example.ui.form;

    opens com.example.ui.form to javafx.fxml;
}
```

```kotlin
// build.gradle.kts
plugins {
    java
    id("org.openjfx.javafxplugin") version "0.1.0"
}

java {
    toolchain { languageVersion = JavaLanguageVersion.of(25) }
}

javafx {
    version = "27.0.1"
    modules = listOf("javafx.controls", "javafx.fxml")
}
```

Checklist before publishing:

- [ ] `requires transitive` for JavaFX types in the public API.
- [ ] No exported internal packages; no split packages.
- [ ] `opens ... to javafx.fxml` only where `@FXML` is used.
- [ ] Sources and Javadoc jars published.
- [ ] A sample app module that depends on the library.
- [ ] Semantic versioning and a changelog.
- [ ] Tested on the module path, not just the classpath.
- [ ] `jlink`/`jpackage` notes if you ship a runtime image.

---

## Performance rules of thumb

| Symptom | Likely cause | Fix |
|---|---|---|
| Table/list scroll stutter | Nodes created in `updateItem` | Reuse cells; set `fixedCellSize`; keep `updateItem` cheap |
| Slow startup | Eagerly built tabs/screens | Load on demand; lazy `Tab` content |
| Memory growth | Listeners/animations never removed | Implement `dispose()`; remove listeners; stop timelines |
| Layout jank | `requestLayout()` in loops | Batch model updates; one layout pass |
| High CPU | Per-frame allocations | Cache nodes; prefer `Timeline` over `AnimationTimer` for simple motion |
| Blurry images | Runtime scaling | Pre-scale; `setSmooth(false)` for pixel art |
| CSS slowness | Deep/universal selectors | Shallow selectors; scope styles per component |

Profile with `-Djavafx.pulseLogger=true`, `-Dprism.verbose=true`, Java Flight Recorder, and VisualVM. Measure before optimizing; JavaFX is fast until you create nodes in a hot path.

---

## Anti-patterns

| Anti-pattern | Why it hurts | Better |
|---|---|---|
| God component with 40 properties | Impossible to test or theme | Split into composable parts |
| Static singleton “UI bus” | Hidden global state; leaks; test interference | Inject services; dispose listeners |
| Hard-coded hex colors | Dark mode and branding become rewrites | Tokens + looked-up colors |
| Extending `Control` and adding children | `Control` is not a `Parent` | Put nodes in the `Skin` |
| Binding a property, then calling `set` | `RuntimeException` at runtime | Define ownership: bind or set |
| Blocking the FX thread | Frozen UI | `Task`, `Service`, or virtual threads |
| `WebView` for native UI | Memory, old engine, a11y gaps | Native controls; `WebView` for content |
| No disposal | Leaks across screen changes | Remove listeners, stop animations |
| Building a framework before three components | Speculative abstraction | Build two, extract the third |
| Copy-pasting a library class | Fork drift, license risk | Depend, wrap, or vendor deliberately |

---

## Ecosystem snapshot (November 2026)

**JavaFX:** `27.0.1` is the current stable line; `28-ea+12` is in early access. JavaFX 27 is compiled with `--release 25` and requires JDK 25+; JavaFX 25 requires JDK 23+. Always pin the JavaFX version that matches your JDK and packaging pipeline.

| Library | Latest (verified) | License | Status | Best for |
|---|---|---|---|---|
| [ControlsFX](https://github.com/controlsfx/controlsfx) | `11.2.2` | BSD-3 | Active | Notifications, dialogs, popovers, range slider, spreadsheet, validation decoration |
| [GemsFX](https://github.com/dlsc-software-consulting-gmbh/GemsFX) | `4.17.0` | Apache-2.0 | Active | ~60 production-grade controls: date/time, search, tags, tables, layout, progress |
| [MaterialFX](https://github.com/palexdev/MaterialFX) | `11.17.0` / `21.18.0-alpha` | LGPL-3.0 | Active | Material Design controls and styling |
| [AtlantaFX](https://github.com/mkpaz/atlantafx) | `3.0.0` | MIT | Active | Modern CSS themes (Primer, Cupertino, Nord, Dracula) + extra controls |
| [CalendarFX](https://github.com/dlsc-software-consulting-gmbh/CalendarFX) | `12.2.0` | Apache-2.0 | Active | Day/week/month/year calendars, agenda, scheduling |
| [FormsFX](https://github.com/dlsc-software-consulting-gmbh/FormsFX) | `11.6.0` | Apache-2.0 | Maintenance | Declarative forms |
| [ValidatorFX](https://github.com/effad/ValidatorFX) | `1.0.0` | BSD-3 / Apache-2 (verify) | Active | Observable-based form validation |
| [PreferencesFX](https://github.com/dlsc-software-consulting-gmbh/PreferencesFX) | `11.19.0` | Apache-2.0 | Active | Settings/preferences dialogs |
| [RichTextFX](https://github.com/FXMisc/RichTextFX) | `0.11.5` | BSD-2 | Active | Code editors, styled text, inline nodes |
| [Ikonli](https://github.com/kordamp/ikonli) | `12.4.0` | Apache-2.0 | Active | 30+ icon fonts as JavaFX nodes |
| [Medusa](https://github.com/HanSolo/Medusa) | `21.0.9` | Apache-2.0 | Active | Gauges, meters, clocks, sparklines |
| [TilesFX](https://github.com/HanSolo/tilesfx) | `21.0.9` | Apache-2.0 | Active | Dashboard tiles |
| [PDFViewFX](https://github.com/dlsc-software-consulting-gmbh/PDFViewFX) | `3.6.1` | Apache-2.0 | Active | PDF rendering |
| [WorkbenchFX](https://github.com/dlsc-software-consulting-gmbh/WorkbenchFX) | `11.3.1` | Apache-2.0 | Active | Module-based workbench shell |
| [JFoenix](https://github.com/jfoenixadmin/JFoenix) | `9.0.10` | MIT | Legacy | Material controls on older JavaFX |
| [JFXtras](https://github.com/JFXtras/jfxtras) | `17-r1` | BSD-3 (verify) | Stale | Date/time, Agenda, Window, gauges |
| [AnimateFX](https://github.com/Typhon0/AnimateFX) | `1.3.0` | Apache-2.0 | Active | 70+ ready-made animations |
| [BootstrapFX](https://github.com/kordamp/bootstrapfx) | `0.4.0` | MIT | Stale | Bootstrap-like CSS classes |
| [DockFX](https://github.com/RobertBColton/DockFX) | — | MPL-2.0 | Maintenance | Dockable panes |
| [FXTrayIcon](https://github.com/dustinkredmond/FXTrayIcon) | — | MIT | Active | System tray integration |
| [ChartFX](https://central.sonatype.com/artifact/io.fair-acc/chartfx) | `11.3.1` | LGPL-3.0 | Active | Scientific charts with zoom/pan/crosshair |
| [FlexGanttFX](https://www.flexganttfx.com/) | Commercial | Commercial | Active | Professional Gantt charts |
| [Gluon Charm](https://gluonhq.com/products/mobile/charm/) | Commercial | Commercial | Active | Mobile/embedded UI suite |

> Versions were checked against Maven Central on 2026-11-28. Licenses and maintenance status change; verify before adopting. Full coordinates and caveats are in [`third-party.md`](docs/catalog/third-party.md).

---

## Roadmap

This repo starts as a catalog. The natural next steps are:

1. **Pick a theme baseline** (AtlantaFX or custom Modena tokens) and an icon set (Ikonli).
2. **Build the foundation module**: `ThemeManager`, `IconRegistry`, `NotificationCenter`, `DialogService`, `FormField` base, `ValidationSupport`.
3. **Build the everyday module**: search field, tag field, date range, time picker, number/currency field, password field, async button, empty state, skeleton, busy pane.
4. **Build the data module**: table toolbar, filter bar, column chooser, pagination, export, inline editing, master-detail.
5. **Build the productivity module**: command palette, wizard, stepper, coach marks, keyboard shortcut editor.
6. **Build the visualization module**: chart plugins (zoom, crosshair, tooltip, export), KPI tile, sparkline, heatmap.
7. **Package**: JPMS modules, Gradle version catalog, samples app, TestFX suite, jpackage/native-image notes.

See [`docs/catalog/ideas.md`](docs/catalog/ideas.md) for the full prioritized backlog and API sketches.

---

## FAQ

**Is JavaFX still maintained?**
Yes. OpenJDK ships JavaFX on a six-month cadence; JavaFX 27 is current in this catalog, with 28 in early access. Vendors provide LTS builds.

**Do I need a component library?**
No. Compose built-ins first. Add a library when the hard part is genuinely hard (text layout, PDF, calendars, charts) or when you need a commodity control with behavior you do not want to own.

**FXML or Java?**
Both. Use FXML for fixed layouts and `fx:root` composites; use Java for dynamic content and custom `Control`/`Skin` pairs. Do not put logic in FXML.

**Composite or `Control` + `Skin`?**
Start with a composite. Promote when you need custom rendering, CSS metadata, or a replaceable skin. The migration is mechanical and is covered in [`patterns.md`](docs/catalog/patterns.md).

**How do I implement dark mode?**
Define a dark token set, swap stylesheets on the `Scene`, and optionally follow `Platform.getPreferences().getColorScheme()`. Do not invert colors or apply a global `ColorAdjust`.

**Why does my `TableView` stutter?**
Usually cell creation in `updateItem`, missing `fixedCellSize`, or expensive bindings per cell. Reuse cells, keep `updateItem` cheap, and virtualize custom views with Flowless.

**How do I test JavaFX in CI?**
Test logic with plain JUnit; test interaction with TestFX + Monocle in headless mode. Pin Monocle to your JavaFX version.

**Can I use JavaFX without JPMS?**
Yes, on the classpath. But JPMS gives you `jlink`, stronger encapsulation, and fewer split-package surprises. Test both if you publish a library.

**Is `WebView` a substitute for native controls?**
No. Use native controls for application UI; use `WebView` for documents, maps, or embedded web content where its engine and accessibility limits are acceptable.

**How do I choose between two libraries?**
Score them with [`evaluation.md`](docs/catalog/evaluation.md): license, maintenance, JavaFX/JDK compatibility, accessibility, performance, packaging, and exit cost. Prototype the risky one for a day.

---

## Conventions

| Symbol | Meaning |
|---|---|
| ✅ | Built into JavaFX |
| 🧩 | Available in a third-party library |
| 🛠️ | Best built in-house |
| ⚠️ | Caveat: maintenance, license, compatibility, or performance |
| 💀 | Effectively unmaintained |
| 💰 | Commercial license |
| `S` / `M` / `L` | Effort: days / weeks / months |

---

## Contributing

Additions are welcome. A good entry states:

1. What the component does and which gap it fills.
2. Whether it is built-in, third-party, or a build candidate.
3. Coordinates/version/license (if third-party).
4. JavaFX/JDK compatibility and known caveats.
5. A minimal usage sketch or link to one.

Entry template:

````markdown
### Component name

- **Layer:** built-in / third-party / build
- **Coordinates:** `group:artifact:version`
- **License / status:** Apache-2.0 / active
- **JavaFX / JDK:** 21+ / 17+
- **What it gives you:** one or two sentences.
- **Caveats:** maintenance, theming, accessibility, performance.
- **Minimal usage:**

```java
// five to ten lines
```
````

Please keep claims verifiable and date-stamp version numbers. If you correct a fact, say what changed and how you verified it.

---

## License

Documentation is released under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Code samples are released under the [MIT License](https://opensource.org/licenses/MIT).
