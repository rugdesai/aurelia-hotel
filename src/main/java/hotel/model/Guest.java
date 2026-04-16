package hotel.model;

/**
 * Represents a hotel guest with personal and identification details.
 */
public class Guest {

    private static int idCounter = 100;

    private int guestId;
    private String name;
    private String email;
    private String phone;
    private String idProof;

    public Guest(String name, String email, String phone, String idProof) {
        this.guestId = ++idCounter;
        this.name    = name;
        this.email   = email;
        this.phone   = phone;
        this.idProof = idProof;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public int    getGuestId() { return guestId; }
    public String getName()    { return name; }
    public String getEmail()   { return email; }
    public String getPhone()   { return phone; }
    public String getIdProof() { return idProof; }

    @Override
    public String toString() {
        return String.format("Guest #%d — %s (%s)", guestId, name, email);
    }
}
