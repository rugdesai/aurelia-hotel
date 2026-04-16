package hotel;

import hotel.view.*;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Main JavaFX Application entry point for Aurelia Grand Hotel Management System.
 * Renders a sidebar navigation + tab-based content area.
 */
public class HotelApp extends Application {

    @Override
    public void start(Stage stage) {
        TabPane tabs = buildHiddenTabs();
        VBox sidebar = buildSidebar(tabs);

        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(tabs);
        root.setStyle("-fx-background-color: #F5EDD6;");

        // Apply global CSS
        Scene scene = new Scene(root, 1280, 800);
        String css = StyleManager.getAppCSS();
        scene.getStylesheets().add(
            "data:text/css," + URLEncoder.encode(css, StandardCharsets.UTF_8).replace("+", "%20")
        );

        // Hide tab headers (navigation via sidebar)
        scene.getStylesheets().add("data:text/css," +
            URLEncoder.encode(
                ".tab-pane > .tab-header-area { -fx-pref-height:0; -fx-max-height:0; -fx-padding:0; }",
                StandardCharsets.UTF_8
            ).replace("+", "%20")
        );

        stage.setTitle("Aurelia Grand Hotel — Management System");
        stage.setScene(scene);
        stage.setMinWidth(1000);
        stage.setMinHeight(680);
        stage.show();
    }

    // ── Sidebar ───────────────────────────────────────────────────────────────
    private VBox buildSidebar(TabPane tabs) {
        VBox sidebar = new VBox(0);
        sidebar.setPrefWidth(210);
        sidebar.setStyle("-fx-background-color: #1A1A1A;");

        // Logo
        VBox logo = new VBox(4);
        logo.setPadding(new Insets(28, 20, 24, 24));
        logo.setStyle("-fx-border-color: transparent transparent #2E2E2E transparent; -fx-border-width: 1;");

        Label star = new Label("✦");
        star.setStyle("-fx-font-size: 20px; -fx-text-fill: #F5C842;");
        Label name = new Label("aurelia");
        name.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #F5EDD6;");
        Label sub = new Label("GRAND HOTEL");
        sub.setStyle("-fx-font-size: 9px; -fx-text-fill: #7B8C4E; -fx-padding: 0 0 0 2;");
        logo.getChildren().addAll(star, name, sub);

        // Marquee strip
        HBox marquee = new HBox();
        marquee.setPadding(new Insets(8, 16, 8, 16));
        marquee.setStyle("-fx-background-color: #7B8C4E;");
        Label mq = new Label("STANDARD  ✦  DELUXE  ✦  SUITE  ✦  PENTHOUSE  ✦");
        mq.setStyle("-fx-font-size: 9px; -fx-font-weight: bold; -fx-text-fill: #F5EDD6; -fx-opacity: 0.85;");
        marquee.getChildren().add(mq);

        // Nav buttons
        VBox nav = new VBox(4);
        nav.setPadding(new Insets(20, 12, 20, 12));

        String[][] items = {
            {"🏠", "Dashboard",    "0"},
            {"🛏", "Rooms",         "1"},
            {"📋", "Reservations",  "2"},
            {"🚪", "Checkout",      "3"},
        };

        Button[] btns = new Button[items.length];
        for (int i = 0; i < items.length; i++) {
            btns[i] = navBtn(items[i][0] + "  " + items[i][1]);
            final int idx = i;
            btns[i].setOnAction(e -> {
                tabs.getSelectionModel().select(idx);
                for (Button b : btns) setInactive(b);
                setActive(btns[idx]);
            });
        }
        setActive(btns[0]);
        tabs.getSelectionModel().selectedIndexProperty().addListener((obs, o, nw) -> {
            for (int i = 0; i < btns.length; i++) {
                if (i == nw.intValue()) setActive(btns[i]); else setInactive(btns[i]);
            }
        });

        nav.getChildren().addAll(btns);

        // Color chips at bottom
        HBox dots = new HBox(8);
        dots.setPadding(new Insets(0, 16, 0, 16));
        for (String color : new String[]{"#F28FAD", "#F5C842", "#7B8C4E", "#E86A2E"}) {
            Label d = new Label();
            d.setMinSize(10, 10); d.setMaxSize(10, 10);
            d.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 50%;");
            dots.getChildren().add(d);
        }

        // Footer
        VBox footer = new VBox(8);
        footer.setPadding(new Insets(16));
        footer.setStyle("-fx-border-color: #2E2E2E transparent transparent transparent; -fx-border-width: 1;");
        footer.getChildren().add(dots);
        Label ver = new Label("v1.0  •  Week 10 Project");
        ver.setStyle("-fx-font-size: 9px; -fx-text-fill: #555555;");
        footer.getChildren().add(ver);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        sidebar.getChildren().addAll(logo, marquee, nav, spacer, footer);
        return sidebar;
    }

    private Button navBtn(String label) {
        Button btn = new Button(label);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        return btn;
    }

    private void setActive(Button btn) {
        btn.setStyle("-fx-background-color: #F5EDD6; -fx-text-fill: #1A1A1A;" +
                     "-fx-font-size: 13px; -fx-font-weight: bold; -fx-background-radius: 10;" +
                     "-fx-cursor: hand; -fx-padding: 12 16 12 16;");
    }

    private void setInactive(Button btn) {
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #888888;" +
                     "-fx-font-size: 13px; -fx-background-radius: 10;" +
                     "-fx-cursor: hand; -fx-padding: 12 16 12 16;");
    }

    // ── Tabs ─────────────────────────────────────────────────────────────────
    private TabPane buildHiddenTabs() {
        TabPane tp = new TabPane();
        tp.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        tp.getTabs().addAll(
            tab("Dashboard",   new DashboardView().getView()),
            tab("Rooms",       new RoomsView().getView()),
            tab("Reservations",new BookingView().getView()),
            tab("Checkout",    new CheckoutView().getView())
        );
        return tp;
    }

    private Tab tab(String name, Node content) {
        Tab t = new Tab(name, content);
        t.setClosable(false);
        return t;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
