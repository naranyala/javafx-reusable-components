# SearchField example

A JavaFX 17+ composite control with editable text, a clear button, and a debounced callback. It uses only JavaFX; no FXML or third-party dependencies.

```java
SearchField search = new SearchField();
search.setPromptText("Search products");
search.setDelayMillis(300);
search.setOnSearch(query -> results.setAll(repository.search(query)));

search.textProperty().bindBidirectional(viewModel.queryProperty());
```

Add the stylesheet to the scene (adjust the resource path/package as needed):

```java
scene.getStylesheets().add(
    getClass().getResource("search-field.css").toExternalForm());
```

`setOnSearch` is invoked on the JavaFX Application Thread. Keep expensive work off that thread (for example, run the repository query in a `Task`, then update controls in its success handler). Call `search.close()` when the component is permanently discarded to stop a pending debounce timer.

Compile with JavaFX controls on the module path, or from a JavaFX-enabled IDE. Example modular dependency: `requires javafx.controls;`.
