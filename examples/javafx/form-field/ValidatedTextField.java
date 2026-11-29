package example.form;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.css.PseudoClass;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.Objects;
import java.util.function.Function;

/** Text input that displays validation feedback after validation is requested. */
public final class ValidatedTextField extends VBox {
    private static final PseudoClass INVALID = PseudoClass.getPseudoClass("invalid");
    private final Label label = new Label();
    private final TextField input = new TextField();
    private final Label error = new Label();
    private final StringProperty labelText = new SimpleStringProperty(this, "labelText", "");
    private final BooleanProperty valid = new SimpleBooleanProperty(this, "valid", true);
    private Function<String, String> validator = value -> null;
    private boolean validationRequested;

    public ValidatedTextField(String labelText, Function<String, String> validator) {
        this.labelText.set(Objects.requireNonNull(labelText));
        this.validator = Objects.requireNonNull(validator);
        getStyleClass().add("validated-field");
        label.textProperty().bind(this.labelText);
        input.setAccessibleRole(AccessibleRole.TEXT_FIELD);
        error.getStyleClass().add("validation-error");
        error.setVisible(false);
        error.setManaged(false);
        input.textProperty().addListener((obs, oldValue, newValue) -> {
            if (validationRequested) validate();
        });
        valid.addListener((obs, wasValid, isValid) -> {
            input.pseudoClassStateChanged(INVALID, !isValid);
            input.setAccessibleHelp(isValid ? null : error.getText());
        });
        getChildren().addAll(label, input, error);
    }

    public StringProperty textProperty() { return input.textProperty(); }
    public String getText() { return input.getText(); }
    public void setText(String value) { input.setText(value); }
    public BooleanProperty validProperty() { return valid; }
    public boolean isValid() { return valid.get(); }

    /** Returns true if valid; reveals and updates the error message. */
    public boolean validate() {
        validationRequested = true;
        String message = validator.apply(input.getText());
        boolean isValid = message == null || message.isBlank();
        error.setText(isValid ? "" : message);
        error.setVisible(!isValid);
        error.setManaged(!isValid);
        valid.set(isValid);
        return isValid;
    }

    public void setValidator(Function<String, String> validator) {
        this.validator = Objects.requireNonNull(validator);
        if (validationRequested) validate();
    }
}
