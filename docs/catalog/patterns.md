# Patterns for Reusable JavaFX Components

> How to build components that survive contact with a real application: themeable, bindable, accessible, testable, and packageable.

JavaFX gives you two ways to make a component: **compose existing nodes** (fast, flexible) or **extend `Control` with a `Skin`** (themeable, skinnable, the “JavaFX way”). Most production libraries use both: a `Control` for the public API and a `Skin` that composes built-in nodes.

This document is a practical blueprint, not a framework. The snippets are intentionally small; adapt package names and styling to your project.

---

## 1. The component model

```
Control  ──creates──▶  Skin  ──builds──▶  scene graph nodes
   │                     │
   ├─ properties         ├─ listeners/bindings
   ├─ pseudo-classes     ├─ layout
   ├─ CSS metadata       └─ input behavior
   └─ accessibility
```

**Why separate `Control` and `Skin`?**

- The control is the stable API; the skin is replaceable.
- CSS can target the control and its skin parts.
- Behavior (input, focus, keyboard) can be tested independently.
- Third parties can re-skin without forking your API.

**When not to use `Control` + `Skin`:** if the component is a fixed composition (a search box made of a `TextField` and a `Button`), a `VBox`/`HBox` subclass with `fx:root` is simpler. Use `Control` when you need custom rendering, CSS metadata, or a replaceable skin.

---

## 2. Pattern A — `Control` + `Skin` (recommended for real controls)

### 2.1 The control

```java
package com.example.components.rating;

import javafx.beans.property.*;
import javafx.css.PseudoClass;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Control;
import javafx.scene.control.Skin;

public class Rating extends Control {

    private static final String DEFAULT_STYLE_CLASS = "rating";
    private static final PseudoClass READ_ONLY = PseudoClass.getPseudoClass("read-only");

    private final IntegerProperty max = new SimpleIntegerProperty(this, "max", 5) {
        @Override protected void invalidated() {
            if (get() < 1) set(1);
            if (getValue() > get()) setValue(get());
        }
    };

    private final IntegerProperty value = new SimpleIntegerProperty(this, "value", 0) {
        @Override protected void invalidated() {
            if (get() < 0) set(0);
            if (get() > getMax()) set(getMax());
        }
    };

    private final BooleanProperty readOnly = new SimpleBooleanProperty(this, "readOnly", false) {
        @Override protected void invalidated() {
            pseudoClassStateChanged(READ_ONLY, get());
        }
    };

    public Rating() {
        getStyleClass().add(DEFAULT_STYLE_CLASS);
        setFocusTraversable(true);
        setAccessibleRole(AccessibleRole.SLIDER);
        setAccessibleText("Rating");
    }

    public Rating(int max, int value) {
        this();
        setMax(max);
        setValue(value);
    }

    public final IntegerProperty maxProperty() { return max; }
    public final int getMax() { return max.get(); }
    public final void setMax(int value) { max.set(value); }

    public final IntegerProperty valueProperty() { return value; }
    public final int getValue() { return value.get(); }
    public final void setValue(int value) { this.value.set(value); }

    public final BooleanProperty readOnlyProperty() { return readOnly; }
    public final boolean isReadOnly() { return readOnly.get(); }
    public final void setReadOnly(boolean value) { readOnly.set(value); }

    @Override protected Skin<?> createDefaultSkin() {
        return new RatingSkin(this);
    }

    @Override public String getUserAgentStylesheet() {
        return Rating.class.getResource("rating.css").toExternalForm();
    }
}
```

**Notes:**

- Property triplet: `xxxProperty()`, `getXxx()`, `setXxx()`. Never expose the backing field.
- Clamp in `invalidated()` (or in the setter) so bindings cannot put the control in an invalid state.
- `getUserAgentStylesheet()` is optional; without it, users must add your CSS manually.
- `setAccessibleRole` matters: screen readers otherwise announce “pane”.

### 2.2 The skin

```java
package com.example.components.rating;

import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.control.SkinBase;
import javafx.scene.layout.HBox;
import javafx.scene.shape.SVGPath;

public class RatingSkin extends SkinBase<Rating> {

    private static final PseudoClass FILLED = PseudoClass.getPseudoClass("filled");
    private static final String STAR =
        "M12 2l3.09 6.26L22 9.27l-5 4.87L18.18 22 12 18.56 5.82 22 7 14.14 2 9.27l6.91-1.01L12 2z";

    private final HBox box = new HBox(4);

    public RatingSkin(Rating control) {
        super(control);
        box.setAlignment(Pos.CENTER_LEFT);
        getChildren().add(box);

        control.maxProperty().addListener((obs, old, max) -> rebuild());
        control.valueProperty().addListener((obs, old, value) -> update());
        control.readOnlyProperty().addListener((obs, old, readOnly) -> updateCursor());

        rebuild();
    }

    private void rebuild() {
        box.getChildren().clear();
        for (int i = 0; i < getSkinnable().getMax(); i++) {
            int index = i + 1;
            SVGPath star = new SVGPath();
            star.setContent(STAR);
            star.getStyleClass().add("star");
            star.setOnMouseClicked(e -> {
                if (!getSkinnable().isReadOnly()) {
                    getSkinnable().setValue(index);
                }
            });
            box.getChildren().add(star);
        }
        update();
        updateCursor();
    }

    private void update() {
        int value = getSkinnable().getValue();
        for (int i = 0; i < box.getChildren().size(); i++) {
            box.getChildren().get(i).pseudoClassStateChanged(FILLED, i < value);
        }
    }

    private void updateCursor() {
        box.setCursor(getSkinnable().isReadOnly()
            ? javafx.scene.Cursor.DEFAULT
            : javafx.scene.Cursor.HAND);
    }

    @Override protected double computePrefWidth(double height, double topInset, double rightInset,
                                                double bottomInset, double leftInset) {
        return getSkinnable().getMax() * 28 + (getSkinnable().getMax() - 1) * 4;
    }

    @Override protected double computePrefHeight(double width, double topInset, double rightInset,
                                                 double bottomInset, double leftInset) {
        return 32;
    }
}
```

### 2.3 The CSS

```css
.rating {
    -fx-spacing: 4;
    -fx-padding: 2;
}

.rating .star {
    -fx-fill: -fx-text-base-color;
    -fx-opacity: 0.25;
    -fx-scale-x: 1;
    -fx-scale-y: 1;
}

.rating .star:hover {
    -fx-opacity: 0.5;
}

.rating .star:filled {
    -fx-fill: -fx-accent;
    -fx-opacity: 1;
}

.rating:read-only {
    -fx-opacity: 0.8;
}

.rating:focused {
    -fx-effect: dropshadow(gaussian, -fx-focus-color, 6, 0.2, 0, 0);
}
```

**Why this is reusable:** the colors are looked-up (`-fx-accent`, `-fx-text-base-color`), the state is a pseudo-class, and the sizes are CSS-controllable. A theme can restyle it without touching Java.

---

## 3. Pattern B — FXML composite with `fx:root`

Use this for fixed compositions (search box, form row, toolbar group) where a full `Control`/`Skin` split is overkill.

### 3.1 Java

```java
package com.example.components.search;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

import java.io.IOException;
import java.util.ResourceBundle;

public class SearchBox extends HBox {

    @FXML private TextField field;

    public SearchBox() {
        FXMLLoader loader = new FXMLLoader(SearchBox.class.getResource("SearchBox.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        loader.setResources(ResourceBundle.getBundle("com.example.components.search.messages"));
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load SearchBox.fxml", e);
        }
    }

    public TextField getField() {
        return field;
    }
}
```

### 3.2 FXML

```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.HBox?>
<fx:root type="javafx.scene.layout.HBox"
         xmlns:fx="http://javafx.com/fxml"
         styleClass="search-box" spacing="6">
    <TextField fx:id="field" promptText="%search.prompt" HBox.hgrow="ALWAYS"/>
</fx:root>
```

### 3.3 Rules

- Always call `loader.setRoot(this)` **before** `loader.load()`.
- Call `loader.setController(this)` only if the root is not also the controller; using the same object is fine for simple composites.
- Never put logic in the FXML; expose properties/methods on the composite.
- If you use JPMS, `opens` the package to `javafx.fxml`.
- If the composite grows beyond ~200 lines or needs custom rendering, promote it to `Control` + `Skin`.

---

## 4. Pattern C — custom layout pane

For layout algorithms that the built-in panes do not cover (equal columns, radial layout, masonry, responsive grids).

```java
package com.example.components.layout;

import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

public class EqualWidthPane extends Pane {

    @Override protected void layoutChildren() {
        int count = getChildren().size();
        if (count == 0) return;

        double width = getWidth() / count;
        double height = getHeight();
        double x = 0;

        for (Node child : getChildren()) {
            layoutInArea(child, x, 0, width, height, 0, HPos.CENTER, VPos.CENTER);
            x += width;
        }
    }

    @Override protected double computePrefWidth(double height) {
        return getChildren().stream()
            .mapToDouble(Node::prefWidth)
            .max()
            .orElse(0) * Math.max(1, getChildren().size());
    }
}
```

**Rules for custom panes:**

- Override `layoutChildren()`, `computePrefWidth/Height`, `computeMinWidth/Height`.
- Use `layoutInArea` to respect margins and alignment.
- Call `requestLayout()` when children or constraints change.
- Never call `resize()`/`relocate()` on children outside `layoutChildren()`.
- Respect `Node.getContentBias()` if width depends on height (or vice versa).

---

## 5. Pattern D — lightweight custom `Region`

For purely visual components (badges, skeletons, separators, progress rings), extend `Region` and draw in `layoutChildren()` or use a `Canvas`.

```java
public class Skeleton extends Region {
    private final Rectangle block = new Rectangle();

    public Skeleton() {
        getStyleClass().add("skeleton");
        getChildren().add(block);
        block.getStyleClass().add("skeleton-block");
    }

    @Override protected void layoutChildren() {
        block.setX(0);
        block.setY(0);
        block.setWidth(getWidth());
        block.setHeight(getHeight());
        block.setArcWidth(8);
        block.setArcHeight(8);
    }

    @Override protected double computePrefWidth(double height) { return 120; }
    @Override protected double computePrefHeight(double width) { return 16; }
}
```

Add the shimmer with a `Timeline` that animates a `LinearGradient` stop or a `TranslateTransition` on a highlight rectangle. Honor `Platform.getPreferences().isReducedMotion()`.

---

## 6. Properties and bindings

### 6.1 Property triplet

```java
private final StringProperty title = new SimpleStringProperty(this, "title", "");

public final StringProperty titleProperty() { return title; }
public final String getTitle() { return title.get(); }
public final void setTitle(String value) { title.set(value); }
```

### 6.2 Read-only derived state

```java
private final ReadOnlyStringWrapper status =
    new ReadOnlyStringWrapper(this, "status", "idle");

public final ReadOnlyStringProperty statusProperty() {
    return status.getReadOnlyProperty();
}

public final String getStatus() { return status.get(); }

private void setStatus(String value) { status.set(value); }
```

### 6.3 Bidirectional binding

```java
field.textProperty().bindBidirectional(model.nameProperty());
```

**Warning:** a bound property cannot be set directly (`set` throws). Decide ownership: either the component owns the value and exposes a property, or the caller binds it.

### 6.4 Lazy/list properties

```java
private final ListProperty<Tag> tags =
    new SimpleListProperty<>(this, "tags", FXCollections.observableArrayList());

public final ListProperty<Tag> tagsProperty() { return tags; }
public final ObservableList<Tag> getTags() { return tags.get(); }
public final void setTags(ObservableList<Tag> value) { tags.set(value); }
```

Use `FXCollections.unmodifiableObservableList` for read-only exposure.

### 6.5 Binding helpers

```java
BooleanBinding invalid = emailField.textProperty().isEmpty()
    .or(passwordField.textProperty().length().lessThan(8));

saveButton.disableProperty().bind(invalid);

label.textProperty().bind(Bindings.format("%s (%d)", nameProperty, countProperty));
```

---

## 7. CSS metadata and pseudo-classes

### 7.1 Expose a styleable property

```java
private static final CssMetaData<Rating, Color> STAR_COLOR =
    new CssMetaData<>("-fx-star-color", ColorConverter.getInstance(), Color.GOLD) {
        @Override public boolean isSettable(Rating control) {
            return control.starColor == null || !control.starColor.isBound();
        }
        @Override public StyleableProperty<Color> getStyleableProperty(Rating control) {
            return (StyleableProperty<Color>) control.starColor;
        }
    };

private final StyleableObjectProperty<Color> starColor =
    new SimpleStyleableObjectProperty<>(STAR_COLOR, this, "starColor", Color.GOLD);

private static final List<CssMetaData<? extends Styleable, ?>> CSS_META_DATA;
static {
    List<CssMetaData<? extends Styleable, ?>> list =
        new ArrayList<>(Control.getClassCssMetaData());
    list.add(STAR_COLOR);
    CSS_META_DATA = Collections.unmodifiableList(list);
}

@Override public List<CssMetaData<? extends Styleable, ?>> getControlCssMetaData() {
    return CSS_META_DATA;
}
```

Then in CSS:

```css
.rating {
    -fx-star-color: #f59e0b;
}
```

### 7.2 Pseudo-classes

```java
private static final PseudoClass INVALID = PseudoClass.getPseudoClass("invalid");
private static final PseudoClass LOADING = PseudoClass.getPseudoClass("loading");

pseudoClassStateChanged(INVALID, !isValid());
pseudoClassStateChanged(LOADING, isLoading());
```

```css
.form-field:invalid .text-field {
    -fx-border-color: -fx-error;
}
.form-field:loading {
    -fx-opacity: 0.6;
}
```

### 7.3 Looked-up colors

Define tokens once, use everywhere:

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

.card {
    -fx-background-color: -app-surface;
    -fx-border-color: -app-border;
    -fx-background-radius: 12;
    -fx-border-radius: 12;
}
```

### 7.4 Theme switching

```java
public final class ThemeManager {

    private final Scene scene;

    public ThemeManager(Scene scene) {
        this.scene = scene;
    }

    public void apply(String stylesheetUrl) {
        scene.getStylesheets().setAll(stylesheetUrl);
    }

    public void applyLight() {
        apply(ThemeManager.class.getResource("light.css").toExternalForm());
    }

    public void applyDark() {
        apply(ThemeManager.class.getResource("dark.css").toExternalForm());
    }
}
```

For OS-driven themes, read `Platform.getPreferences().getColorScheme()` and listen for changes. Provide a manual override.

---

## 8. Validation

### 8.1 `TextFormatter` for input constraints

```java
TextFormatter<Integer> formatter = new TextFormatter<>(
    new IntegerStringConverter(),
    0,
    change -> change.getControlNewText().matches("\\d{0,3}") ? change : null
);

ageField.setTextFormatter(formatter);
formatter.valueProperty().bindBidirectional(model.ageProperty());
```

### 8.2 ValidatorFX for form-level validation

```java
Validator validator = new Validator();

validator.createCheck()
    .dependsOn("email", emailField.textProperty())
    .withValidator(email -> email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
    .withMessage("Enter a valid email address")
    .decorates(emailField);

validator.createCheck()
    .dependsOn("password", passwordField.textProperty())
    .withValidator(password -> password.length() >= 8)
    .withMessage("At least 8 characters")
    .decorates(passwordField);

saveButton.disableProperty().bind(validator.validProperty().not());
```

### 8.3 Validation states in your component

Expose `validationStateProperty()` (`NONE`, `INFO`, `WARNING`, `ERROR`, `SUCCESS`) and map it to a pseudo-class + accessible text. Do not encode errors only in color; add an icon and a message.

---

## 9. Accessibility

### 9.1 Minimum for a custom control

```java
setAccessibleRole(AccessibleRole.BUTTON);
setAccessibleText("Add item");
setAccessibleHelp("Press Enter to add the current text as an item");
setFocusTraversable(true);
```

### 9.2 Override accessible attributes

```java
@Override public Object queryAccessibleAttribute(AccessibleAttribute attribute, Object... parameters) {
    return switch (attribute) {
        case TEXT -> getTitle();
        case ROLE -> AccessibleRole.BUTTON;
        case DISABLED -> isDisabled();
        default -> super.queryAccessibleAttribute(attribute, parameters);
    };
}
```

### 9.3 Keyboard operation

```java
setOnKeyPressed(event -> {
    switch (event.getCode()) {
        case ENTER, SPACE -> { fire(); event.consume(); }
        case LEFT -> { decrement(); event.consume(); }
        case RIGHT -> { increment(); event.consume(); }
        default -> { }
    }
});
```

### 9.4 Focus and high contrast

- Keep a visible focus ring (`-fx-focus-color`, `:focused`).
- Do not remove focus traversal for interactive elements.
- Do not rely on color alone; use icons/text.
- Test with keyboard only, then with NVDA/VoiceOver/Orca.
- Respect `Platform.getPreferences().isReducedMotion()` for animations.

---

## 10. Internationalization

### 10.1 No literals

```java
ResourceBundle bundle = ResourceBundle.getBundle("com.example.ui.messages", locale);
label.setText(bundle.getString("save.label"));
```

FXML:

```xml
<Button text="%save.label"/>
```

### 10.2 Locale-aware formatting

```java
NumberFormat.getCurrencyInstance(locale).format(amount);
NumberFormat.getPercentInstance(locale).format(ratio);
DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(locale);
```

### 10.3 Layout

- Avoid fixed widths for text; let labels grow.
- Support `NodeOrientation.RIGHT_TO_LEFT` for RTL locales.
- Use `TextAlignment`/`HPos` rather than hard-coded coordinates.
- Test with pseudo-localization (long strings) and at 200% font scaling.

---

## 11. Concurrency

### 11.1 `Task`

```java
Task<List<Customer>> task = new Task<>() {
    @Override protected List<Customer> call() throws Exception {
        return repository.findAll();
    }
};

task.setOnSucceeded(e -> table.getItems().setAll(task.getValue()));
task.setOnFailed(e -> showError(task.getException()));

executor.submit(task);
```

### 11.2 Debounce

```java
PauseTransition debounce = new PauseTransition(Duration.millis(250));
debounce.setOnFinished(e -> search(field.getText()));
field.textProperty().addListener((obs, old, text) -> debounce.playFromStart());
```

### 11.3 Rules

- Never touch the scene graph off the FX thread.
- Use `Task`/`Service` or `CompletableFuture` + `Platform.runLater`.
- Cancel work when the component is disposed or the window closes.
- Keep `Task` progress/message updates coarse; they are events, not a render loop.
- Do not use `Thread.sleep` on the FX thread.

---

## 12. Performance

| Problem | Fix |
|---|---|
| Huge lists/tables | `setFixedCellSize`, virtualized cells, `Flowless` for custom views |
| Expensive cell graphics | Reuse cells; avoid creating nodes in `updateItem` |
| Many nodes | `Canvas` for dense visuals; `Group`/`Region` caching |
| Layout thrash | Batch updates; avoid `requestLayout` in loops |
| Expensive effects | Cache static effects; use CSS shadows; disable on low-end |
| Image scaling | `setSmooth(false)` for pixel art; pre-scale images |
| CSS overhead | Keep selectors shallow; avoid universal selectors |
| Animation | Pause when hidden; honor reduced motion; use `Timeline` not per-frame allocations |

**Profiling:** `-Djavafx.pulseLogger=true`, Java Flight Recorder, VisualVM, `-Dprism.verbose=true`, and TestFX performance tests for regressions.

---

## 13. Testing

### 13.1 Logic tests (no toolkit)

Test models, validators, converters, and property logic with plain JUnit. Keep rendering out of the logic.

### 13.2 UI tests with TestFX

```java
@ExtendWith(ApplicationExtension.class)
class RatingTest {

    @Start
    void start(Stage stage) {
        stage.setScene(new Scene(new Rating(5, 0), 200, 60));
        stage.show();
    }

    @Test void clicking_a_star_sets_the_value(FxRobot robot) {
        Rating rating = robot.lookup(".rating").queryAs(Rating.class);
        robot.clickOn(rating.lookupAll(".star").iterator().next());
        assertThat(rating.getValue()).isEqualTo(1);
    }
}
```

### 13.3 Headless CI

```properties
testfx.robot=glass
testfx.headless=true
prism.order=sw
glass.platform=Monocle
monocle.platform=Headless
```

Use the Monocle version that matches your JavaFX version.

### 13.4 What to test

- Property clamping and defaults.
- Bindings (one-way, bidirectional, read-only).
- Keyboard and focus behavior.
- CSS pseudo-class transitions.
- Accessibility attributes.
- Disposal (listeners removed, animations stopped).
- Rendering snapshots (optional; brittle across platforms).

---

## 14. JPMS and packaging

### 14.1 `module-info.java`

```java
module com.example.jfx.components {
    requires transitive javafx.controls;
    requires transitive javafx.fxml;
    requires java.prefs;

    exports com.example.jfx.components.rating;
    exports com.example.jfx.components.search;
    exports com.example.jfx.components.form;

    opens com.example.jfx.components.search to javafx.fxml;
    opens com.example.jfx.components.form to javafx.fxml;
}
```

**Rules:**

- `requires transitive` for JavaFX types in your public API.
- `exports` only public packages.
- `opens ... to javafx.fxml` only packages with FXML controllers/`@FXML` fields.
- Do not export internal packages.
- Avoid split packages across modules.
- Test on the module path, not just the classpath.

### 14.2 Build

- Gradle: `org.openjfx.javafxplugin`, `org.beryx.jlink` (optional), version catalog.
- Maven: `javafx-maven-plugin`, `maven-compiler-plugin` with `release`.
- Publish sources + Javadoc.
- Provide a sample app module that depends on the library.

### 14.3 Native packaging

- `jpackage` for installers.
- `jlink` for a trimmed runtime image.
- GraalVM native-image via Gluon Substrate if startup size matters; budget time for reflection config.

---

## 15. API design checklist

Before publishing a component, verify:

- [ ] No-arg constructor works (FXML/Scene Builder).
- [ ] Every stateful value has a property triplet.
- [ ] Derived state is a read-only property.
- [ ] Defaults are sensible and documented.
- [ ] Values are clamped/validated at the boundary.
- [ ] Style class is added in the constructor.
- [ ] `createDefaultSkin()` returns a skin (or the component is a composite).
- [ ] CSS metadata exists for themeable values.
- [ ] Pseudo-classes represent states (`:invalid`, `:loading`, `:empty`).
- [ ] Colors/fonts/sizes come from CSS, not Java.
- [ ] Accessibility role/text/help are set.
- [ ] Keyboard operation works (Tab, Space/Enter, arrows where relevant).
- [ ] Focus ring is visible.
- [ ] No user-visible string literals.
- [ ] No blocking work on the FX thread.
- [ ] Listeners/animation are cleaned up on disposal.
- [ ] Works in `HBox`, `VBox`, `GridPane`, `BorderPane`.
- [ ] Handles `null`/empty data without exceptions.
- [ ] Javadoc on every public type/member.
- [ ] A minimal sample and a screenshot/GIF.
- [ ] TestFX test for the primary interaction.
- [ ] JPMS `exports`/`opens` are correct.
- [ ] Versioned with semantic versioning.

---

## 16. Common mistakes

| Mistake | Consequence | Fix |
|---|---|---|
| Adding children to a `Control` | `Control` is not a `Parent`; it has no children | Put nodes in the `Skin` |
| Hard-coding colors | Cannot theme/dark-mode | Use looked-up colors |
| Calling `set` on a bound property | `RuntimeException` | Bind or use a listener; define ownership |
| Not removing listeners | Memory leaks | Remove in `dispose()` or use weak listeners |
| Heavy work in `updateItem` | Scroll jank | Reuse cells; defer work |
| Fixed sizes for text | Clipping at large fonts/RTL | Use `prefWidth`/`computePrefWidth` |
| Ignoring `null` selection | NPE on clear | Handle empty selection |
| Custom focus order without traversal | Keyboard users stuck | `setFocusTraversable`, `requestFocus` |
| Animations without reduced-motion | Accessibility issue | Check `Platform.getPreferences()` |
| Depending on `com.sun.javafx.*` | Breaks on upgrade | Use public API |
| `WebView` for everything | Memory/security/old engine | Use native controls where possible |
| No disposal | Timers/listeners keep components alive | Implement `dispose()` in skin/control |

---

## 17. A minimal module layout

```
com.example.jfx.components/
├── src/main/java/
│   ├── module-info.java
│   └── com/example/jfx/components/
│       ├── rating/
│       │   ├── Rating.java
│       │   ├── RatingSkin.java
│       │   └── rating.css
│       ├── search/
│       │   ├── SearchBox.java
│       │   ├── SearchBox.fxml
│       │   └── messages.properties
│       └── form/
│           ├── FormField.java
│           └── ValidationState.java
├── src/main/resources/
│   └── ... (or co-located, depending on build)
├── src/test/java/
│   └── com/example/jfx/components/rating/RatingTest.java
└── build.gradle.kts
```

Keep CSS next to the control that owns it, or in a shared `theme/` package. Either way, load it deterministically via `getResource()` and fail fast if it is missing.
