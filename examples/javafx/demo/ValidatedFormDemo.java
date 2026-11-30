package example.demo;

import example.form.ValidatedTextField;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Multi-field form example with submit gating and focus-first-invalid behavior. */
public final class ValidatedFormDemo extends VBox {
    public ValidatedFormDemo() {
        setSpacing(12);
        setPadding(new Insets(16));
        ValidatedTextField name = new ValidatedTextField("Name", v -> v.isBlank() ? "Name is required" : null);
        ValidatedTextField email = new ValidatedTextField("Email", v ->
                v.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$") ? null : "Enter a valid email address");
        Label status = new Label("Complete both fields to submit.");
        Button submit = new Button("Create account");
        Runnable update = () -> submit.setDisable(name.getText().isBlank() || !email.isValid());
        name.textProperty().addListener((o, a, b) -> update.run());
        email.textProperty().addListener((o, a, b) -> { email.validate(); update.run(); });
        submit.setOnAction(e -> {
            if (!name.validate()) { name.requestFocus(); status.setText("Fix the name field."); }
            else if (!email.validate()) { email.requestFocus(); status.setText("Fix the email field."); }
            else status.setText("Submitted for " + name.getText() + "!");
        });
        submit.setDisable(true);
        getChildren().addAll(new Label("Validated form flow"), name, email, submit, status);
    }
}
