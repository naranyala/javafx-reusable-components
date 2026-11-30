package example.demo;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.prefs.Preferences;

/** Runtime light/dark theme switcher with a persisted preference. */
public final class ThemeSwitcherDemo extends VBox {
    private static final String DARK = "demo-dark-theme";
    private final Preferences preferences = Preferences.userNodeForPackage(ThemeSwitcherDemo.class);
    private final ToggleButton toggle = new ToggleButton("Use dark theme");

    public ThemeSwitcherDemo() {
        setSpacing(12);
        setPadding(new Insets(20));
        boolean dark = preferences.getBoolean("dark", false);
        toggle.setSelected(dark);
        syncLabel();
        Label sample = new Label("Theme-aware sample content");
        sample.setStyle("-fx-font-size: 18px; -fx-padding: 20px; -fx-border-color: -fx-box-border; -fx-background-color: -fx-control-inner-background;");
        getChildren().addAll(new Label("Theme switcher"), toggle, sample,
                new Label("The selected mode is saved in the user's Java Preferences."));
        toggle.setOnAction(e -> applyTheme());
        sceneProperty().addListener((o, oldScene, scene) -> {
            if (oldScene != null) oldScene.getRoot().getStyleClass().remove(DARK);
            if (scene != null) applyTheme();
        });
    }

    private void applyTheme() {
        boolean dark = toggle.isSelected();
        preferences.putBoolean("dark", dark);
        syncLabel();
        Scene scene = getScene();
        if (scene != null) {
            String css = ThemeSwitcherDemo.class.getResource("/demo/demo-theme.css").toExternalForm();
            if (!scene.getStylesheets().contains(css)) scene.getStylesheets().add(css);
            scene.getRoot().getStyleClass().remove(DARK);
            if (dark) scene.getRoot().getStyleClass().add(DARK);
        }
    }
    private void syncLabel() { toggle.setText(toggle.isSelected() ? "Use light theme" : "Use dark theme"); }
}
