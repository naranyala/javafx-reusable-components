package example.asyncsearch;

import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.util.Duration;
import javafx.animation.PauseTransition;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;

/** Search view with debouncing, background work, cancellation, and stale-result protection. */
public final class AsyncSearchPane<T> extends BorderPane implements AutoCloseable {
    private final TextField queryField = new TextField();
    private final ListView<T> results = new ListView<>();
    private final Label status = new Label("Type to search");
    private final ProgressIndicator progress = new ProgressIndicator();
    private final PauseTransition debounce = new PauseTransition(Duration.millis(250));
    private final ExecutorService executor = Executors.newSingleThreadExecutor(r -> {
        Thread thread = new Thread(r, "async-search");
        thread.setDaemon(true);
        return thread;
    });
    private final Function<String, List<T>> search;
    private Task<List<T>> runningTask;
    private long generation;
    private boolean closed;

    public AsyncSearchPane(Function<String, List<T>> search, String prompt,
                           javafx.util.Callback<ListView<T>, ListCell<T>> cellFactory) {
        this.search = Objects.requireNonNull(search);
        getStyleClass().add("async-search-pane");
        queryField.setPromptText(prompt == null ? "Search" : prompt);
        results.setCellFactory(Objects.requireNonNull(cellFactory));
        progress.setMaxSize(20, 20);
        progress.setVisible(false);
        progress.setManaged(false);
        HBox top = new HBox(8, queryField, progress);
        HBox.setHgrow(queryField, Priority.ALWAYS);
        top.setPadding(new Insets(8));
        setTop(top);
        setCenter(results);
        setBottom(status);
        BorderPane.setMargin(status, new Insets(8));

        queryField.textProperty().addListener((obs, oldValue, newValue) -> {
            long request = ++generation;
            if (runningTask != null) runningTask.cancel();
            if (newValue == null || newValue.isBlank()) {
                debounce.stop();
                results.getItems().clear();
                setBusy(false);
                status.setText("Type to search");
            } else {
                debounce.setOnFinished(event -> startSearch(newValue.trim(), request));
                debounce.playFromStart();
            }
        });
    }

    private void startSearch(String query, long request) {
        if (closed || request != generation) return;
        setBusy(true);
        status.setText("Searching…");
        Task<List<T>> task = new Task<>() {
            @Override protected List<T> call() {
                return Objects.requireNonNull(search.apply(query), "search returned null");
            }
        };
        runningTask = task;
        task.setOnSucceeded(event -> {
            if (closed || request != generation) return;
            List<T> values = task.getValue();
            results.getItems().setAll(values);
            status.setText(values.isEmpty() ? "No results" : values.size() + " result(s)");
            setBusy(false);
        });
        task.setOnFailed(event -> {
            if (closed || request != generation) return;
            results.getItems().clear();
            status.setText("Search failed: " + task.getException().getMessage());
            setBusy(false);
        });
        task.setOnCancelled(event -> {
            if (request == generation) setBusy(false);
        });
        executor.execute(task);
    }

    private void setBusy(boolean busy) {
        progress.setVisible(busy);
        progress.setManaged(busy);
        queryField.setAccessibleHelp(busy ? "Searching" : null);
    }

    public TextField queryField() { return queryField; }
    public ListView<T> resultsView() { return results; }

    @Override public void close() {
        closed = true;
        generation++;
        debounce.stop();
        if (runningTask != null) runningTask.cancel();
        executor.shutdownNow();
    }
}
