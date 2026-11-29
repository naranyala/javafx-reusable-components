# ProgressOverlay

Wraps content in a `StackPane` and provides an optional blocking loading layer.

```java
ProgressOverlay page = new ProgressOverlay(content);
page.show("Loading account…");

Task<Account> task = loadAccountTask();
task.setOnSucceeded(event -> {
    render(task.getValue());
    page.hide();
});
task.setOnFailed(event -> page.hide());
executor.execute(task);
```

Add `progress-overlay.css` to the scene. The overlay belongs to the JavaFX Application Thread. Always hide it on success, failure, and cancellation (for example using a shared completion handler). This helper intentionally does not own or cancel the background task.
