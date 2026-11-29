package example.dialog;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Window;

import java.util.Optional;

/** Small owner-aware wrapper around standard JavaFX dialogs. */
public final class DialogService {
    private final Window owner;

    public DialogService(Window owner) {
        this.owner = owner;
    }

    public boolean confirm(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        configure(alert, title, message);
        Optional<ButtonType> result = alert.showAndWait();
        return result.filter(button -> button == ButtonType.OK).isPresent();
    }

    public void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        configure(alert, title, message);
        alert.showAndWait();
    }

    private void configure(Alert alert, String title, String message) {
        if (owner != null) alert.initOwner(owner);
        alert.setTitle(title == null ? "" : title);
        alert.setHeaderText(null);
        alert.setContentText(message == null ? "" : message);
    }
}
