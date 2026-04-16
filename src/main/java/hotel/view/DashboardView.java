package hotel.view;

import hotel.data.HotelDataStore;
import hotel.model.Room;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;

public class DashboardView {

    private final HotelDataStore store = HotelDataStore.getInstance();

    public ScrollPane getView() {
        VBox root = new VBox(28);
        root.setPadding(new Insets(32));
        root.setStyle("-fx-background-color: #F5EDD6;");

        root.getChildren().addAll(
            buildHero(),
            buildStats(),
            buildRoomGrid()
        );

        ScrollPane sp = new ScrollPane(root);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: #F5EDD6; -fx-background: #F5EDD6;");
        return sp;
    }

    // ── Hero ──────────────────────────────────────────────────────────────────
    private HBox buildHero() {
        HBox hero = new HBox();
        hero.setMinHeight(260);
        hero.setStyle("-fx-background-color: #7B8C4E; -fx-background-radius: 18;" +
                      "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 18;");

        // Left
        VBox left = new VBox(14);
        left.setPadding(new Insets(40, 32, 40, 36));
        left.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(left, Priority.ALWAYS);

        Label star = new Label("✦");
        star.setStyle("-fx-font-size: 28px; -fx-text-fill: #F5C842;");

        Label title = new Label("MANAGE\nYOUR\nHOTEL");
        title.setStyle("-fx-font-size: 38px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A; -fx-line-spacing: 2;");

        Label sub = new Label("All rooms, bookings & checkouts\nin one beautiful place.");
        sub.setStyle("-fx-font-size: 13px; -fx-text-fill: #1A1A1A; -fx-opacity: 0.7;");

        left.getChildren().addAll(star, title, sub);

        // Right — room preview mini-cards
        FlowPane right = new FlowPane(12, 12);
        right.setPadding(new Insets(32));
        right.setAlignment(Pos.CENTER);
        right.setPrefWidth(280);
        right.setStyle("-fx-background-color: #F28FAD; -fx-background-radius: 0 16 16 0;" +
                       "-fx-border-color: transparent transparent transparent #1A1A1A; -fx-border-width: 2;");

        for (Room r : store.getAllRooms().subList(0, Math.min(4, store.getAllRooms().size()))) {
            right.getChildren().add(miniRoomCard(r));
        }

        hero.getChildren().addAll(left, right);
        return hero;
    }

    private VBox miniRoomCard(Room r) {
        VBox card = new VBox(4);
        card.setPadding(new Insets(12));
        card.setPrefWidth(110);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: #F5EDD6; -fx-background-radius: 12;" +
                      "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 12;");

        String emoji = switch (r.getType()) {
            case STANDARD  -> "🛏";
            case DELUXE    -> "🌟";
            case SUITE     -> "🛁";
            case PENTHOUSE -> "👑";
        };

        Label ic   = new Label(emoji);  ic.setStyle("-fx-font-size: 22px;");
        Label lbl  = new Label(r.getType().toString());
        lbl.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: #888888;");
        Label price = new Label("₹" + String.format("%.0f", r.getPricePerNight()));
        price.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #7B8C4E;");

        card.getChildren().addAll(ic, lbl, price);
        return card;
    }

    // ── Stats ─────────────────────────────────────────────────────────────────
    private HBox buildStats() {
        HBox row = new HBox(12);
        row.setAlignment(Pos.CENTER_LEFT);

        Object[][] stats = {
            {"🏨", store.getAllRooms().size(),           "TOTAL ROOMS"},
            {"✅", store.countByStatus(Room.Status.AVAILABLE),    "AVAILABLE"},
            {"🔴", store.countByStatus(Room.Status.OCCUPIED),     "OCCUPIED"},
            {"🔧", store.countByStatus(Room.Status.MAINTENANCE),  "MAINTENANCE"},
            {"📋", store.getAllBookings().size(),         "BOOKINGS"},
            {"💰", "₹" + String.format("%,.0f", store.getTotalRevenue()), "REVENUE"},
        };

        for (Object[] s : stats) {
            HBox chip = new HBox(10);
            chip.setPadding(new Insets(10, 18, 10, 18));
            chip.setAlignment(Pos.CENTER_LEFT);
            chip.setStyle(StyleManager.statChip());

            Label icon = new Label(s[0].toString()); icon.setStyle("-fx-font-size: 18px;");
            VBox txt = new VBox(2);
            Label val = new Label(s[1].toString());
            val.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");
            Label lbl = new Label(s[2].toString());
            lbl.setStyle("-fx-font-size: 10px; -fx-text-fill: #888888; -fx-font-weight: bold;");
            txt.getChildren().addAll(val, lbl);
            chip.getChildren().addAll(icon, txt);
            row.getChildren().add(chip);
        }
        return row;
    }

    // ── Room Grid ─────────────────────────────────────────────────────────────
    private VBox buildRoomGrid() {
        VBox section = new VBox(16);

        Label title = new Label("ALL ROOMS");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        FlowPane grid = new FlowPane(16, 16);
        for (Room r : store.getAllRooms()) {
            grid.getChildren().add(buildRoomCard(r));
        }

        section.getChildren().addAll(title, grid);
        return section;
    }

    private VBox buildRoomCard(Room r) {
        VBox card = new VBox();
        card.setPrefWidth(190);
        card.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 16;" +
                      "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 16;" +
                      "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 0, 0, 0, 0);");

        // Colored top band
        VBox top = new VBox(4);
        top.setPadding(new Insets(18, 16, 14, 16));
        top.setStyle(StyleManager.roomCardTop(r.getStatus().toString()));

        String emoji = switch (r.getType()) {
            case STANDARD -> "🛏"; case DELUXE -> "🌟"; case SUITE -> "🛁"; case PENTHOUSE -> "👑";
        };
        Label num = new Label(emoji + " " + r.getRoomNumber());
        num.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #F5EDD6;");
        Label type = new Label(r.getType().toString());
        type.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: #F5EDD6; -fx-opacity: 0.85;");
        top.getChildren().addAll(num, type);
        top.setStyle(top.getStyle() + " -fx-border-color: transparent transparent #1A1A1A transparent; -fx-border-width: 2;");

        // Body
        VBox body = new VBox(6);
        body.setPadding(new Insets(14, 16, 16, 16));
        Label price = new Label("₹" + String.format("%.0f", r.getPricePerNight()) + "/night");
        price.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");
        Label meta = new Label("🏢 Floor " + r.getFloor() + "  •  👥 " + r.getCapacity() + " guests");
        meta.setStyle("-fx-font-size: 11px; -fx-text-fill: #888888;");
        Label badge = new Label(r.getStatus().toString());
        badge.setStyle(StyleManager.statusBadge(r.getStatus().toString()));
        body.getChildren().addAll(price, meta, badge);

        card.getChildren().addAll(top, body);
        return card;
    }
}
