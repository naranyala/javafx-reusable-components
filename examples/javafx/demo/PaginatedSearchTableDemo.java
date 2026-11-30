package example.demo;

import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/** Searchable, sortable paginated table with asynchronous filtering and stale-result protection. */
public final class PaginatedSearchTableDemo extends BorderPane implements AutoCloseable {
    public record Person(String name, String email, String team) { }
    private final List<Person> people = List.of(
            new Person("Ada Lovelace", "ada@example.com", "Research"),
            new Person("Grace Hopper", "grace@example.com", "Compiler"),
            new Person("Katherine Johnson", "kj@example.com", "Flight"),
            new Person("Edsger Dijkstra", "edsger@example.com", "Algorithms"),
            new Person("Alan Turing", "alan@example.com", "Research"),
            new Person("Barbara Liskov", "barbara@example.com", "Language"),
            new Person("Donald Knuth", "don@example.com", "Algorithms"),
            new Person("Margaret Hamilton", "margaret@example.com", "Flight"));
    private final TableView<Person> table = new TableView<>();
    private final TextField query = new TextField();
    private final Label status = new Label();
    private final Button previous = new Button("Previous");
    private final Button next = new Button("Next");
    private final ExecutorService executor = Executors.newSingleThreadExecutor(r -> { Thread t = new Thread(r, "table-search"); t.setDaemon(true); return t; });
    private final AtomicLong generation = new AtomicLong();
    private final PauseTransition debounce = new PauseTransition(Duration.millis(200));
    private int page;
    private static final int PAGE_SIZE = 4;

    public PaginatedSearchTableDemo() {
        setPadding(new Insets(12));
        query.setPromptText("Filter people…");
        TableColumn<Person, String> name = column("Name", Person::name);
        TableColumn<Person, String> email = column("Email", Person::email);
        TableColumn<Person, String> team = column("Team", Person::team);
        table.getColumns().addAll(name, email, team);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        previous.setOnAction(e -> { page = Math.max(0, page - 1); refresh(); });
        next.setOnAction(e -> { page++; refresh(); });
        HBox footer = new HBox(8, previous, next, status);
        setTop(query);
        setCenter(table);
        setBottom(footer);
        debounce.setOnFinished(e -> refresh());
        query.textProperty().addListener((o, a, b) -> { page = 0; debounce.playFromStart(); });
        refresh();
    }

    private TableColumn<Person, String> column(String title, java.util.function.Function<Person, String> value) {
        TableColumn<Person, String> column = new TableColumn<>(title);
        column.setCellValueFactory(cell -> new javafx.beans.property.ReadOnlyStringWrapper(value.apply(cell.getValue())));
        return column;
    }

    private void refresh() {
        long request = generation.incrementAndGet();
        status.setText("Loading…");
        String term = query.getText().toLowerCase(java.util.Locale.ROOT).trim();
        Task<List<Person>> task = new Task<>() {
            @Override protected List<Person> call() throws Exception {
                Thread.sleep(180); // Simulate an asynchronous repository request.
                return people.stream().filter(p -> (p.name() + " " + p.email() + " " + p.team()).toLowerCase().contains(term)).toList();
            }
        };
        task.setOnSucceeded(e -> {
            if (request != generation.get()) return;
            List<Person> matches = task.getValue();
            int pages = Math.max(1, (matches.size() + PAGE_SIZE - 1) / PAGE_SIZE);
            page = Math.min(page, pages - 1);
            int from = Math.min(page * PAGE_SIZE, matches.size());
            table.setItems(FXCollections.observableArrayList(matches.subList(from, Math.min(from + PAGE_SIZE, matches.size()))));
            status.setText(matches.isEmpty() ? "No matching people" : "Page " + (page + 1) + " of " + pages + " · " + matches.size() + " results");
            previous.setDisable(page == 0);
            next.setDisable(page >= pages - 1);
        });
        task.setOnFailed(e -> { if (request == generation.get()) status.setText("Loading failed: " + task.getException().getMessage()); });
        executor.execute(task);
    }

    @Override public void close() { generation.incrementAndGet(); debounce.stop(); executor.shutdownNow(); }
}
