package hotel.model;

/**
 * Represents a hotel room with its type, status, pricing and details.
 */
public class Room {

    public enum RoomType { STANDARD, DELUXE, SUITE, PENTHOUSE }

    public enum Status { AVAILABLE, OCCUPIED, MAINTENANCE }

    private int roomNumber;
    private RoomType type;
    private double pricePerNight;
    private Status status;
    private String description;
    private int floor;
    private int capacity;

    public Room(int roomNumber, RoomType type, double pricePerNight, int floor, int capacity) {
        this.roomNumber    = roomNumber;
        this.type          = type;
        this.pricePerNight = pricePerNight;
        this.status        = Status.AVAILABLE;
        this.floor         = floor;
        this.capacity      = capacity;
        this.description   = generateDescription(type);
    }

    private String generateDescription(RoomType type) {
        return switch (type) {
            case STANDARD   -> "Cozy room with essential amenities and a city view.";
            case DELUXE     -> "Spacious room with premium furnishings and panoramic views.";
            case SUITE      -> "Luxurious suite with living area, jacuzzi and butler service.";
            case PENTHOUSE  -> "Exclusive top-floor residence with private terrace and personal chef.";
        };
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public int getRoomNumber()       { return roomNumber; }
    public RoomType getType()        { return type; }
    public double getPricePerNight() { return pricePerNight; }
    public Status getStatus()        { return status; }
    public String getDescription()   { return description; }
    public int getFloor()            { return floor; }
    public int getCapacity()         { return capacity; }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setStatus(Status status)          { this.status = status; }
    public void setPricePerNight(double price)    { this.pricePerNight = price; }
    public void setDescription(String description){ this.description = description; }

    @Override
    public String toString() {
        return String.format("Room %d | %s | Floor %d | ₹%.0f/night | %s",
            roomNumber, type, floor, pricePerNight, status);
    }
}
