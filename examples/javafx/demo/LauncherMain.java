package example.demo;

/** Separate entry point avoids the Java launcher treating DemoLauncher as a modular JavaFX app. */
public final class LauncherMain {
    private LauncherMain() { }
    public static void main(String[] args) { javafx.application.Application.launch(DemoLauncher.class, args); }
}
