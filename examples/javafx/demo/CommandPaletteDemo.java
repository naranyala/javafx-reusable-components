package example.demo;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.List;

/** Searchable command overlay with keyboard navigation and focus restoration. */
public final class CommandPaletteDemo extends StackPane {
    private record Command(String title, Runnable action) { }
    private final List<Command> commands;
    private final TextField filter = new TextField();
    private final ListView<Command> results = new ListView<>();
    private final Label hint = new Label("Press Ctrl+K to open the palette.");
    private final StackPane overlay = new StackPane();
    private javafx.scene.Node previousFocus;
    private final javafx.event.EventHandler<KeyEvent> sceneKeyHandler = this::sceneKey;

    public CommandPaletteDemo() {
        commands = List.of(new Command("Create new document", () -> hint.setText("Created a new document")),
                new Command("Open settings", () -> hint.setText("Settings selected")),
                new Command("Export current view", () -> hint.setText("Export started")),
                new Command("Toggle sidebar", () -> hint.setText("Sidebar toggled")));
        setPadding(new Insets(24));
        hint.setId("command-palette-status");
        getChildren().add(hint);
        filter.setId("command-palette-filter");
        filter.setPromptText("Type a command…");
        filter.setAccessibleText("Search commands");
        results.setId("command-palette-results");
        results.setCellFactory(list -> new ListCell<>() {
            @Override protected void updateItem(Command item, boolean empty) { super.updateItem(item, empty); setText(empty || item == null ? null : item.title()); }
        });
        VBox card = new VBox(8, new Label("Command palette"), filter, results, new Label("↑/↓ navigate · Enter run · Esc close"));
        card.setPadding(new Insets(18));
        card.setMaxWidth(480);
        card.setMaxHeight(360);
        card.setStyle("-fx-background-color: -fx-control-inner-background; -fx-border-color: -fx-box-border; -fx-border-radius: 8; -fx-background-radius: 8;");
        overlay.getChildren().add(card);
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.35);");
        overlay.setVisible(false);
        overlay.setManaged(false);
        getChildren().add(overlay);
        filter.textProperty().addListener((o, a, b) -> updateResults(b));
        filter.setOnKeyPressed(this::handleKey);
        overlay.setOnMouseClicked(e -> { if (e.getTarget() == overlay) closePalette(); });
        results.setOnMouseClicked(e -> { if (e.getClickCount() == 2) runSelected(); });
        results.setOnKeyPressed(this::handleKey);
        setFocusTraversable(true);
        sceneProperty().addListener((o, oldScene, scene) -> {
            if (oldScene != null) oldScene.removeEventFilter(KeyEvent.KEY_PRESSED, sceneKeyHandler);
            if (scene != null) scene.addEventFilter(KeyEvent.KEY_PRESSED, sceneKeyHandler);
        });
    }

    private void sceneKey(KeyEvent event) {
        if (event.isControlDown() && event.getCode() == KeyCode.K) { event.consume(); openPalette(); }
    }
    private void openPalette() {
        previousFocus = getScene() == null ? null : getScene().getFocusOwner();
        overlay.setVisible(true); overlay.setManaged(true);
        filter.clear(); updateResults(""); filter.requestFocus();
    }
    public boolean isOpen() { return overlay.isVisible(); }

    private void closePalette() {
        overlay.setVisible(false); overlay.setManaged(false);
        if (previousFocus != null) previousFocus.requestFocus(); else requestFocus();
    }
    private void handleKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) { closePalette(); event.consume(); }
        else if (event.getCode() == KeyCode.DOWN) { results.getSelectionModel().selectNext(); event.consume(); }
        else if (event.getCode() == KeyCode.UP) { results.getSelectionModel().selectPrevious(); event.consume(); }
        else if (event.getCode() == KeyCode.ENTER) { runSelected(); event.consume(); }
    }
    private void updateResults(String query) {
        String q = query.toLowerCase(java.util.Locale.ROOT).trim();
        List<Command> matches = commands.stream().filter(c -> c.title().toLowerCase(java.util.Locale.ROOT).contains(q)).toList();
        results.getItems().setAll(matches);
        if (!matches.isEmpty()) results.getSelectionModel().selectFirst();
        results.setPlaceholder(new Label("No matching commands"));
    }
    private void runSelected() {
        Command selected = results.getSelectionModel().getSelectedItem();
        if (selected != null) { selected.action().run(); closePalette(); }
    }
}
