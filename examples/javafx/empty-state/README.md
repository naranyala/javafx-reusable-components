# EmptyState

A small reusable empty-state composition: title, explanatory message, and optional action.

```java
EmptyState empty = new EmptyState();
empty.setTitleText("No projects");
empty.setMessageText("Create a project to get started.");
empty.setAction("Create project", this::createProject);
```

Add `empty-state.css` to the scene stylesheets. Pass `null` for either action argument to hide the action. Keep the surrounding screen responsible for deciding when the empty state is shown.
