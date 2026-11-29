# TagInput

A lightweight tag editor. Press Enter to add a non-empty unique tag; Backspace in an empty input removes the last tag. Tags compare case-insensitively for uniqueness, while preserving their entered spelling.

```java
TagInput tags = new TagInput();
tags.addAll(List.of("java", "JavaFX"));
ObservableList<String> selectedTags = tags.getTags(); // observable, read-only view
```

Add `tag-input.css` to the scene. Mutate tags through `add`, `addAll`, and `remove`; the returned observable list cannot be modified by consumers. This simple composition rebuilds chip nodes when the collection changes and is intended for modest tag counts. A production version should define focus traversal and screen-reader announcements for add/remove operations.
