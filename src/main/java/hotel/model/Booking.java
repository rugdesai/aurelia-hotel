package hotel.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a hotel booking linking a Guest to a Room for a date range.
 */
public class Booking {

    public enum BookingStatus { CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED }

    private static int idCounter = 1000;

    private int bookingId;
    private Guest guest;
    private Room room;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private BookingStatus status;
    private double totalAmount;
    private long nights;

    public Booking(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut) {
        this.bookingId   = ++idCounter;
        this.guest       = guest;
        this.room        = room;
        this.checkIn     = checkIn;
        this.checkOut    = checkOut;
        this.status      = BookingStatus.CONFIRMED;
        this.nights      = ChronoUnit.DAYS.between(checkIn, checkOut);
        this.totalAmount = this.nights * room.getPricePerNight();
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public int           getBookingId()   { return bookingId; }
    public Guest         getGuest()       { return guest; }
    public Room          getRoom()        { return room; }
    public LocalDate     getCheckIn()     { return checkIn; }
    public LocalDate     getCheckOut()    { return checkOut; }
    public BookingStatus getStatus()      { return status; }
    public double        getTotalAmount() { return totalAmount; }
    public long          getNights()      { return nights; }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setStatus(BookingStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Booking #%d | %s | Room %d | %s → %s | ₹%.0f | %s",
            bookingId, guest.getName(), room.getRoomNumber(),
            checkIn, checkOut, totalAmount, status);
    }
}
