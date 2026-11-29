# AutoSaveController

Debounces edits in a `TextInputControl` and writes text asynchronously through an injected `Saver`. The status property reports `Saved`, `Unsaved changes`, `Saving…`, or `Save failed`.

```java
AutoSaveController autosave = new AutoSaveController(
    editor, text -> documentRepository.save(text), Duration.millis(700));
statusLabel.textProperty().bind(autosave.statusProperty());

// On a save failure, offer an explicit retry:
retryButton.setOnAction(event -> autosave.retry());
```

Create and use this controller on the JavaFX Application Thread. The saver runs on a dedicated daemon thread and must not touch JavaFX scene graph objects. Call `close()` when the editor is permanently disposed. Saves are serialized; edits made during an in-flight save schedule another save afterward. This sample doesn't persist a baseline/dirty flag across application restarts, resolve concurrent external edits, or automatically retry failures.
