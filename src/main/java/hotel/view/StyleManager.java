package hotel.view;

/**
 * Centralized style constants and CSS strings for the JavaFX UI.
 * Mirrors the Flavo-inspired retro-playful aesthetic of the web preview.
 */
public class StyleManager {

    // ── Color Palette ─────────────────────────────────────────────────────────
    public static final String CREAM   = "#F5EDD6";
    public static final String OLIVE   = "#7B8C4E";
    public static final String PINK    = "#F28FAD";
    public static final String BLACK   = "#1A1A1A";
    public static final String YELLOW  = "#F5C842";
    public static final String ORANGE  = "#E86A2E";
    public static final String WHITE   = "#FFFFFF";
    public static final String MUTED   = "#888888";
    public static final String SUCCESS = "#D4E8B0";
    public static final String DANGER  = "#FFD6D6";
    public static final String BORDER  = "#1A1A1A";

    // ── Global App CSS ────────────────────────────────────────────────────────
    public static String getAppCSS() {
        return """
            .root {
                -fx-background-color: #F5EDD6;
                -fx-font-family: 'DM Sans', 'Segoe UI', sans-serif;
            }
            /* Scroll pane */
            .scroll-pane {
                -fx-background-color: transparent;
                -fx-background: transparent;
            }
            .scroll-pane > .viewport {
                -fx-background-color: transparent;
            }
            .scroll-bar:vertical .thumb, .scroll-bar:horizontal .thumb {
                -fx-background-color: #7B8C4E;
                -fx-background-radius: 4;
            }
            .scroll-bar:vertical .track, .scroll-bar:horizontal .track {
                -fx-background-color: #E8DFC8;
            }
            .scroll-bar .increment-button, .scroll-bar .decrement-button {
                -fx-background-color: transparent;
            }
            /* Table */
            .table-view {
                -fx-background-color: #FFFFFF;
                -fx-border-color: #1A1A1A;
                -fx-border-width: 2;
                -fx-border-radius: 14;
                -fx-background-radius: 14;
            }
            .table-view .column-header-background {
                -fx-background-color: #1A1A1A;
                -fx-background-radius: 12 12 0 0;
            }
            .table-view .column-header {
                -fx-background-color: transparent;
            }
            .table-view .column-header .label {
                -fx-text-fill: #F5EDD6;
                -fx-font-size: 11px;
                -fx-font-weight: bold;
                -fx-padding: 12 8 12 8;
            }
            .table-row-cell {
                -fx-background-color: #FFFFFF;
                -fx-border-color: transparent transparent #EEEEEE transparent;
            }
            .table-row-cell:selected {
                -fx-background-color: #F5EDD6;
            }
            .table-row-cell:hover {
                -fx-background-color: #FDF8EE;
            }
            .table-cell {
                -fx-text-fill: #1A1A1A;
                -fx-font-size: 13px;
                -fx-padding: 10 8 10 8;
            }
            /* Text fields */
            .text-field, .combo-box, .date-picker {
                -fx-background-color: #F5EDD6;
                -fx-border-color: #1A1A1A;
                -fx-border-width: 2;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-text-fill: #1A1A1A;
                -fx-prompt-text-fill: #BBBBBB;
                -fx-font-size: 13px;
                -fx-padding: 9 13 9 13;
            }
            .text-field:focused, .combo-box:focused, .date-picker:focused {
                -fx-border-color: #7B8C4E;
                -fx-background-color: #FFFFFF;
            }
            .combo-box .arrow-button { -fx-background-color: transparent; }
            .combo-box .arrow        { -fx-background-color: #1A1A1A; }
            .combo-box-popup .list-view {
                -fx-background-color: #FFFFFF;
                -fx-border-color: #1A1A1A;
                -fx-border-width: 2;
            }
            .combo-box-popup .list-cell { -fx-text-fill: #1A1A1A; }
            .combo-box-popup .list-cell:hover    { -fx-background-color: #F5EDD6; }
            .combo-box-popup .list-cell:selected { -fx-background-color: #7B8C4E; -fx-text-fill: #F5EDD6; }
            /* Labels */
            .label { -fx-text-fill: #1A1A1A; }
            /* Tab pane (hidden — using sidebar nav) */
            .tab-pane > .tab-header-area {
                -fx-pref-height: 0; -fx-max-height: 0; -fx-padding: 0;
            }
            .tab-pane .tab-content-area { -fx-background-color: #F5EDD6; }
            /* Separator */
            .separator .line { -fx-border-color: #E0D8C0; }
            """;
    }

    // ── Button Styles ─────────────────────────────────────────────────────────

    public static String primaryBtn() {
        return "-fx-background-color: #1A1A1A; -fx-text-fill: #F5EDD6;" +
               "-fx-font-weight: bold; -fx-font-size: 13px;" +
               "-fx-padding: 11 24 11 24; -fx-background-radius: 40; -fx-cursor: hand;";
    }

    public static String oliveBtn() {
        return "-fx-background-color: #7B8C4E; -fx-text-fill: #F5EDD6;" +
               "-fx-font-weight: bold; -fx-font-size: 12px;" +
               "-fx-padding: 9 20 9 20; -fx-background-radius: 40; -fx-cursor: hand;";
    }

    public static String yellowBtn() {
        return "-fx-background-color: #F5C842; -fx-text-fill: #1A1A1A;" +
               "-fx-font-weight: bold; -fx-font-size: 13px;" +
               "-fx-padding: 11 24 11 24; -fx-background-radius: 40; -fx-cursor: hand;";
    }

    public static String orangeBtn() {
        return "-fx-background-color: #E86A2E; -fx-text-fill: #FFFFFF;" +
               "-fx-font-weight: bold; -fx-font-size: 12px;" +
               "-fx-padding: 8 16 8 16; -fx-background-radius: 20; -fx-cursor: hand;";
    }

    public static String pillBtn(String bg, String fg) {
        return "-fx-background-color: " + bg + "; -fx-text-fill: " + fg + ";" +
               "-fx-font-weight: bold; -fx-font-size: 11px;" +
               "-fx-padding: 7 16 7 16; -fx-background-radius: 40; -fx-cursor: hand;" +
               "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 40;";
    }

    // ── Card Styles ───────────────────────────────────────────────────────────

    public static String card() {
        return "-fx-background-color: #FFFFFF; -fx-background-radius: 16;" +
               "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 16;";
    }

    public static String oliveCard() {
        return "-fx-background-color: #7B8C4E; -fx-background-radius: 16;" +
               "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 16;";
    }

    public static String pinkCard() {
        return "-fx-background-color: #F28FAD; -fx-background-radius: 16;" +
               "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 16;";
    }

    public static String roomCardTop(String status) {
        String bg = switch (status) {
            case "AVAILABLE"   -> "#7B8C4E";
            case "OCCUPIED"    -> "#E86A2E";
            case "MAINTENANCE" -> "#F28FAD";
            default            -> "#888888";
        };
        return "-fx-background-color: " + bg + "; -fx-background-radius: 14 14 0 0;";
    }

    public static String statusBadge(String status) {
        return switch (status) {
            case "AVAILABLE"   -> "-fx-background-color: #D4E8B0; -fx-text-fill: #4A6A1A;" +
                                  "-fx-font-weight: bold; -fx-font-size: 10px; -fx-padding: 4 12;" +
                                  "-fx-background-radius: 20; -fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 20;";
            case "OCCUPIED"    -> "-fx-background-color: #FFDAC1; -fx-text-fill: #8B3A0F;" +
                                  "-fx-font-weight: bold; -fx-font-size: 10px; -fx-padding: 4 12;" +
                                  "-fx-background-radius: 20; -fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 20;";
            case "MAINTENANCE" -> "-fx-background-color: #F28FAD; -fx-text-fill: #6B0F2A;" +
                                  "-fx-font-weight: bold; -fx-font-size: 10px; -fx-padding: 4 12;" +
                                  "-fx-background-radius: 20; -fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 20;";
            default            -> "";
        };
    }

    // ── Stat Chip ─────────────────────────────────────────────────────────────
    public static String statChip() {
        return "-fx-background-color: #FFFFFF; -fx-background-radius: 40;" +
               "-fx-border-color: #1A1A1A; -fx-border-width: 2; -fx-border-radius: 40;" +
               "-fx-padding: 8 18 8 18;";
    }
}
