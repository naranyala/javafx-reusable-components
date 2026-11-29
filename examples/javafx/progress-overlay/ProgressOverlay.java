package example.progress;

import javafx.geometry.Pos;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.StackPane;

/** Content pane with a simple, accessible blocking progress overlay. */
public final class ProgressOverlay extends StackPane {
    private final StackPane overlay = new StackPane();
    private final ProgressIndicator indicator = new ProgressIndicator();
    private final Label message = new Label("Loading…");

    public ProgressOverlay(javafx.scene.Node content) {
        getStyleClass().add("progress-overlay-host");
        overlay.getStyleClass().add("progress-overlay");
        overlay.setAlignment(Pos.CENTER);
        indicator.setAccessibleRole(AccessibleRole.PROGRESS_INDICATOR);
        indicator.setAccessibleText("Loading");
        message.getStyleClass().add("progress-overlay-message");
        overlay.getChildren().addAll(indicator, message);
        overlay.setVisible(false);
        overlay.setManaged(false);
        getChildren().addAll(content, overlay);
    }

    public void show(String text) {
        message.setText(text == null || text.isBlank() ? "Loading…" : text);
        indicator.setAccessibleText(message.getText());
        overlay.setVisible(true);
        overlay.setManaged(true);
        overlay.toFront();
    }

    public void hide() {
        overlay.setVisible(false);
        overlay.setManaged(false);
    }

    public boolean isShowing() { return overlay.isVisible(); }
}
