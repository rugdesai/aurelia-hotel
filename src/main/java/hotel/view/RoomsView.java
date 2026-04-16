package hotel.view;

import hotel.data.HotelDataStore;
import hotel.model.Room;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class RoomsView {

    private final HotelDataStore store = HotelDataStore.getInstance();
    private TableView<Room> table;
    private ObservableList<Room> data;

    public ScrollPane getView() {
        VBox root = new VBox(24);
        root.setPadding(new Insets(32));
        root.setStyle("-fx-background-color: #F5EDD6;");

        root.getChildren().addAll(buildHeader(), buildFilters(), buildTable(), buildAddForm());

        ScrollPane sp = new ScrollPane(root);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: #F5EDD6; -fx-background: #F5EDD6;");
        return sp;
    }

    private VBox buildHeader() {
        VBox v = new VBox(4);
        Label t = new Label("ROOM INVENTORY");
        t.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");
        Label s = new Label("Add, view, and manage all hotel rooms");
        s.setStyle("-fx-font-size: 13px; -fx-text-fill: #888888;");
        v.getChildren().addAll(t, s);
        return v;
    }

    private HBox buildFilters() {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getChildren().addAll(
            filterPill("All",            null,                        "#1A1A1A", "#F5EDD6"),
            filterPill("✅ Available",   Room.Status.AVAILABLE,       "#D4E8B0", "#1A1A1A"),
            filterPill("🔴 Occupied",    Room.Status.OCCUPIED,        "#FFDAC1", "#1A1A1A"),
            filterPill("🔧 Maintenance", Room.Status.MAINTENANCE,     "#F28FAD", "#1A1A1A")
        );
        return row;
    }

    private Button filterPill(String label, Room.Status status, String bg, String fg) {
        Button btn = new Button(label);
        btn.setStyle(StyleManager.pillBtn(bg, fg));
        btn.setOnAction(e -> {
            if (status == null) data.setAll(store.getAllRooms());
            else data.setAll(store.getRoomsByStatus(status));
        });
        return btn;
    }

    @SuppressWarnings("unchecked")
    private TableView<Room> buildTable() {
        table = new TableView<>();
        table.setPrefHeight(300);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Room, Integer> numCol = col("Room #", "roomNumber");
        TableColumn<Room, Room.RoomType> typeCol = col("Type", "type");
        TableColumn<Room, Integer> floorCol = col("Floor", "floor");
        TableColumn<Room, Integer> capCol = col("Capacity", "capacity");

        TableColumn<Room, Double> priceCol = new TableColumn<>("Price/Night");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));
        priceCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(Double v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty || v == null ? null : "₹" + String.format("%.0f", v));
                if (!empty) setStyle("-fx-font-weight: bold; -fx-text-fill: #7B8C4E;");
            }
        });

        TableColumn<Room, Room.Status> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(Room.Status v, boolean empty) {
                super.updateItem(v, empty);
                if (empty || v == null) { setText(null); setStyle(""); return; }
                String color = switch (v) {
                    case AVAILABLE   -> "#7B8C4E";
                    case OCCUPIED    -> "#E86A2E";
                    case MAINTENANCE -> "#C0386A";
                };
                setText(v.toString());
                setStyle("-fx-text-fill: " + color + "; -fx-font-weight: bold;");
            }
        });

        TableColumn<Room, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setMinWidth(180);
        descCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(String v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty ? null : v);
                setStyle("-fx-text-fill: #888888; -fx-font-size: 11px;");
            }
        });

        table.getColumns().addAll(numCol, typeCol, floorCol, capCol, priceCol, statusCol, descCol);
        data = FXCollections.observableArrayList(store.getAllRooms());
        table.setItems(data);
        return table;
    }

    private <T> TableColumn<Room, T> col(String title, String prop) {
        TableColumn<Room, T> c = new TableColumn<>(title);
        c.setCellValueFactory(new PropertyValueFactory<>(prop));
        return c;
    }

    private VBox buildAddForm() {
        VBox form = new VBox(16);
        form.setPadding(new Insets(28));
        form.setStyle(StyleManager.oliveCard());
        form.setMaxWidth(680);

        Label title = new Label("ADD NEW ROOM");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #F5EDD6;");

        GridPane grid = new GridPane();
        grid.setHgap(16); grid.setVgap(12);

        TextField numF   = field("Room Number", "#F5EDD6");
        TextField floorF = field("Floor",       "#F5EDD6");
        TextField capF   = field("Capacity",    "#F5EDD6");
        TextField priceF = field("Price/Night (₹)", "#F5EDD6");

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("STANDARD", "DELUXE", "SUITE", "PENTHOUSE");
        typeBox.setPromptText("Room Type");
        typeBox.setPrefWidth(180);

        grid.add(lbl("Room Number", true), 0, 0); grid.add(numF,   1, 0);
        grid.add(lbl("Type",        true), 2, 0); grid.add(typeBox, 3, 0);
        grid.add(lbl("Floor",       true), 0, 1); grid.add(floorF, 1, 1);
        grid.add(lbl("Capacity",    true), 2, 1); grid.add(capF,   3, 1);
        grid.add(lbl("Price/Night", true), 0, 2); grid.add(priceF, 1, 2);

        Label msg = new Label();
        msg.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");

        Button btn = new Button("＋ Add Room");
        btn.setStyle(StyleManager.yellowBtn());
        btn.setOnAction(e -> {
            try {
                int num    = Integer.parseInt(numF.getText().trim());
                int floor  = Integer.parseInt(floorF.getText().trim());
                int cap    = Integer.parseInt(capF.getText().trim());
                double price = Double.parseDouble(priceF.getText().trim());
                String typeName = typeBox.getValue();
                if (typeName == null) throw new IllegalArgumentException("Select a room type.");
                if (store.getRoomByNumber(num) != null) throw new IllegalArgumentException("Room " + num + " already exists.");

                Room.RoomType type = Room.RoomType.valueOf(typeName);
                Room room = new Room(num, type, price, floor, cap);
                store.addRoom(room);
                data.setAll(store.getAllRooms());

                numF.clear(); floorF.clear(); capF.clear(); priceF.clear();
                typeBox.setValue(null);
                msg.setText("✅ Room " + num + " added successfully!");
                msg.setStyle("-fx-text-fill: #F5C842; -fx-font-size: 12px; -fx-font-weight: bold;");
            } catch (NumberFormatException ex) {
                msg.setText("❌ Invalid number — check your inputs.");
                msg.setStyle("-fx-text-fill: #FFD6D6; -fx-font-size: 12px; -fx-font-weight: bold;");
            } catch (IllegalArgumentException ex) {
                msg.setText("❌ " + ex.getMessage());
                msg.setStyle("-fx-text-fill: #FFD6D6; -fx-font-size: 12px; -fx-font-weight: bold;");
            }
        });

        form.getChildren().addAll(title, grid, btn, msg);
        return form;
    }

    private Label lbl(String text, boolean light) {
        Label l = new Label(text);
        l.setStyle("-fx-font-size: 11px; -fx-font-weight: bold;" +
                   (light ? "-fx-text-fill: rgba(255,255,255,0.75);" : "-fx-text-fill: #888888;"));
        return l;
    }

    private TextField field(String prompt, String bg) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefWidth(160);
        tf.setStyle("-fx-background-color: " + bg + "; -fx-border-color: rgba(255,255,255,0.5);" +
                    "-fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;" +
                    "-fx-text-fill: #1A1A1A; -fx-font-size: 13px; -fx-padding: 9 12;");
        return tf;
    }
}
