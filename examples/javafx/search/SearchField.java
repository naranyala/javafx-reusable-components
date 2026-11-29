package example.search;

import javafx.animation.PauseTransition;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Pos;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

import java.util.Objects;
import java.util.function.Consumer;

/** A reusable search field with a clear button and debounced search callback. */
public final class SearchField extends HBox implements AutoCloseable {
    private final TextField input = new TextField();
    private final Button clearButton = new Button("×");
    private final PauseTransition debounce = new PauseTransition();
    private final IntegerProperty delayMillis =
            new SimpleIntegerProperty(this, "delayMillis", 250);
    private final StringProperty promptText =
            new SimpleStringProperty(this, "promptText", "Search");
    private Consumer<String> onSearch = query -> { };

    public SearchField() {
        getStyleClass().add("search-field");
        setAlignment(Pos.CENTER_LEFT);
        input.getStyleClass().add("search-field-input");
        clearButton.getStyleClass().add("search-field-clear");
        clearButton.setAccessibleRole(AccessibleRole.BUTTON);
        clearButton.setAccessibleText("Clear search");
        clearButton.setFocusTraversable(false);
        clearButton.setVisible(false);
        clearButton.setManaged(false);
        input.setAccessibleText("Search");
        input.promptTextProperty().bind(promptText);
        input.textProperty().addListener((observable, oldValue, newValue) -> {
            boolean hasText = !newValue.isEmpty();
            clearButton.setVisible(hasText);
            clearButton.setManaged(hasText);
            debounce.setDuration(Duration.millis(getDelayMillis()));
            debounce.playFromStart();
        });
        clearButton.setOnAction(event -> input.clear());
        debounce.setOnFinished(event -> onSearch.accept(input.getText()));
        delayMillis.addListener((observable, oldValue, newValue) -> {
            if (newValue.intValue() < 0) {
                throw new IllegalArgumentException("delayMillis must be >= 0");
            }
        });
        getChildren().addAll(input, clearButton);
    }

    public StringProperty textProperty() { return input.textProperty(); }
    public String getText() { return input.getText(); }
    public void setText(String value) { input.setText(value); }

    public StringProperty promptTextProperty() { return promptText; }
    public String getPromptText() { return promptText.get(); }
    public void setPromptText(String value) { promptText.set(value); }

    public IntegerProperty delayMillisProperty() { return delayMillis; }
    public int getDelayMillis() { return delayMillis.get(); }
    public void setDelayMillis(int value) {
        if (value < 0) throw new IllegalArgumentException("delayMillis must be >= 0");
        delayMillis.set(value);
    }

    /** Called on the JavaFX Application Thread after typing pauses. */
    public void setOnSearch(Consumer<String> callback) {
        onSearch = Objects.requireNonNull(callback, "callback");
    }

    /** Stops any pending callback; call when permanently disposing this component. */
    @Override public void close() {
        debounce.stop();
    }
}
