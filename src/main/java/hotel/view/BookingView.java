package hotel.view;

import hotel.data.HotelDataStore;
import hotel.model.*;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookingView {

    private final HotelDataStore store = HotelDataStore.getInstance();
    private ObservableList<Booking> data;

    public ScrollPane getView() {
        VBox root = new VBox(24);
        root.setPadding(new Insets(32));
        root.setStyle("-fx-background-color: #F5EDD6;");

        root.getChildren().addAll(buildHeader(), buildTwoCol());

        ScrollPane sp = new ScrollPane(root);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: #F5EDD6; -fx-background: #F5EDD6;");
        return sp;
    }

    private VBox buildHeader() {
        VBox v = new VBox(4);
        Label t = new Label("NEW RESERVATION");
        t.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");
        Label s = new Label("Create bookings and manage reservations");
        s.setStyle("-fx-font-size: 13px; -fx-text-fill: #888888;");
        v.getChildren().addAll(t, s);
        return v;
    }

    private HBox buildTwoCol() {
        HBox row = new HBox(24);

        VBox formCard = buildForm();
        HBox.setHgrow(formCard, Priority.ALWAYS);

        VBox tableSection = buildTableSection();
        HBox.setHgrow(tableSection, Priority.ALWAYS);

        row.getChildren().addAll(formCard, tableSection);
        return row;
    }

    private VBox buildForm() {
        VBox form = new VBox(14);
        form.setPadding(new Insets(28));
        form.setStyle(StyleManager.card());
        form.setMaxWidth(440);

        Label title = new Label("GUEST DETAILS");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        TextField nameF  = field("Full Name");
        TextField emailF = field("Email");
        TextField phoneF = field("Phone");
        TextField idF    = field("ID Proof (Aadhar / Passport)");

        ComboBox<String> roomBox = new ComboBox<>();
        roomBox.setPromptText("Select available room");
        roomBox.setMaxWidth(Double.MAX_VALUE);
        refreshRoomBox(roomBox);

        DatePicker ciPicker  = new DatePicker(LocalDate.now());
        DatePicker coPicker  = new DatePicker(LocalDate.now().plusDays(1));

        Label priceLabel = new Label();
        priceLabel.setStyle("-fx-background-color: #F5C842; -fx-background-radius: 10;" +
                             "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 10;" +
                             "-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10 14; -fx-text-fill: #1A1A1A;");
        priceLabel.setVisible(false);

        Runnable updatePreview = () -> {
            String sel = roomBox.getValue();
            LocalDate ci = ciPicker.getValue();
            LocalDate co = coPicker.getValue();
            if (sel == null || ci == null || co == null || !co.isAfter(ci)) {
                priceLabel.setVisible(false); return;
            }
            int num = Integer.parseInt(sel.split(" ")[1]);
            Room r = store.getRoomByNumber(num);
            if (r == null) { priceLabel.setVisible(false); return; }
            long nights = ChronoUnit.DAYS.between(ci, co);
            double total = nights * r.getPricePerNight();
            priceLabel.setText(String.format("✦ %d night%s × ₹%.0f = ₹%.0f",
                nights, nights > 1 ? "s" : "", r.getPricePerNight(), total));
            priceLabel.setVisible(true);
        };

        roomBox.setOnAction(e -> updatePreview.run());
        ciPicker.setOnAction(e -> updatePreview.run());
        coPicker.setOnAction(e -> updatePreview.run());

        Label msg = new Label();
        msg.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");

        Button btn = new Button("Confirm Reservation ✦");
        btn.setStyle(StyleManager.primaryBtn());
        btn.setMaxWidth(Double.MAX_VALUE);

        btn.setOnAction(e -> {
            try {
                String name  = nameF.getText().trim();
                String email = emailF.getText().trim();
                String phone = phoneF.getText().trim();
                String idp   = idF.getText().trim();
                String sel   = roomBox.getValue();
                LocalDate ci = ciPicker.getValue();
                LocalDate co = coPicker.getValue();

                if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || idp.isEmpty())
                    throw new IllegalArgumentException("All guest fields are required.");
                if (sel == null) throw new IllegalArgumentException("Please select a room.");
                if (ci == null || co == null || !co.isAfter(ci))
                    throw new IllegalArgumentException("Check-out must be after check-in.");

                int roomNum = Integer.parseInt(sel.split(" ")[1]);
                Room room = store.getRoomByNumber(roomNum);

                Guest guest = new Guest(name, email, phone, idp);
                Booking booking = new Booking(guest, room, ci, co);
                store.addBooking(booking);
                data.setAll(store.getAllBookings());
                refreshRoomBox(roomBox);

                nameF.clear(); emailF.clear(); phoneF.clear(); idF.clear();
                roomBox.setValue(null); priceLabel.setVisible(false);
                ciPicker.setValue(LocalDate.now());
                coPicker.setValue(LocalDate.now().plusDays(1));

                msg.setText("✅ Booking #" + booking.getBookingId() + " confirmed!");
                msg.setStyle("-fx-text-fill: #7B8C4E; -fx-font-size: 12px; -fx-font-weight: bold;");
            } catch (IllegalArgumentException ex) {
                msg.setText("❌ " + ex.getMessage());
                msg.setStyle("-fx-text-fill: #E86A2E; -fx-font-size: 12px; -fx-font-weight: bold;");
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(14); grid.setVgap(10);
        grid.add(lbl("Name"),     0, 0); grid.add(nameF,  1, 0);
        grid.add(lbl("Email"),    0, 1); grid.add(emailF, 1, 1);
        grid.add(lbl("Phone"),    0, 2); grid.add(phoneF, 1, 2);
        grid.add(lbl("ID Proof"), 0, 3); grid.add(idF,    1, 3);
        grid.add(lbl("Room"),     0, 4); grid.add(roomBox, 1, 4);
        grid.add(lbl("Check In"), 0, 5); grid.add(ciPicker, 1, 5);
        grid.add(lbl("Check Out"),0, 6); grid.add(coPicker, 1, 6);
        ColumnConstraints c1 = new ColumnConstraints(80);
        ColumnConstraints c2 = new ColumnConstraints(); c2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(c1, c2);

        form.getChildren().addAll(title, grid, priceLabel, btn, msg);
        return form;
    }

    private void refreshRoomBox(ComboBox<String> box) {
        box.getItems().setAll(
            store.getAvailableRooms().stream()
                .map(r -> "Room " + r.getRoomNumber() + " — " + r.getType() + " — ₹" + String.format("%.0f", r.getPricePerNight()) + "/night")
                .toList()
        );
    }

    @SuppressWarnings("unchecked")
    private VBox buildTableSection() {
        VBox section = new VBox(14);

        Label title = new Label("RECENT BOOKINGS");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        TableView<Booking> table = new TableView<>();
        table.setPrefHeight(400);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Booking, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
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

        TableColumn<Booking, String> roomCol = new TableColumn<>("Room");
        roomCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(String v, boolean empty) {
                super.updateItem(v, empty);
                Booking b = getTableRow() != null ? getTableRow().getItem() : null;
                setText(empty || b == null ? null : "Room " + b.getRoom().getRoomNumber());
            }
        });

        TableColumn<Booking, Long> nightsCol = new TableColumn<>("Nights");
        nightsCol.setCellValueFactory(new PropertyValueFactory<>("nights"));

        TableColumn<Booking, Double> amtCol = new TableColumn<>("Total");
        amtCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(Double v, boolean empty) {
                super.updateItem(v, empty);
                Booking b = getTableRow() != null ? getTableRow().getItem() : null;
                if (empty || b == null) { setText(null); return; }
                setText("₹" + String.format("%.0f", b.getTotalAmount()));
                setStyle("-fx-font-weight: bold; -fx-text-fill: #1A1A1A;");
            }
        });

        TableColumn<Booking, Booking.BookingStatus> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(Booking.BookingStatus v, boolean empty) {
                super.updateItem(v, empty);
                if (empty || v == null) { setText(null); return; }
                String color = v == Booking.BookingStatus.CONFIRMED ? "#7B8C4E" : "#888888";
                setText(v == Booking.BookingStatus.CONFIRMED ? "Active" : "Done");
                setStyle("-fx-text-fill: " + color + "; -fx-font-weight: bold;");
            }
        });

        table.getColumns().addAll(idCol, guestCol, roomCol, nightsCol, amtCol, statusCol);
        data = FXCollections.observableArrayList(store.getAllBookings());
        table.setItems(data);

        section.getChildren().addAll(title, table);
        return section;
    }

    private Label lbl(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #888888;");
        return l;
    }

    private TextField field(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        return tf;
    }
}
