import example.demo.CommandPaletteDemo;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

/** Standalone interaction test for the command palette, independent of the demo gallery. */
class CommandPaletteTest {
    @BeforeAll
    static void startToolkit() throws Exception {
        CountDownLatch started = new CountDownLatch(1);
        try {
            Platform.startup(started::countDown);
            assertTrue(started.await(10, TimeUnit.SECONDS), "JavaFX toolkit did not start");
        } catch (IllegalStateException alreadyStarted) {
            // The shared smoke test may have initialized JavaFX first.
        }
    }

    @Test
    void shortcutFiltersRunsCommandAndCloses() throws Exception {
        CountDownLatch done = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Platform.runLater(() -> {
            try {
                CommandPaletteDemo palette = new CommandPaletteDemo();
                new Scene(new StackPane(palette));
                fire(palette, KeyCode.K, true);
                assertTrue(palette.isOpen(), "Ctrl+K should open the palette");

                TextField filter = (TextField) palette.lookup("#command-palette-filter");
                ListView<?> results = (ListView<?>) palette.lookup("#command-palette-results");
                assertNotNull(filter);
                filter.setText("settings");
                assertEquals(1, results.getItems().size());
                assertTrue(results.getItems().getFirst().toString().contains("Open settings"));

                fire(results, KeyCode.ENTER, false);
                assertFalse(palette.isOpen(), "Running a command should close the palette");
                assertEquals("Settings selected", ((Label) palette.lookup("#command-palette-status")).getText());
            } catch (Throwable t) {
                failure.set(t);
            } finally {
                done.countDown();
            }
        });
        assertTrue(done.await(10, TimeUnit.SECONDS), "JavaFX test timed out");
        if (failure.get() != null) throw new AssertionError("Command palette interaction failed", failure.get());
    }

    private static void fire(javafx.scene.Node target, KeyCode code, boolean controlDown) {
        Event.fireEvent(target, new KeyEvent(KeyEvent.KEY_PRESSED, "", "", code,
                false, controlDown, false, false));
    }
}
