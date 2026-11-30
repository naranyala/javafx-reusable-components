package example.demo;

import example.asyncsearch.AsyncSearchPane;
import example.autosave.AutoSaveController;
import example.dialog.DialogService;
import example.empty.EmptyState;
import example.form.ValidatedTextField;
import example.progress.ProgressOverlay;
import example.search.SearchField;
import example.shortcuts.ShortcutRegistry;
import example.taginput.TagInput;
import example.toast.ToastHost;
import example.wizard.WizardPane;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import javafx.util.Duration;

import java.util.List;

/** Single-window gallery/launcher for the standalone JavaFX examples. */
public final class DemoLauncher extends Application {
    private final java.util.List<AutoCloseable> disposables = new java.util.ArrayList<>();
    private Label shortcutStatus = new Label("Select the Keyboard shortcuts demo first.");
    private ShortcutRegistry shortcutRegistry;
    private AutoCloseable shortcutRegistration;

    @Override public void start(Stage stage) {
        Map<String, Supplier<javafx.scene.Node>> demos = new LinkedHashMap<>();
        demos.put("Search", this::searchDemo);
        demos.put("Toast", this::toastDemo);
        demos.put("Empty state", this::emptyDemo);
        demos.put("Validated field", this::formDemo);
        demos.put("Progress overlay", this::progressDemo);
        demos.put("Async search", this::asyncSearchDemo);
        demos.put("Dialogs", () -> dialogDemo(stage));
        demos.put("Keyboard shortcuts", this::shortcutsDemo);
        demos.put("Tag input", this::tagDemo);
        demos.put("Wizard", this::wizardDemo);
        demos.put("Autosave", this::autosaveDemo);
        demos.put("Paginated table", this::paginatedTableDemo);
        demos.put("Validated form", ValidatedFormDemo::new);
        demos.put("Command palette", CommandPaletteDemo::new);
        demos.put("Theme switcher", ThemeSwitcherDemo::new);

        TextField filter = new TextField();
        filter.setPromptText("Search demos…");
        filter.setAccessibleText("Filter demos");
        ListView<String> demoList = new ListView<>();
        ObservableList<String> visibleDemos = FXCollections.observableArrayList(demos.keySet());
        demoList.setItems(visibleDemos);
        demoList.setPrefWidth(220);
        Label heading = new Label("Choose a demo from the list");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        StackPane preview = new StackPane(new Label("Select a demo to explore it."));
        VBox detail = new VBox(12, heading, preview);
        detail.setPadding(new Insets(24));
        VBox.setVgrow(preview, Priority.ALWAYS);
        BorderPane root = new BorderPane(detail);
        VBox sidebar = new VBox(10, filter, demoList);
        sidebar.setPadding(new Insets(12));
        sidebar.setPrefWidth(245);
        VBox.setVgrow(demoList, Priority.ALWAYS);
        root.setLeft(sidebar);
        root.setStyle("-fx-background-color: -fx-control-inner-background;");

        filter.textProperty().addListener((obs, oldText, query) -> {
            String selected = demoList.getSelectionModel().getSelectedItem();
            visibleDemos.setAll(demos.keySet().stream()
                    .map(name -> Map.entry(name, fuzzyScore(name, query)))
                    .filter(entry -> entry.getValue() >= 0)
                    .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                    .map(Map.Entry::getKey).toList());
            if (selected != null && visibleDemos.contains(selected)) demoList.getSelectionModel().select(selected);
            else if (selected != null) {
                heading.setText("Choose a demo from the list");
                preview.getChildren().setAll(new Label("Select a demo to explore it."));
            }
        });
        demoList.getSelectionModel().selectedItemProperty().addListener((obs, previous, selected) -> {
            if (shortcutRegistration != null) {
                try { shortcutRegistration.close(); } catch (Exception ignored) { }
                shortcutRegistration = null;
            }
            if (selected == null) return;
            heading.setText(selected);
            preview.getChildren().setAll(demos.get(selected).get());
            if (selected.equals("Keyboard shortcuts")) {
                try {
                    shortcutRegistration = shortcutRegistry.register(
                            new KeyCodeCombination(KeyCode.K, KeyCombination.SHORTCUT_DOWN),
                            () -> shortcutStatus.setText("Shortcut fired!"));
                } catch (Exception e) { throw new IllegalStateException(e); }
            }
        });
        stage.setTitle("JavaFX Reusable Components — Demo Gallery");
        Scene scene = new Scene(root, 900, 600);
        stage.setScene(scene);
        shortcutRegistry = new ShortcutRegistry(scene);
        disposables.add(shortcutRegistry);
        stage.show();
    }

    /** Returns -1 for no subsequence match; higher scores favor prefixes and contiguous matches. */
    private int fuzzyScore(String candidate, String query) {
        String name = candidate.toLowerCase(java.util.Locale.ROOT);
        String needle = query == null ? "" : query.toLowerCase(java.util.Locale.ROOT).trim();
        if (needle.isEmpty()) return 0;
        int cursor = 0, score = 0, previous = -2;
        for (int i = 0; i < needle.length(); i++) {
            char wanted = needle.charAt(i);
            int found = name.indexOf(wanted, cursor);
            if (found < 0) return -1;
            score += 10 - Math.min(found - cursor, 9);
            if (found == previous + 1) score += 8;
            if (found == 0 || name.charAt(found - 1) == ' ') score += 6;
            previous = found;
            cursor = found + 1;
        }
        if (name.startsWith(needle)) score += 100;
        return score;
    }

    private VBox page(String description, javafx.scene.Node demo) {
        Label note = new Label(description);
        note.setWrapText(true);
        VBox box = new VBox(16, note, demo);
        box.setPadding(new Insets(24));
        box.setFillWidth(true);
        return box;
    }

    private javafx.scene.Node searchDemo() {
        SearchField search = new SearchField();
        search.setPromptText("Search the sample items");
        search.setOnSearch(q -> System.out.println("Search callback: " + q));
        disposables.add(search);
        return page("Type to see the debounced callback (printed to stdout).", search);
    }

    private javafx.scene.Node toastDemo() {
        StackPane host = new StackPane();
        host.setMinHeight(250);
        Button show = new Button("Show toast");
        host.getChildren().add(show);
        ToastHost toast = new ToastHost(host);
        show.setOnAction(e -> toast.show("Changes saved", Duration.seconds(3)));
        disposables.add(toast);
        return page("A toast overlays its host and fades away.", host);
    }

    private javafx.scene.Node emptyDemo() {
        EmptyState empty = new EmptyState();
        empty.setTitleText("No projects yet");
        empty.setMessageText("Create a project to get started.");
        empty.setAction("Create project", () -> empty.setTitleText("Project created"));
        return page("Empty state with an optional action.", empty);
    }

    private javafx.scene.Node formDemo() {
        ValidatedTextField field = new ValidatedTextField("Email", value ->
                value.contains("@") ? null : "Enter an email address");
        Button validate = new Button("Validate");
        validate.setOnAction(e -> field.validate());
        return page("Enter any value containing @, then validate.", new VBox(8, field, validate));
    }

    private javafx.scene.Node progressDemo() {
        Label content = new Label("Content behind the loading overlay");
        ProgressOverlay overlay = new ProgressOverlay(content);
        Button toggle = new Button("Show loading");
        toggle.setOnAction(e -> {
            if (overlay.isShowing()) overlay.hide(); else overlay.show("Working…");
            toggle.setText(overlay.isShowing() ? "Hide loading" : "Show loading");
        });
        return page("Toggle a blocking progress layer.", new VBox(8, toggle, overlay));
    }

    private javafx.scene.Node asyncSearchDemo() {
        AsyncSearchPane<String> pane = new AsyncSearchPane<>(query -> {
            try { Thread.sleep(250); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return List.of("JavaFX", "Java", "Reusable components").stream()
                    .filter(item -> item.toLowerCase().contains(query.toLowerCase())).toList();
        }, "Search sample items", list -> new ListCell<>() {
            @Override protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
            }
        });
        pane.setPrefHeight(300);
        disposables.add(pane);
        return page("Runs the sample search on a background thread; try typing quickly.", pane);
    }

    private javafx.scene.Node dialogDemo(Stage stage) {
        DialogService dialogs = new DialogService(stage);
        Button confirm = new Button("Open confirmation");
        confirm.setOnAction(e -> dialogs.confirm("Confirm", "This is a modal confirmation dialog."));
        Button error = new Button("Open error");
        error.setOnAction(e -> dialogs.showError("Example error", "This is a sample error message."));
        return page("Owner-aware JavaFX Alert dialogs.", new HBox(8, confirm, error));
    }

    private javafx.scene.Node shortcutsDemo() {
        shortcutStatus = new Label("Press Ctrl+K (or Command+K) while this window is active.");
        return page("Scene-scoped keyboard shortcut.", new StackPane(shortcutStatus));
    }

    private javafx.scene.Node tagDemo() {
        TagInput tags = new TagInput();
        tags.addAll(List.of("JavaFX", "Reusable UI"));
        return page("Type a tag and press Enter; Backspace removes the last tag.", tags);
    }

    private javafx.scene.Node wizardDemo() {
        Label first = new Label("Step one content");
        Label second = new Label("Review and finish");
        return page("Navigate through the sample two-step flow.", new WizardPane(List.of(
                new WizardPane.Step("Details", first, () -> true),
                new WizardPane.Step("Review", second, () -> true)),
                () -> second.setText("Finished!"), () -> first.setText("Cancelled")));
    }

    private javafx.scene.Node paginatedTableDemo() {
        PaginatedSearchTableDemo table = new PaginatedSearchTableDemo();
        disposables.add(table);
        return table;
    }

    private javafx.scene.Node autosaveDemo() {
        TextArea editor = new TextArea("Edit this text to trigger autosave.");
        Label status = new Label();
        AutoSaveController controller = new AutoSaveController(editor,
                text -> Thread.sleep(300), Duration.millis(700));
        status.textProperty().bind(controller.statusProperty());
        disposables.add(controller);
        return page("Autosaves after a pause (simulated delay; no file is written).", new VBox(8, editor, status));
    }

    @Override public void stop() {
        for (AutoCloseable disposable : disposables) {
            try { disposable.close(); } catch (Exception ignored) { }
        }
    }

    public static void main(String[] args) { launch(args); }
}
