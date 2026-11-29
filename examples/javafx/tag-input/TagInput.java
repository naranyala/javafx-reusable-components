package example.taginput;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.AccessibleRole;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.input.KeyCode;

import java.util.Collection;
import java.util.Locale;

/** Tag editor supporting Enter to add and Backspace to remove the final tag. */
public final class TagInput extends VBox {
    private final ObservableList<String> mutableTags = FXCollections.observableArrayList();
    private final ObservableList<String> tags = FXCollections.unmodifiableObservableList(mutableTags);
    private final FlowPane chips = new FlowPane(6, 6);
    private final TextField input = new TextField();

    public TagInput() {
        getStyleClass().add("tag-input");
        chips.getStyleClass().add("tag-input-chips");
        input.setPromptText("Add a tag and press Enter");
        input.setAccessibleText("Add tag");
        input.setOnAction(event -> addFromInput());
        input.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.BACK_SPACE && input.getText().isEmpty() && !mutableTags.isEmpty()) {
                remove(mutableTags.size() - 1);
                event.consume();
            }
        });
        mutableTags.addListener((javafx.collections.ListChangeListener<String>) change -> rebuildChips());
        getChildren().addAll(chips, input);
    }

    public ObservableList<String> getTags() { return tags; }
    public TextField inputField() { return input; }

    public boolean add(String rawTag) {
        if (rawTag == null) return false;
        String tag = rawTag.trim();
        if (tag.isEmpty() || containsIgnoreCase(tag)) return false;
        mutableTags.add(tag);
        return true;
    }

    public void addAll(Collection<String> values) {
        values.forEach(this::add);
    }

    public boolean remove(String tag) {
        if (tag == null) return false;
        return mutableTags.removeIf(existing -> existing.equalsIgnoreCase(tag));
    }

    private void remove(int index) { mutableTags.remove(index); }

    private boolean containsIgnoreCase(String value) {
        return mutableTags.stream().anyMatch(tag -> tag.toLowerCase(Locale.ROOT).equals(value.toLowerCase(Locale.ROOT)));
    }

    private void addFromInput() {
        if (add(input.getText())) input.clear();
    }

    private void rebuildChips() {
        chips.getChildren().clear();
        for (String tag : mutableTags) {
            HBox chip = new HBox(4);
            chip.getStyleClass().add("tag-chip");
            chip.setAlignment(Pos.CENTER);
            javafx.scene.control.Label text = new javafx.scene.control.Label(tag);
            Button remove = new Button("×");
            remove.getStyleClass().add("tag-chip-remove");
            remove.setAccessibleRole(AccessibleRole.BUTTON);
            remove.setAccessibleText("Remove tag " + tag);
            remove.setOnAction(event -> remove(tag));
            chip.getChildren().addAll(text, remove);
            chips.getChildren().add(chip);
        }
    }
}
