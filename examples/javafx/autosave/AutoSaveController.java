package example.autosave;

import javafx.animation.PauseTransition;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.concurrent.Task;
import javafx.scene.control.TextInputControl;
import javafx.util.Duration;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Debounced asynchronous autosave binding for a TextInputControl. */
public final class AutoSaveController implements AutoCloseable {
    @FunctionalInterface
    public interface Saver { void save(String text) throws Exception; }

    private final TextInputControl editor;
    private final Saver saver;
    private final PauseTransition debounce;
    private final ExecutorService executor = Executors.newSingleThreadExecutor(r -> {
        Thread thread = new Thread(r, "autosave");
        thread.setDaemon(true);
        return thread;
    });
    private final ReadOnlyStringWrapper status = new ReadOnlyStringWrapper(this, "status", "Saved");
    private final javafx.beans.value.ChangeListener<String> textListener = (obs, oldText, newText) -> edited();
    private Task<Void> running;
    private boolean closed;

    public AutoSaveController(TextInputControl editor, Saver saver, Duration delay) {
        this.editor = Objects.requireNonNull(editor);
        this.saver = Objects.requireNonNull(saver);
        this.debounce = new PauseTransition(Objects.requireNonNull(delay));
        if (delay.lessThan(Duration.ZERO)) throw new IllegalArgumentException("delay must be non-negative");
        debounce.setOnFinished(event -> saveCurrentText());
        editor.textProperty().addListener(textListener);
    }

    private void edited() {
        status.set("Unsaved changes");
        debounce.playFromStart();
    }

    private void saveCurrentText() {
        if (closed) return;
        if (running != null && running.isRunning()) {
            // The latest text is saved after the in-flight save completes.
            return;
        }
        String snapshot = editor.getText();
        status.set("Saving…");
        Task<Void> task = new Task<>() {
            @Override protected Void call() throws Exception {
                saver.save(snapshot);
                return null;
            }
        };
        running = task;
        task.setOnSucceeded(event -> {
            if (closed) return;
            status.set("Saved");
            if (!editor.getText().equals(snapshot)) {
                status.set("Unsaved changes");
                debounce.playFromStart();
            }
        });
        task.setOnFailed(event -> {
            if (!closed) status.set("Save failed");
        });
        executor.execute(task);
    }

    public ReadOnlyStringProperty statusProperty() { return status.getReadOnlyProperty(); }
    public String getStatus() { return status.get(); }

    /** Retry the current editor contents immediately. */
    public void retry() {
        if (closed) return;
        debounce.stop();
        if (running == null || !running.isRunning()) saveCurrentText();
    }

    @Override public void close() {
        closed = true;
        debounce.stop();
        editor.textProperty().removeListener(textListener);
        if (running != null) running.cancel();
        executor.shutdownNow();
    }
}
