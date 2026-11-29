package example.toast;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

/** Displays one transient notification at the bottom of a StackPane. */
public final class ToastHost implements AutoCloseable {
    private final StackPane host;
    private Label currentToast;
    private PauseTransition timer;
    private FadeTransition fade;

    public ToastHost(StackPane host) {
        this.host = host;
    }

    /** Shows a message for the requested duration, replacing any visible toast. */
    public void show(String message, Duration duration) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
        if (duration == null || duration.lessThan(Duration.ZERO)) {
            throw new IllegalArgumentException("duration must be non-negative");
        }
        removeCurrent();

        Label toast = new Label(message);
        toast.getStyleClass().add("toast");
        toast.setAccessibleRole(AccessibleRole.TEXT);
        toast.setAccessibleText(message);
        toast.setWrapText(true);
        currentToast = toast;
        StackPane.setAlignment(toast, Pos.BOTTOM_CENTER);
        StackPane.setMargin(toast, new Insets(0, 16, 24, 16));
        host.getChildren().add(toast);

        fade = new FadeTransition(Duration.millis(160), toast);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();

        timer = new PauseTransition(duration);
        timer.setOnFinished(event -> dismiss(toast));
        timer.play();
    }

    private void dismiss(Label toast) {
        if (toast != currentToast) return;
        fade = new FadeTransition(Duration.millis(180), toast);
        fade.setFromValue(toast.getOpacity());
        fade.setToValue(0);
        fade.setOnFinished(event -> {
            if (toast == currentToast) removeCurrent();
        });
        fade.play();
    }

    private void removeCurrent() {
        if (timer != null) timer.stop();
        if (fade != null) fade.stop();
        if (currentToast != null) host.getChildren().remove(currentToast);
        currentToast = null;
        timer = null;
        fade = null;
    }

    @Override public void close() {
        removeCurrent();
    }
}
