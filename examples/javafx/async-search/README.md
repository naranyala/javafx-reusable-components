# AsyncSearchPane

A generic search view that debounces input and runs the supplied search function on a daemon worker thread. It cancels prior tasks and uses a request generation to prevent obsolete results replacing newer ones.

```java
AsyncSearchPane<Product> pane = new AsyncSearchPane<>(
    repository::search,
    "Search products",
    view -> new ListCell<>() {
        @Override protected void updateItem(Product item, boolean empty) {
            super.updateItem(item, empty);
            setText(empty || item == null ? null : item.name());
        }
    });
```

Add `async-search.css` if desired. `repository.search` executes off the JavaFX Application Thread and must be safe to call from a worker. Call `pane.close()` when the owning view is permanently discarded. Cancellation is cooperative; ensure repository operations honor interruption or have their own timeouts. This sample intentionally exposes its query field and list view for simple integration; larger apps should expose properties/callbacks instead.
