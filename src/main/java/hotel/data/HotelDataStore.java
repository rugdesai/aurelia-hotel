package hotel.data;

import hotel.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Singleton in-memory data store for the hotel management system.
 * Holds all rooms, bookings, and guests. No database required.
 */
public class HotelDataStore {

    private static HotelDataStore instance;

    private final List<Room>    rooms    = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final List<Guest>   guests   = new ArrayList<>();

    private HotelDataStore() {
        seedData();
    }

    /** Returns the single shared instance. */
    public static HotelDataStore getInstance() {
        if (instance == null) {
            instance = new HotelDataStore();
        }
        return instance;
    }

    // ── Seed Data ─────────────────────────────────────────────────────────────
    private void seedData() {
        // Floor 1 — Standard
        rooms.add(new Room(101, Room.RoomType.STANDARD, 2500, 1, 2));
        rooms.add(new Room(102, Room.RoomType.STANDARD, 2500, 1, 2));
        rooms.add(new Room(103, Room.RoomType.STANDARD, 2800, 1, 3));
        rooms.add(new Room(104, Room.RoomType.STANDARD, 2500, 1, 2));

        // Floor 2 — Deluxe
        rooms.add(new Room(201, Room.RoomType.DELUXE, 4500, 2, 2));
        rooms.add(new Room(202, Room.RoomType.DELUXE, 4500, 2, 2));
        rooms.add(new Room(203, Room.RoomType.DELUXE, 5000, 2, 4));

        // Floor 3 — Suite
        rooms.add(new Room(301, Room.RoomType.SUITE, 9000, 3, 4));
        rooms.add(new Room(302, Room.RoomType.SUITE, 9500, 3, 4));

        // Floor 5 — Penthouse
        rooms.add(new Room(501, Room.RoomType.PENTHOUSE, 25000, 5, 6));

        // Pre-set some statuses for demo realism
        rooms.get(1).setStatus(Room.Status.OCCUPIED);
        rooms.get(4).setStatus(Room.Status.OCCUPIED);
        rooms.get(7).setStatus(Room.Status.MAINTENANCE);
    }

    // ── Room Operations ───────────────────────────────────────────────────────

    public List<Room> getAllRooms() {
        return rooms;
    }

    public List<Room> getAvailableRooms() {
        return rooms.stream()
            .filter(r -> r.getStatus() == Room.Status.AVAILABLE)
            .collect(Collectors.toList());
    }

    public List<Room> getRoomsByStatus(Room.Status status) {
        return rooms.stream()
            .filter(r -> r.getStatus() == status)
            .collect(Collectors.toList());
    }

    public Room getRoomByNumber(int number) {
        return rooms.stream()
            .filter(r -> r.getRoomNumber() == number)
            .findFirst()
            .orElse(null);
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public long countByStatus(Room.Status status) {
        return rooms.stream().filter(r -> r.getStatus() == status).count();
    }

    // ── Booking Operations ────────────────────────────────────────────────────

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> getActiveBookings() {
        return bookings.stream()
            .filter(b -> b.getStatus() == Booking.BookingStatus.CONFIRMED)
            .collect(Collectors.toList());
    }

    public Booking addBooking(Booking booking) {
        bookings.add(booking);
        booking.getRoom().setStatus(Room.Status.OCCUPIED);
        guests.add(booking.getGuest());
        return booking;
    }

    /**
     * Checks out a booking by ID. Sets booking to CHECKED_OUT
     * and makes the room AVAILABLE again.
     *
     * @return true if checkout succeeded, false if booking not found / already done
     */
    public boolean checkoutBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId
                    && b.getStatus() == Booking.BookingStatus.CONFIRMED) {
                b.setStatus(Booking.BookingStatus.CHECKED_OUT);
                b.getRoom().setStatus(Room.Status.AVAILABLE);
                return true;
            }
        }
        return false;
    }

    // ── Guest Operations ──────────────────────────────────────────────────────

    public List<Guest> getAllGuests() {
        return guests;
    }

    // ── Stats ─────────────────────────────────────────────────────────────────

    public double getTotalRevenue() {
        return bookings.stream()
            .filter(b -> b.getStatus() == Booking.BookingStatus.CHECKED_OUT)
            .mapToDouble(Booking::getTotalAmount)
            .sum();
    }
}
