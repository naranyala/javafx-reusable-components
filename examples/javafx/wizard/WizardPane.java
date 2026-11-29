package example.wizard;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Objects;

/** Small step-based wizard that keeps step nodes alive while navigating. */
public final class WizardPane extends BorderPane {
    public record Step(String title, Node content, java.util.function.BooleanSupplier canContinue) {
        public Step {
            Objects.requireNonNull(title);
            Objects.requireNonNull(content);
            Objects.requireNonNull(canContinue);
        }
    }

    private final List<Step> steps;
    private final Label heading = new Label();
    private final Label progress = new Label();
    private final StackPane content = new StackPane();
    private final Button back = new Button("Back");
    private final Button next = new Button("Next");
    private final Button cancel = new Button("Cancel");
    private final Runnable onFinish;
    private final Runnable onCancel;
    private int index;

    public WizardPane(List<Step> steps, Runnable onFinish, Runnable onCancel) {
        if (steps == null || steps.isEmpty()) throw new IllegalArgumentException("Wizard needs at least one step");
        this.steps = List.copyOf(steps);
        this.onFinish = Objects.requireNonNull(onFinish);
        this.onCancel = Objects.requireNonNull(onCancel);
        getStyleClass().add("wizard-pane");
        VBox header = new VBox(4, heading, progress);
        header.setPadding(new Insets(12));
        content.setPadding(new Insets(12));
        HBox buttons = new HBox(8, cancel, back, next);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        buttons.setPadding(new Insets(12));
        setTop(header);
        setCenter(content);
        setBottom(buttons);
        back.setOnAction(event -> showStep(index - 1));
        next.setOnAction(event -> {
            if (!this.steps.get(index).canContinue().getAsBoolean()) return;
            if (index == this.steps.size() - 1) this.onFinish.run();
            else showStep(index + 1);
        });
        cancel.setOnAction(event -> this.onCancel.run());
        showStep(0);
    }

    private void showStep(int newIndex) {
        index = newIndex;
        Step step = steps.get(index);
        heading.setText(step.title());
        progress.setText("Step " + (index + 1) + " of " + steps.size());
        content.getChildren().setAll(step.content());
        back.setDisable(index == 0);
        next.setText(index == steps.size() - 1 ? "Finish" : "Next");
    }

    public int getCurrentStep() { return index; }
}
