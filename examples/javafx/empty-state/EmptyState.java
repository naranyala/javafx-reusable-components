package example.empty;

import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Pos;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** A simple empty-state message with an optional action. */
public final class EmptyState extends VBox {
    private final Label title = new Label();
    private final Label message = new Label();
    private final Button action = new Button();
    private final StringProperty titleText = new SimpleStringProperty(this, "titleText", "Nothing here yet");
    private final StringProperty messageText = new SimpleStringProperty(this, "messageText", "");

    public EmptyState() {
        getStyleClass().add("empty-state");
        setAlignment(Pos.CENTER);
        setSpacing(8);
        title.getStyleClass().add("empty-state-title");
        message.getStyleClass().add("empty-state-message");
        message.setWrapText(true);
        action.getStyleClass().add("empty-state-action");
        action.setVisible(false);
        action.setManaged(false);
        title.textProperty().bind(titleText);
        message.textProperty().bind(messageText);
        setAccessibleRole(AccessibleRole.PARENT);
        getChildren().addAll(title, message, action);
    }

    public StringProperty titleTextProperty() { return titleText; }
    public String getTitleText() { return titleText.get(); }
    public void setTitleText(String value) { titleText.set(value); }
    public StringProperty messageTextProperty() { return messageText; }
    public String getMessageText() { return messageText.get(); }
    public void setMessageText(String value) { messageText.set(value); }

    public void setAction(String label, Runnable handler) {
        boolean enabled = label != null && !label.isBlank() && handler != null;
        action.setText(enabled ? label : "");
        action.setOnAction(enabled ? event -> handler.run() : null);
        action.setVisible(enabled);
        action.setManaged(enabled);
    }
}
