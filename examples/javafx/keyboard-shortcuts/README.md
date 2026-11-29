# ShortcutRegistry

A scene-scoped keyboard shortcut registry with duplicate detection and unregisterable registrations.

```java
ShortcutRegistry shortcuts = new ShortcutRegistry(scene);
AutoCloseable saveShortcut = shortcuts.register(
    new KeyCodeCombination(KeyCode.S, KeyCombination.SHORTCUT_DOWN), this::save);

// When this action/view is removed:
saveShortcut.close();
// When the scene is permanently discarded:
shortcuts.close();
```

Register and close on the JavaFX Application Thread. `SHORTCUT_DOWN` maps to the platform's usual modifier (Control or Command). Matching key events are consumed. This simple implementation doesn't model focus scopes, disabled commands, or help text; add those policies explicitly for application-wide shortcut systems.
