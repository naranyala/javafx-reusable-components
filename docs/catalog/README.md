# Catalog Index

The catalog is split by **layer of reuse**, not by alphabet. Start with the layer that matches your decision.

| Layer | Document | Use it when… |
|---|---|---|
| Built-in | [`builtin.md`](builtin.md) | You want to know what JavaFX gives you before adding a dependency. |
| Third-party | [`third-party.md`](third-party.md) | You need a commodity component and want to compare libraries. |
| Patterns | [`patterns.md`](patterns.md) | You are building your own component and want it to be themeable, bindable, accessible, and testable. |
| Ideas | [`ideas.md`](ideas.md) | You are choosing what to build next, or looking for a gap in the ecosystem. |
| Evaluation | [`evaluation.md`](evaluation.md) | You are deciding between two libraries, or build vs. buy. |

---

## Legend

| Symbol | Meaning |
|---|---|
| ✅ | Ships with JavaFX. |
| 🧩 | Available in a third-party library. |
| 🛠️ | Best built in-house (no dominant library, or the fit is product-specific). |
| ⚠️ | Caveat: maintenance, license, compatibility, or performance. |
| 💀 | Effectively unmaintained. |
| 💰 | Commercial license. |
| `S` | Small effort: roughly days. |
| `M` | Medium effort: roughly weeks. |
| `L` | Large effort: roughly months. |

---

## Version baseline

| Item | Baseline used in this catalog |
|---|---|
| JavaFX | `27.0.1` stable, `28-ea+12` early access (Nov 2026) |
| JDK | 23+ for JavaFX 25; 25+ for JavaFX 27; 21+ for many libraries |
| Build | Gradle or Maven with the JavaFX plugin; JPMS modules |
| Test | JUnit 5 + TestFX + Monocle (headless) |
| Theme | Modena (built-in), AtlantaFX, or a custom token layer |
| Icons | Ikonli, SVG (`jsvg`/`SVGPath`), or embedded fonts |

JavaFX releases move quickly. Pin versions in a version catalog (`gradle/libs.versions.toml` or Maven `dependencyManagement`) and test the JavaFX/JDK pair in CI.

---

## The 60-second decision tree

```
Do you need a visual component?
├─ Is it in javafx.scene.control / layout / chart?
│  ├─ Yes → Use it. Wrap it only if you need a product-specific API.
│  └─ No → Continue.
├─ Is it a commodity component with a mature library?
│  ├─ Yes → Adopt the library, but check license, JavaFX version, and theming.
│  └─ No → Continue.
├─ Is it a small composition of built-ins (< ~300 lines)?
│  ├─ Yes → Build it in-house as a Control or composite.
│  └─ No → Continue.
├─ Is it a deep domain editor (calendar, code editor, PDF, Gantt, map)?
│  ├─ Yes → Buy/adopt; integrate behind a thin adapter.
│  └─ No → Build it in-house with a clear public API and tests.
```

**Rule of thumb:** every dependency is a permanent maintenance and security surface. Adopt for *hard* problems (text layout, PDF, calendars), build for *product* problems (workflows, data grids, domain editors).

---

## Glossary

| Term | Meaning |
|---|---|
| **Node** | Base class for everything in the scene graph. |
| **Parent** | A node with children (`Group`, `Region`). |
| **Region** | Resizable node with background, border, padding; base for layouts and controls. |
| **Pane** | A `Region` that lays out children; base for custom layout containers. |
| **Control** | A skinnable, styleable UI element (`Button`, `TableView`). |
| **Skin** | The visual implementation of a `Control`; separated so the control can be re-skinned. |
| **Behavior** | Input handling for a control (mouse, keyboard, focus); often delegated by the skin. |
| **CSS metadata** | `CssMetaData` + `StyleableProperty` that expose a property to CSS (`-fx-*`). |
| **Pseudo-class** | A CSS state flag (`:hover`, `:focused`, `:invalid`) toggled with `PseudoClass`. |
| **Looked-up color** | A CSS variable (`-fx-accent`) resolved at apply time; the basis of themeable components. |
| **Observable / Property** | A value that notifies listeners; the basis of JavaFX binding. |
| **Binding** | A computed `ObservableValue` that updates when its dependencies change. |
| **FXML** | XML markup for scene graphs, with `fx:controller`, `fx:id`, `fx:root`. |
| **`fx:root`** | FXML root that is an existing instance (used for custom composite controls). |
| **JPMS** | Java Platform Module System; `module-info.java` controls exports and reflective access. |
| **Virtualization** | Reusing a small number of cells to render a large data set (`ListView`, `TableView`, Flowless). |

---

## What “reusable” should mean

A component is reusable when a stranger can use it without reading your source:

1. **Discoverable API.** Properties, constructors, and factories; no required subclassing.
2. **Predictable layout.** Works inside `HBox`, `VBox`, `GridPane`, and `BorderPane` without magic sizes.
3. **Themeable.** CSS style classes and looked-up colors; no hard-coded colors or fonts.
4. **Bindable.** Every meaningful value is a `Property` (or read-only property).
5. **Accessible.** Role, accessible text, keyboard operation, focus ring.
6. **Localizable.** No user-visible string literals.
7. **Testable.** Logic separated from rendering; headless tests possible.
8. **Documented.** Javadoc, a minimal example, and a screenshot/GIF.
9. **Versioned.** Semantic versioning and a compatibility statement.
10. **Packaged.** JPMS module, correct `exports`/`opens`, no split packages.

---

## Further reading

| Resource | Why it matters |
|---|---|
| [OpenJFX](https://openjfx.io/) | Official project home, release notes, and getting-started guides. |
| [JavaFX 27 API docs](https://openjfx.io/javadoc/27/) | The source of truth for every built-in class. |
| [JavaFX CSS Reference](https://openjfx.io/javadoc/27/javafx.graphics/javafx/scene/doc-files/cssref.html) | Every `-fx-` property, selector, and looked-up color. |
| [JFXCentral](https://www.jfx-central.com/) | Community directory of libraries, tools, and showcases. |
| [Scene Builder](https://gluonhq.com/products/scene-builder/) | Visual FXML editor; useful for layout, not a substitute for component design. |
| [Modena stylesheet](https://github.com/openjdk/jfx/tree/master/modules/javafx.controls/src/main/resources/com/sun/javafx/scene/control/skin/modena) | Read it to understand default control styling and looked-up colors. |
| [TestFX](https://github.com/TestFX/TestFX) | UI testing for JavaFX, including headless Monocle setup. |
| [AtlantaFX](https://github.com/mkpaz/atlantafx) | A good reference for modern CSS architecture and theme tokens. |
| [GemsFX](https://gemsfx.dlsc.com/) | A good reference for production-grade control APIs and documentation. |
| [ControlsFX](https://controlsfx.github.io/) | A good reference for broad component coverage and community maintenance. |

---

## Catalog maintenance

- Date-stamp every version claim.
- Link to the canonical repository and Maven coordinates.
- Record the license next to the library, not in a separate file.
- Mark stale libraries explicitly; “last release 2018” is a feature of the catalog.
- Prefer primary sources (repository, Maven Central, official docs) over blog posts.
