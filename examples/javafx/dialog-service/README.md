# DialogService

A small wrapper around standard `Alert` dialogs that consistently assigns an owner and returns a boolean for confirmation.

```java
DialogService dialogs = new DialogService(stage);
if (dialogs.confirm("Delete item", "This cannot be undone.")) {
    deleteSelectedItem();
}

try {
    save();
} catch (IOException ex) {
    dialogs.showError("Save failed", ex.getMessage());
}
```

Call from the JavaFX Application Thread. This minimal wrapper is synchronous/modal by design and does not hide JavaFX's `showAndWait` behavior. For unit tests or larger applications, inject a dialog interface and provide a fake implementation rather than constructing this concrete service in view-model logic.
