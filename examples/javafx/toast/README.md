# ToastHost example

A small notification helper that overlays a message on a `StackPane`. A new message replaces the current one; `close()` cancels timers/animations and removes it.

```java
StackPane root = new StackPane(content);
ToastHost toasts = new ToastHost(root);

Button save = new Button("Save");
save.setOnAction(event -> {
    saveDocument();
    toasts.show("Changes saved", Duration.seconds(3));
});
```

Import `javafx.util.Duration`, add `toast.css` to the scene stylesheet list, and ensure calls to `show`/`close` happen on the JavaFX Application Thread. Close the host when the owning view is permanently disposed. This minimal version replaces rather than queues notifications and is intended for a single toast overlay.
