package example.shortcuts;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.KeyCombination;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Scene-scoped shortcut registry. Close the registry when its scene is discarded. */
public final class ShortcutRegistry implements AutoCloseable {
    private final Scene scene;
    private final Map<KeyCombination, Runnable> actions = new LinkedHashMap<>();
    private final EventHandler<KeyEvent> filter = this::handle;

    public ShortcutRegistry(Scene scene) {
        this.scene = Objects.requireNonNull(scene);
        scene.addEventFilter(KeyEvent.KEY_PRESSED, filter);
    }

    /** Registers a shortcut; the returned handle unregisters only this action. */
    public AutoCloseable register(KeyCombination keys, Runnable action) {
        Objects.requireNonNull(keys);
        Objects.requireNonNull(action);
        if (actions.containsKey(keys)) throw new IllegalArgumentException("Shortcut already registered: " + keys);
        actions.put(keys, action);
        return () -> actions.remove(keys, action);
    }

    private void handle(KeyEvent event) {
        for (Map.Entry<KeyCombination, Runnable> entry : actions.entrySet()) {
            if (entry.getKey().match(event)) {
                event.consume();
                entry.getValue().run();
                return;
            }
        }
    }

    @Override public void close() {
        scene.removeEventFilter(KeyEvent.KEY_PRESSED, filter);
        actions.clear();
    }
}
