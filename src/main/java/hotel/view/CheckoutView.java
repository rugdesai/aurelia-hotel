package hotel.view;

import hotel.data.HotelDataStore;
import hotel.model.Booking;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CheckoutView {

    private final HotelDataStore store = HotelDataStore.getInstance();
    private ObservableList<Booking> data;
    private TableView<Booking> table;

    public ScrollPane getView() {
        VBox root = new VBox(24);
        root.setPadding(new Insets(32));
        root.setStyle("-fx-background-color: #F5EDD6;");

        root.getChildren().addAll(buildHeader(), buildQuickCheckout(), buildActiveTable());

        ScrollPane sp = new ScrollPane(root);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: #F5EDD6; -fx-background: #F5EDD6;");
        return sp;
    }

    private VBox buildHeader() {
        VBox v = new VBox(4);
        Label t = new Label("CHECKOUT");
        t.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");
        Label s = new Label("Process guest checkouts and free up rooms");
        s.setStyle("-fx-font-size: 13px; -fx-text-fill: #888888;");
        v.getChildren().addAll(t, s);
        return v;
    }

    private VBox buildQuickCheckout() {
        VBox card = new VBox(16);
        card.setPadding(new Insets(28));
        card.setStyle(StyleManager.pinkCard());
        card.setMaxWidth(560);

        Label title = new Label("QUICK CHECKOUT");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        HBox row = new HBox(12);
        row.setAlignment(Pos.CENTER_LEFT);

        TextField idField = new TextField();
        idField.setPromptText("Enter Booking ID  e.g. 1001");
        idField.setPrefWidth(220);

        Button btn = new Button("Checkout →");
        btn.setStyle(StyleManager.primaryBtn());

        Label msg = new Label();
        msg.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");

        btn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                boolean ok = store.checkoutBooking(id);
                if (ok) {
                    data.setAll(store.getActiveBookings());
                    msg.setText("✅ Booking #" + id + " checked out. Room is now available!");
                    msg.setStyle("-fx-text-fill: #1A6A3A; -fx-font-size: 12px; -fx-font-weight: bold;");
                    idField.clear();
                } else {
                    msg.setText("❌ Booking #" + id + " not found or already checked out.");
                    msg.setStyle("-fx-text-fill: #8B3A0F; -fx-font-size: 12px; -fx-font-weight: bold;");
                }
            } catch (NumberFormatException ex) {
                msg.setText("❌ Please enter a valid numeric Booking ID.");
                msg.setStyle("-fx-text-fill: #8B3A0F; -fx-font-size: 12px; -fx-font-weight: bold;");
            }
        });

        row.getChildren().addAll(idField, btn);
        card.getChildren().addAll(title, row, msg);
        return card;
    }

    @SuppressWarnings("unchecked")
    private VBox buildActiveTable() {
        VBox section = new VBox(14);

        Label title = new Label("ACTIVE BOOKINGS");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        table = new TableView<>();
        table.setPrefHeight(420);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Booking, Integer> idCol = new TableColumn<>("Booking ID");
        idCol.setCellValueFactory(cd -> new javafx.beans.property.SimpleIntegerProperty(cd.getValue().getBookingId()).asObject());
        idCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(Integer v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty || v == null ? null : "#" + v);
                if (!empty) setStyle("-fx-font-weight: bold; -fx-text-fill: #7B8C4E;");
            }
        });

        TableColumn<Booking, String> guestCol = new TableColumn<>("Guest");
        guestCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(String v, boolean empty) {
                super.updateItem(v, empty);
                Booking b = getTableRow() != null ? getTableRow().getItem() : null;
                setText(empty || b == null ? null : b.getGuest().getName());
            }
        });

        TableColumn<Booking, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(String v, boolean empty) {
                super.updateItem(v, empty);
                Booking b = getTableRow() != null ? getTableRow().getItem() : null;
                setText(empty || b == null ? null : b.getGuest().getPhone());
            }
        });

        TableColumn<Booking, String> roomCol = new TableColumn<>("Room");
        roomCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(String v, boolean empty) {
                super.updateItem(v, empty);
                Booking b = getTableRow() != null ? getTableRow().getItem() : null;
                setText(empty || b == null ? null : "Room " + b.getRoom().getRoomNumber() + " (" + b.getRoom().getType() + ")");
            }
        });

        TableColumn<Booking, String> stayCol = new TableColumn<>("Stay");
        stayCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(String v, boolean empty) {
                super.updateItem(v, empty);
                Booking b = getTableRow() != null ? getTableRow().getItem() : null;
                setText(empty || b == null ? null : b.getCheckIn() + " → " + b.getCheckOut());
            }
        });

        TableColumn<Booking, String> billCol = new TableColumn<>("Bill");
        billCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(String v, boolean empty) {
                super.updateItem(v, empty);
                Booking b = getTableRow() != null ? getTableRow().getItem() : null;
                if (empty || b == null) { setText(null); return; }
                setText("₹" + String.format("%.0f", b.getTotalAmount()));
                setStyle("-fx-font-weight: bold; -fx-text-fill: #1A1A1A;");
            }
        });

        TableColumn<Booking, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(c -> new TableCell<>() {
            private final Button btn = new Button("Checkout →");
            {
                btn.setStyle(StyleManager.orangeBtn());
                btn.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    store.checkoutBooking(b.getBookingId());
                    data.setAll(store.getActiveBookings());
                });
            }
            protected void updateItem(Void v, boolean empty) {
                super.updateItem(v, empty);
                setGraphic(empty ? null : btn);
            }
        });

        table.getColumns().addAll(idCol, guestCol, phoneCol, roomCol, stayCol, billCol, actionCol);
        data = FXCollections.observableArrayList(store.getActiveBookings());
        table.setItems(data);

        section.getChildren().addAll(title, table);
        return section;
    }
}
