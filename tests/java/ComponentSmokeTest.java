import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import example.asyncsearch.AsyncSearchPane;
import example.autosave.AutoSaveController;
import example.empty.EmptyState;
import example.form.ValidatedTextField;
import example.progress.ProgressOverlay;
import example.search.SearchField;
import example.shortcuts.ShortcutRegistry;
import example.taginput.TagInput;
import example.toast.ToastHost;
import example.wizard.WizardPane;
import example.demo.CommandPaletteDemo;
import example.demo.PaginatedSearchTableDemo;
import example.demo.ThemeSwitcherDemo;
import example.demo.ValidatedFormDemo;

import static org.junit.jupiter.api.Assertions.*;

class ComponentSmokeTest {
    @BeforeAll
    static void startJavaFx() throws Exception {
        CountDownLatch started = new CountDownLatch(1);
        try {
            Platform.startup(started::countDown);
            assertTrue(started.await(10, TimeUnit.SECONDS), "JavaFX toolkit did not start");
        } catch (IllegalStateException alreadyStarted) {
            // Another GUI test initialized the shared JavaFX toolkit first.
        }
    }

    private static <T> T onFxThread(java.util.concurrent.Callable<T> action) throws Exception {
        if (Platform.isFxApplicationThread()) return action.call();
        AtomicReference<T> result = new AtomicReference<>();
        AtomicReference<Throwable> failure = new AtomicReference<>();
        CountDownLatch done = new CountDownLatch(1);
        Platform.runLater(() -> {
            try { result.set(action.call()); }
            catch (Throwable t) { failure.set(t); }
            finally { done.countDown(); }
        });
        assertTrue(done.await(10, TimeUnit.SECONDS), "JavaFX action timed out");
        if (failure.get() != null) throw new AssertionError("JavaFX action failed", failure.get());
        return result.get();
    }

    @Test
    void componentsConstructAndCoreStateWorksOnFxThread() throws Exception {
        onFxThread(() -> {
            EmptyState empty = new EmptyState();
            empty.setTitleText("Nothing here");
            assertEquals("Nothing here", empty.getTitleText());

            ValidatedTextField field = new ValidatedTextField("Name", value -> value.isBlank() ? "Required" : null);
            field.setText(" ");
            assertFalse(field.validate());
            field.setText("Ada");
            assertTrue(field.validate());

            SearchField search = new SearchField();
            search.setText("query");
            assertEquals("query", search.getText());
            search.close();

            TagInput tags = new TagInput();
            assertTrue(tags.add("JavaFX"));
            assertFalse(tags.add("javafx"));
            assertEquals(List.of("JavaFX"), List.copyOf(tags.getTags()));

            ProgressOverlay overlay = new ProgressOverlay(new Label("content"));
            overlay.show("Loading");
            assertTrue(overlay.isShowing());
            overlay.hide();

            StackPane host = new StackPane();
            ToastHost toast = new ToastHost(host);
            toast.show("Saved", Duration.millis(10));
            toast.close();

            WizardPane wizard = new WizardPane(List.of(
                    new WizardPane.Step("One", new Label("step"), () -> true)), () -> {}, () -> {});
            assertEquals(0, wizard.getCurrentStep());

            AsyncSearchPane<String> async = new AsyncSearchPane<>(q -> List.of(q), "Search",
                    ignored -> new javafx.scene.control.ListCell<>());
            assertNotNull(async.queryField());
            async.close();

            TextField editor = new TextField();
            AutoSaveController autosave = new AutoSaveController(editor, ignored -> {}, Duration.hours(1));
            autosave.close();

            Scene scene = new Scene(new StackPane());
            ShortcutRegistry shortcuts = new ShortcutRegistry(scene);
            AutoCloseable registration = shortcuts.register(
                    new KeyCodeCombination(KeyCode.S, KeyCombination.SHORTCUT_DOWN), () -> {});
            registration.close();
            shortcuts.close();

            assertNotNull(new ValidatedFormDemo());
            assertNotNull(new CommandPaletteDemo());
            PaginatedSearchTableDemo table = new PaginatedSearchTableDemo();
            assertNotNull(table);
            table.close();
            ThemeSwitcherDemo theme = new ThemeSwitcherDemo();
            Scene themeScene = new Scene(theme);
            assertFalse(themeScene.getStylesheets().isEmpty());
            return null;
        });
    }
}
