# Built-in JavaFX Components

> Baseline: **JavaFX 27.0.1** (stable, November 2026). Packages are in `javafx.*`. Everything here ships with the JDK-independent OpenJFX distribution; no third-party dependency is required.

The built-in toolkit is deliberately small. Most “missing” components are compositions of the pieces below. This document lists what each piece gives you, what it deliberately leaves out, and where a reusable wrapper is worth building.

---

## 1. Controls — `javafx.scene.control`

### 1.1 Buttons and actions

| Component | What you get | Gaps you still have to fill | Reuse note |
|---|---|---|---|
| `Button` | Push button, text + graphic, default/cancel button, mnemonic, `onAction`, armed/pressed states | Loading state, async action, success/error feedback, icon-only variants | Wrap as `AsyncButton` / `ProgressButton` (see ideas). |
| `ToggleButton` | Two-state button; inside a `ToggleGroup` behaves like a radio button | Tri-state, segmented-control look, group validation | A `SegmentedControl` is a styled `ToggleGroup` + `HBox`. |
| `SplitMenuButton` | Primary action + dropdown menu | Menu item filtering, recent actions, keyboard model | Useful for “Save / Save as…” patterns. |
| `MenuButton` | Dropdown-only button | Checkable items, searchable menu, overflow | See `MenuButton` + `CustomMenuItem`. |
| `Hyperlink` | Link-styled button with visited state | Inline links inside text (`TextFlow`), external browser opening | Use `HostServices.showDocument`. |
| `CheckBox` | Checked/unchecked; optional indeterminate (`setAllowIndeterminate(true)`) | Select-all tri-state logic, description text, grouping | Tri-state is built in but underused. |
| `RadioButton` + `ToggleGroup` | Mutually exclusive selection; `toggleGroup` property | Card radios, segmented radios, “none selected” handling | `ToggleGroup.getSelectedToggle()` can be `null`. |
| `ButtonBar` | OS-appropriate button ordering (`ButtonBar.BUTTON_ORDER_*`) | Custom button alignment, overflow | Use in dialogs for platform-correct order. |

### 1.2 Text input

| Component | What you get | Gaps you still have to fill | Reuse note |
|---|---|---|---|
| `TextField` | Single-line text, `promptText`, `TextFormatter`, selection, clipboard, undo/redo | Clear button, search icon, debounce, validation decoration, masking | `TextFormatter` is the built-in hook for filtering/conversion. |
| `PasswordField` | Masked input; copy/cut disabled by default | Reveal toggle, strength meter, caps-lock warning, rules | Wrap as `PasswordFieldEx`. |
| `TextArea` | Multi-line plain text, wrapping, scrollbars, undo/redo | Line numbers, syntax highlighting, rich text, search | Use RichTextFX for anything beyond plain text. |
| `HTMLEditor` | WYSIWYG rich text backed by `WebView`; bold/italic/list/table/image toolbar | Custom toolbar, clean HTML, undo model, paste sanitization, print/export | Heavy; avoid for simple rich text. |
| `Spinner` | Numeric/list value with increment/decrement; `SpinnerValueFactory` | Locale formatting, validation, step buttons styling, null/empty state | `IntegerSpinnerValueFactory`, `DoubleSpinnerValueFactory`, `ListSpinnerValueFactory`. |
| `ComboBox` | Dropdown selection; editable variant; cell factory; converter; visible row count | Search/filter, multi-select, checkboxes, “select all”, custom popup | Build `SearchableComboBox` / `MultiSelectComboBox`. |
| `ChoiceBox` | Lightweight selection list | Editable, search, multi-select | Simpler than `ComboBox`; fewer features. |
| `DatePicker` | Calendar popup, `Chronology`, `StringConverter`, day cell factory | Time, range, month/year-only, presets, time zones | Build `DateRangePicker`, `MonthPicker`, `YearPicker`. |
| `ColorPicker` | Palette + custom color dialog | Eyedropper, harmony, recent colors, alpha, hex input | Wrap with a palette model. |
| `Slider` | Continuous value, tick marks/labels, snap-to-ticks | Range (two thumbs), value label, logarithmic scale, marks | ControlsFX `RangeSlider` covers two thumbs. |
| `ProgressBar` | Horizontal determinate/indeterminate progress | Label inside bar, status text, cancel | `progress < 0` = indeterminate. |
| `ProgressIndicator` | Circular determinate/indeterminate spinner | Custom arc/ring, percentage text, size variants | GemsFX has arc/semi-circle variants. |
| `ScrollBar` | Standalone scrollbar | Styling, overlay behavior | Usually used inside `ScrollPane`. |
| `Separator` | Horizontal/vertical divider | Labeled separators, spacing presets | Compose with `Label`. |

### 1.3 Selection and data views

| Component | What you get | Gaps you still have to fill | Reuse note |
|---|---|---|---|
| `ListView<T>` | Virtualized list, multiple selection modes, cell factory, placeholder, editing | Filtering UI, reorder/drag-drop, sections, infinite scroll, empty state | `FilteredList`/`SortedList` wrap the model. |
| `TableView<S>` | Columns, sorting, resizing, cell factories, editable cells, row factory, menu button | Filter bar, column chooser, export, aggregation, inline validation, pagination, density, empty state | The biggest build-your-own opportunity. |
| `TreeView<T>` | Hierarchical view, lazy children, cell factory, expansion state | Lazy loading indicators, search/filter, multi-select, drag-drop | Custom `TreeItem` for lazy loading. |
| `TreeTableView<S>` | Tree + columns | Same as `TableView` plus tree-specific filtering | Powerful but rarely polished out of the box. |
| `Pagination` | Page indicator + page factory | Page-size selector, total count, server-side paging, URL sync | Wrap with a `PagingModel`. |

### 1.4 Containers and navigation

| Component | What you get | Gaps you still have to fill | Reuse note |
|---|---|---|---|
| `Accordion` + `TitledPane` | Collapsible sections; only one open in an `Accordion` | Animation, persistence, side rails, icons, badges | `TitledPane` alone allows multiple open. |
| `TabPane` + `Tab` | Tabs, closable tabs, graphics, context menus, side placement, min/max width | Detachable tabs, overflow menu, drag reorder, close confirmation, persistence | Build a `DockTabPane`. |
| `SplitPane` | Resizable dividers, orientation, divider positions | Collapse/restore buttons, persistence, min-size constraints, animation | `setDividerPositions(0/1)` collapses. |
| `ScrollPane` | Viewport, scrollbars, `fitToWidth/Height`, pannable | Sticky headers, virtualized custom content, scroll-to-item | Use Flowless for custom virtualized views. |
| `ToolBar` | Horizontal/vertical tool bar with overflow | Overflow customization, grouping, separators, responsive collapse | `ToolBar` handles overflow automatically. |
| `Tooltip` | Hover help, show/hide delays, wrap text, graphic | Rich/interactive content, focusable tooltips, positioning | Use `Popover` for interactive help. |

### 1.5 Menus, toolbars, and context

| Component | What you get | Gaps you still have to fill | Reuse note |
|---|---|---|---|
| `MenuBar` | Window menu bar; `setUseSystemMenuBar(true)` for macOS | Global menu integration beyond macOS, recent items, dynamic menus | Use `Menu` + `MenuItem` graphs. |
| `Menu`, `MenuItem` | Nested menus, accelerators, mnemonics, disable state | Icons, checkable items, custom content | `CheckMenuItem`, `RadioMenuItem`, `CustomMenuItem`. |
| `ContextMenu` | Right-click/popup menu, auto-hide, `onShowing` | Context-sensitive enablement, grouping, search | Attach to any `Node` via `setContextMenu`. |
| `CustomMenuItem` | Arbitrary node inside a menu | Focus/keyboard handling | Good for sliders, color swatches, search fields. |
| `SeparatorMenuItem` | Divider in menus | — | — |

### 1.6 Dialogs

| Component | What you get | Gaps you still have to fill | Reuse note |
|---|---|---|---|
| `Dialog<R>` | Modal/modeless dialog, `DialogPane`, result converter, owner/modality | Wizard flows, async validation, custom window chrome | Base class for all custom dialogs. |
| `Alert` | Info/warning/error/confirmation/none; header, content, expandable details | Custom actions, “don’t ask again”, details pane, async close | `Alert.AlertType.CONFIRMATION` returns `ButtonType`. |
| `TextInputDialog` | Single text field dialog | Validation, password mode, multiline | Compose a custom `Dialog<String>`. |
| `ChoiceDialog<T>` | Single-choice dialog | Search, multi-select, custom rendering | Compose a custom `Dialog<T>`. |
| `DialogPane` | Header, content, graphic, expandable content, button bar | Layout polish, validation area, busy state | `lookupButton(ButtonType)` for enablement. |
| `ButtonType` | Predefined button data (`OK_DONE`, `CANCEL_CLOSE`, `YES_NO`, …) | Custom button data | Use `ButtonBar` ordering. |

### 1.7 Overlay and window primitives

| API | What you get | Gaps you still have to fill | Reuse note |
|---|---|---|---|
| `Stage` | Top-level window, modality, owner, style, fullscreen, icons | Custom chrome, multi-window coordination, persistence | Base for dialogs, splash, secondary windows. |
| `Popup` | Lightweight popup window anchored to a node | Focus/keyboard handling, positioning, auto-hide | Base for popovers, suggestions, menus. |
| `PopupControl` | Skinnable/CSS-styleable popup | Focus trap, accessibility, animation | Base for custom popovers. |
| `Scene` | Scene graph root, stylesheets, cursor, accelerators | Routing, navigation, persistence | One scene per window. |
| `SubScene` | Nested scene with camera, depth buffer, anti-aliasing | 3D setup, input mapping | 3D viewers and isolated rendering. |
| `Tooltip` | Hover help with delays, wrap, graphic | Rich/interactive content, focus | Use `Popover` for interactive help. |
| `ContextMenu` | Right-click menu, auto-hide | Context-sensitive enablement | Attach to any node. |

---

## 2. Layout — `javafx.scene.layout`

| Pane | What it gives you | Gaps / caveats | Reuse note |
|---|---|---|---|
| `Pane` | Absolute positioning (`layoutX/Y`), no automatic layout | No resizing of children | Base for custom layout algorithms. |
| `Region` | Resizable base: padding, background, border, min/pref/max size, snap-to-pixel | No children | Base for custom controls and skins. |
| `StackPane` | Layered children, alignment, margins | Z-order management, hit-testing rules | Overlays, badges, busy panes. |
| `HBox` | Horizontal row, spacing, alignment, `hgrow`, margins | Wrapping (use `FlowPane`), responsive collapse | `HBox.setHgrow(node, Priority.ALWAYS)`. |
| `VBox` | Vertical column, spacing, alignment, `vgrow`, margins | Scrolling (wrap in `ScrollPane`), virtualization | `VBox.setVgrow(node, Priority.ALWAYS)`. |
| `FlowPane` | Wrapping rows/columns, hgap/vgap, `prefWrapLength` | Proportional sizing, alignment per line | Tag fields, chip lists, responsive toolbars. |
| `TilePane` | Uniform tiles, `prefColumns/Rows`, orientation | Non-uniform tiles, aspect ratio | Icon grids, image galleries. |
| `GridPane` | Rows/columns, spans, grow, alignment, percent sizing, gaps, grid lines | Responsive breakpoints, auto-fit, complex nesting | The workhorse for forms. |
| `BorderPane` | Five regions (top/bottom/left/right/center) | Resizable side panels, collapse animation | App shells. |
| `AnchorPane` | Anchor children to edges | Manual sizing, DPI/snap issues | Scene Builder default; fine for static layouts. |
| `Group` | Auto-sizing group of children; no resizing | Not a layout; transforms and bounds | 3D/effects/canvas compositions. |
| `SubScene` | Isolated rendering, 3D, depth buffer, anti-aliasing | Camera/light setup | 3D viewers, isolated effects. |

**Layout constraints worth knowing:**

- `HBox.setHgrow(node, Priority.ALWAYS)`, `VBox.setVgrow(...)`.
- `GridPane.setConstraints(node, col, row, colspan, rowspan, hAlign, vAlign, hGrow, vGrow)`.
- `GridPane.setPercentWidth/Height` on `ColumnConstraints`/`RowConstraints`.
- `FlowPane`/`TilePane` orientation, alignment, and `prefWrapLength`.
- `Region.setMinSize/PrefSize/MaxSize`; `setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE)` to allow growth.
- `Node.setManaged(false)` to exclude from layout while still rendering.

**Not built in:** flexbox-style proportional wrapping, CSS grid, masonry, responsive breakpoints/container queries, collapsible split panes, docking, detachable tabs, animated accordions, and persistence of layout state.

---

## 3. Charts — `javafx.scene.chart`

| Chart | What you get | Gaps |
|---|---|---|
| `LineChart<X,Y>` | Lines, symbols, animated transitions, legend, axes | Zoom/pan, crosshair, point tooltips, streaming, null-gap control |
| `AreaChart<X,Y>` | Filled area under line | Stacked variants, gradients, baseline control |
| `StackedAreaChart<X,Y>` | Stacked series | Negative values, ordering, tooltips |
| `BarChart<X,Y>` | Vertical/horizontal bars, categories, stacking | Grouped/stacked toggling, value labels, 3D |
| `StackedBarChart<X,Y>` | Stacked bars | Negative values, totals, tooltips |
| `ScatterChart<X,Y>` | Points, symbols | Regression lines, density, brushing |
| `BubbleChart<X,Y>` | Bubbles with radius | Label placement, collision, scaling |
| `PieChart` | Slices, labels, start angle, clockwise | Donut, exploded slices, small-slice grouping, center label |

**Shared chart API:** `XYChart.Series`, `XYChart.Data`, `Axis`, `NumberAxis`, `CategoryAxis`, `ValueAxis`, `setAnimated`, `setLegendVisible`, `setCreateSymbols`, `setAlternativeColumnFillVisible`, `setHorizontalGridLinesVisible`, `setVerticalGridLinesVisible`, `setVerticalZeroLineVisible`, `PieChart.setLabelsVisible`.

**Missing chart types:** candlestick/OHLC, heatmap, treemap, sankey, radar/spider, box plot, violin, waterfall, funnel, gauge, 3D surface, network graph, Gantt. Libraries fill some (Medusa, TilesFX, Orson Charts, ChartFX); the rest are build candidates.

---

## 4. Graphics, media, and web

### 4.1 Canvas and shapes

| API | What you get | Gaps |
|---|---|---|
| `Canvas` + `GraphicsContext` | Immediate-mode drawing: paths, arcs, curves, text, images, clipping, transforms, global alpha, effects | No scene-graph nodes per shape, no built-in hit-testing, manual invalidation/repaint |
| `Shape` subclasses | `Rectangle`, `Circle`, `Ellipse`, `Polygon`, `Polyline`, `Line`, `Arc`, `QuadCurve`, `CubicCurve`, `Path`, `SVGPath` | Complex SVG support, text layout |
| `Text` / `TextFlow` | Scene-graph text, rich inline flow | Advanced typography, justification, hyphenation |
| `ImageView` | Image display, `preserveRatio`, `fitWidth/Height`, `viewport`, `smooth` | Zoom/pan, cropping UI, async loading |
| `SnapshotParameters` / `WritableImage` | Render a node/scene to an image | Export formats (PNG via `SwingFXUtils`) |

### 4.2 Media

| API | What you get | Gaps |
|---|---|---|
| `Media` / `MediaPlayer` | Audio/video playback, `seek`, `rate`, `volume`, `balance`, `cycleCount`, `startTime/stopTime`, `audioSpectrumListener` | Custom controls, captions/subtitles, playlists, gapless playback, codec coverage |
| `MediaView` | Video surface, `preserveRatio`, `fitWidth/Height`, `smooth` | Fullscreen controls, PiP, frame capture |

### 4.3 Web

| API | What you get | Gaps |
|---|---|---|
| `WebView` / `WebEngine` | Embedded WebKit browser, `load`, `loadContent`, `executeScript`, DOM access, user agent, user stylesheet, zoom, context menu toggle | Modern Chromium features, WebRTC, service workers, DevTools, security hardening, memory |
| `HTMLEditor` | WYSIWYG editor with a built-in toolbar | Custom toolbar, clean HTML, paste sanitization, undo model |

> **Security note:** treat `WebView` content as untrusted. Disable JavaScript where possible, sanitize HTML, avoid loading remote content with elevated privileges, and keep the JavaFX/WebKit version current.

### 4.4 Effects

`DropShadow`, `InnerShadow`, `Glow`, `Bloom`, `BoxBlur`, `GaussianBlur`, `MotionBlur`, `PerspectiveTransform`, `Reflection`, `SepiaTone`, `ColorAdjust`, `DisplacementMap`, `Lighting` (`Light.Distant`, `Light.Point`, `Light.Spot`).

Effects are applied per node and can be expensive; prefer CSS `-fx-effect` for themeable shadows and cache static effects.

---

## 5. Animation — `javafx.animation`

| API | What you get | Gaps |
|---|---|---|
| `FadeTransition` | Opacity animation | — |
| `FillTransition` / `StrokeTransition` | Shape color animation | — |
| `RotateTransition` | Rotation | Transform origin control |
| `ScaleTransition` | Scale | — |
| `TranslateTransition` | Translation | — |
| `PathTransition` | Motion along a `Path` | Orientation modes, easing per segment |
| `PauseTransition` | Delay | — |
| `SequentialTransition` / `ParallelTransition` | Composition | — |
| `Timeline` + `KeyFrame` + `KeyValue` | Keyframe animation of any `WritableValue` | Complex choreography, spring physics |
| `AnimationTimer` | Per-frame callback (`handle(long now)`) | Fixed timestep, pause/resume helpers |
| `Interpolator` | `LINEAR`, `EASE_IN`, `EASE_OUT`, `EASE_BOTH`, `SPLINE`, `STEP` | Spring, bounce, custom curves (build them) |

**Missing:** spring physics, gesture-driven animation, reduced-motion helpers (though `Platform.getPreferences().isReducedMotion()` exposes the OS setting), timeline scrubbing UI, and declarative animation DSLs.

---

## 6. CSS and theming

| Feature | What you get | Gaps |
|---|---|---|
| Modena stylesheet | Default JavaFX 8+ theme; light, neutral | No dark mode, no design tokens, no automatic system color scheme |
| Selectors | Type, `.class`, `#id`, `:pseudo-class`, descendant, child, `*` | No nesting, no `@media`, no container queries |
| Looked-up colors | `-fx-base`, `-fx-background`, `-fx-control-inner-background`, `-fx-accent`, `-fx-focus-color`, `-fx-faint-focus-color`, `-fx-text-base-color`, `-fx-text-background-color`, `-fx-selection-bar`, … | No typed token system; naming is informal |
| `-fx-*` properties | Background, border, padding, font, text fill, effect, cursor, opacity, transforms | Inconsistent coverage across controls |
| `CssMetaData` + `StyleableProperty` | Expose custom properties to CSS | Boilerplate; easy to get wrong |
| `PseudoClass` | Custom states (`:invalid`, `:loading`, `:empty`) | Must be managed manually |
| `getUserAgentStylesheet()` | Per-control default stylesheet | Classpath/resource loading pitfalls |
| `Application.setUserAgentStylesheet` | Global theme switch | No built-in live theme manager |
| `Platform.getPreferences()` | OS color scheme, reduced motion, reduced transparency, accent color, persistent scrollbars (recent JavaFX) | Not automatically applied by Modena |

**What “themeable” means in practice:** every color should be a looked-up color, every state a pseudo-class, every size a `-fx-` property or CSS variable. A component that hard-codes `Color.web("#3b82f6")` in Java is not reusable.

---

## 7. Platform services

| Service | API | Notes |
|---|---|---|
| Clipboard | `Clipboard.getSystemClipboard()`, `ClipboardContent` | Text, HTML, RTF, image, files, custom `DataFormat` |
| Drag and drop | `Dragboard`, `startDragAndDrop`, `TransferMode`, `DataFormat`, `setOnDragOver/Dropped/Entered/Exited/Detected` | File drops, internal drags, custom data |
| File chooser | `FileChooser`, `DirectoryChooser` | Extension filters, initial directory, multiple files |
| Screen info | `Screen.getPrimary()`, `getScreens()`, `getVisualBounds()`, `getDpi()` | Multi-monitor placement |
| Robot | `javafx.scene.robot.Robot` | Mouse/keyboard automation, screenshots |
| Host services | `HostServices.showDocument(uri)`, `getWebContext()` | Open browser/mail |
| System menu bar | `MenuBar.setUseSystemMenuBar(true)` | macOS global menu |
| OS preferences | `Platform.getPreferences()` | Color scheme, reduced motion/transparency/data, accent color |
| Preferences | `java.util.prefs.Preferences` | Persist window/layout state |
| System tray | AWT `SystemTray` interop | Use FXTrayIcon for a JavaFX-friendly wrapper |
| Printing | `PrinterJob`, `PageLayout` | Print/export scene graphs |

---

## 8. Data binding and collections

| API | What you get | Gaps |
|---|---|---|
| `Property` family | `ObjectProperty`, `StringProperty`, `BooleanProperty`, `IntegerProperty`, `LongProperty`, `FloatProperty`, `DoubleProperty`, `ListProperty`, `SetProperty`, `MapProperty` | No built-in computed property caching beyond bindings |
| `Bindings` | `createObjectBinding`, `createStringBinding`, `createBooleanBinding`, `createIntegerBinding`, `createDoubleBinding`, `concat`, `format`, `when`, `select`, `bindBidirectional`, `convert`, `valueAt`, `isEmpty`, `isNull`, `equal`, `greaterThan`, … | Complex dependency graphs get verbose |
| `ObservableValue` | Lazy/eager observation, `ChangeListener`, `InvalidationListener` | Memory leaks if listeners are not removed |
| `FXCollections` | `observableArrayList`, `observableSet`, `observableMap`, `emptyObservableList`, `singletonObservableList` | — |
| `FilteredList` / `SortedList` | Live filtering/sorting over an `ObservableList` | Multi-level sort, stable filter composition |
| `TransformationList` | Base for custom derived lists | — |
| `StringConverter` | `toString`/`fromString` for controls | Locale-aware parsing is manual |
| `TextFormatter` | Filter, converter, value binding for text input | Complex validation needs a framework |
| `ListChangeListener` | Fine-grained list changes | — |

**Missing:** a built-in undo/redo stack (UndoFX), reactive operators (ReactFX), and a validation framework (ValidatorFX/FormsFX).

---

## 9. Concurrency

| API | What you get | Gaps |
|---|---|---|
| `Task<V>` | Background work with `progress`, `message`, `value`, `state`, `succeeded/failed/cancelled` | Retry, cancellation propagation, structured concurrency |
| `Service<V>` | Reusable/restartable `Task` factory | — |
| `Worker` / `WorkerStateEvent` | State model | — |
| `Platform.runLater` | Run on the FX thread | No built-in debounce/throttle |
| `Platform.isFxApplicationThread` | Thread check | — |
| `ScheduledExecutorService` + `Platform.runLater` | Recurring background work | Manual lifecycle management |

**Rule:** never touch the scene graph off the FX thread. Use `Task`/`Service` or `CompletableFuture` + `Platform.runLater`. For debouncing search fields, use a `PauseTransition` or a scheduled executor.

---

## 10. FXML and internationalization

| Feature | What you get | Gaps |
|---|---|---|
| `FXMLLoader` | Load FXML, controller injection, `setRoot`, `setController`, `setControllerFactory`, `setBuilderFactory`, `setResources` | DI integration is manual |
| `fx:root` | Use an existing instance as the root (custom composite controls) | Requires careful `setRoot`/`setController` order |
| `fx:include` | Include another FXML file | Namespace/controller wiring |
| `fx:define` / `fx:reference` / `fx:copy` | Define and reference objects | — |
| `%key` | Resource bundle lookup in FXML | Missing keys fail at load time |
| `ResourceBundle` | Localized strings, `ListResourceBundle`, `PropertyResourceBundle` | Pluralization/formatting needs ICU4J |
| `@FXML` | Field/method injection | Private access requires `opens` in JPMS |
| `initialize()` | Controller post-processing | Runs after injection |
| `@DefaultProperty` / `@NamedArg` | Builder/FXML metadata | — |
| `SceneBuilder` | Visual FXML editor | Third-party tool (Gluon) |

**Missing:** a built-in MVVM/MVP framework, DI container, navigation/router, and declarative validation. Afterburner.fx, FXMLKit, mvvmFX, and Spring/Guice integrations fill these.

---

## 11. Accessibility

| API | What you get | Gaps |
|---|---|---|
| `AccessibleRole` | Semantic role (button, check box, table, tree, slider, …) | Custom controls must set it manually |
| `AccessibleAttribute` | Text, help, role description, item count, selection, index, bounds, … | Rich table/tree semantics require overrides |
| `AccessibleAction` | Fire, increment/decrement, show menu, set text/selection/value | Custom actions need implementation |
| `Node.queryAccessibleAttribute` | Override to answer screen readers | — |
| `Node.executeAccessibleAction` | Override to handle assistive actions | — |
| `setAccessibleText/Help` | Simple labels/help | — |
| `setFocusTraversable` / `requestFocus` | Keyboard focus | Custom focus order needs care |
| `setMnemonicParsing(true)` | Alt-key mnemonics on `Labeled` | — |
| `Platform.getPreferences()` | OS reduced motion, high contrast, color scheme | Modena does not honor all of them automatically |

**Checklist for a reusable control:** set role, accessible text, focus traversal, keyboard activation (Space/Enter/arrows), visible focus ring, and high-contrast-safe colors. Test with a screen reader (NVDA, VoiceOver, Orca) and keyboard only.

---

## 12. Gap map — built-in vs. what you build

| Need | Built-in? | Closest built-in | What is missing |
|---|---|---|---|
| Toast / snackbar / notification center | ❌ | `Popup`, `Stage` | Queue, positioning, actions, auto-dismiss, stacking |
| Date range picker | ❌ | Two `DatePicker`s | Combined popup, presets, validation |
| Time / duration picker | ❌ | `ComboBox`, `TextField` | Parsing, spinners, time zones |
| Month / year picker | ❌ | `DatePicker` | Dedicated popup |
| Tag / token field | ❌ | `TextField` + `FlowPane` | Chips, autocomplete, validation, keyboard |
| Search field with suggestions | ⚠️ | `TextField` | Debounce, clear, suggestions, recent, keyboard nav |
| Number / currency / percent field | ⚠️ | `TextField` + `TextFormatter` | Locale formatting, min/max, step, grouping |
| Password strength / reveal | ❌ | `PasswordField` | Meter, rules, caps-lock warning |
| Wizard | ❌ | `TabPane`, `Dialog` | Step model, validation, branching, navigation |
| Stepper | ❌ | `HBox` | States, connectors, vertical layout |
| Command palette | ❌ | `TextField` + `ListView` | Fuzzy search, actions, shortcuts |
| Data-grid toolbar / filter bar | ❌ | `ToolBar` | Filter chips, column chooser, density, export |
| Empty state | ❌ | `Label` | Illustration, actions, variants |
| Skeleton / shimmer | ❌ | `Region` | Animation, shapes, reduced-motion |
| Busy overlay | ❌ | `StackPane` | Scrim, progress, cancellation |
| Async / loading button | ❌ | `Button` | Loading state, success/error, disable |
| Docking / detachable tabs | ❌ | `SplitPane`, `TabPane` | Drag/drop, floating, persistence |
| Collapsible side panel | ⚠️ | `TitledPane` | Animation, persistence, rails |
| Responsive breakpoints | ❌ | Bindings | Container queries, breakpoint model |
| Rich text / code editor | ⚠️ | `HTMLEditor`, `TextArea` | Model, syntax, undo, export |
| Diff viewer | ❌ | RichTextFX | Side-by-side, inline, hunk navigation |
| JSON / log viewer | ❌ | `TreeView`, `ListView` | Lazy parse, search, follow tail |
| Markdown editor/preview | ❌ | `WebView` | Editor, sanitization, sync scroll |
| PDF viewer | ❌ | `WebView` (limited) | Rendering, search, annotations |
| Gantt / kanban / calendar | ❌ | `Canvas`, `DatePicker` | Scheduling, drag/drop, zoom |
| Gauge / KPI / sparkline | ❌ | `Canvas` | Needle, ranges, animation |
| Heatmap / treemap / sankey | ❌ | `Canvas` | Layout, color scales, tooltips |
| Network / node graph | ❌ | `Canvas` | Layout, interaction, minimap |
| Map | ❌ | `WebView` | Tiles, markers, offline |
| Video/audio controls | ⚠️ | `MediaView` | Seek, volume, fullscreen, captions |
| Terminal / console | ❌ | `TextArea` | ANSI, PTY, selection |
| Chat / comments | ❌ | `ListView` | Bubbles, grouping, mentions |
| Tour / coach marks | ❌ | `Popup` | Spotlight, steps, persistence |
| Theme switching / dark mode | ⚠️ | CSS | Tokens, system preference, live switch |
| Keyboard shortcut editor | ❌ | `TableView` | Capture, conflicts, persistence |
| Undo/redo | ❌ | — | Command stack, grouping, merge |
| Drag-to-reorder | ⚠️ | `ListView` | Insertion indicator, auto-scroll |
| Multi-select combo | ❌ | `ComboBox` | Checkboxes, select all |
| Dual list / transfer | ❌ | Two `ListView`s | Transfer, search, reorder |
| Master-detail | ❌ | `SplitPane` | Responsive collapse, selection sync |
| Property sheet / inspector | ❌ | `GridPane` | Grouping, editors, search |
| Settings screen | ❌ | `GridPane` | Sections, search, apply/reset |
| Login / OTP / phone / card forms | ❌ | `TextField` | Formatting, validation, paste |
| File upload / drop zone | ⚠️ | `FileChooser`, DnD | Progress, cancel, multiple |
| Signature pad | ❌ | `Canvas` | Smooth strokes, export |
| Barcode / QR | ❌ | `Canvas` | Encode/decode |
| Confetti / particles | ❌ | `Canvas` | Physics, lifecycle |
| 3D viewer | ⚠️ | `SubScene` | Model loading, camera controls |

---

## 13. What to wrap first

If you are building a reusable component library on top of the built-ins, these wrappers pay off fastest:

1. **`FormField<T>`** — label + control + help + error + required marker, bound to a property.
2. **`SearchField`** — debounce, clear, icon, suggestions hook.
3. **`NumberField` / `CurrencyField`** — locale-aware `TextFormatter` + min/max/step.
4. **`DateRangePicker`** — two calendars, presets, validation.
5. **`AsyncButton`** — loading/success/error states around an async action.
6. **`EmptyState`** — graphic + title + description + actions.
7. **`Skeleton`** — themeable shimmer placeholders.
8. **`ToastHost` / `NotificationCenter`** — queue + positioning + actions.
9. **`DataTableToolbar`** — search, filters, column chooser, density, export.
10. **`ThemeManager`** — stylesheet switching + token overrides + OS color scheme.

These are all compositions of built-ins; none requires a heavy dependency. See [`ideas.md`](ideas.md) for API sketches.
