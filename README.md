# 🏨 Aurelia Grand Hotel — Management System

> Week 10 Mini Project | JavaFX Desktop Application + Web Preview

A full-featured **Hotel Management Application** built with JavaFX for the desktop, styled with a bold retro-playful aesthetic inspired by modern product UI design.

---

## ✨ Features

| Module | Description |
|--------|-------------|
| 🏠 **Dashboard** | Live stats (available / occupied / maintenance / revenue) + room grid overview |
| 🛏 **Rooms** | Add rooms, filter by status, view all details with styled cards |
| 📋 **Reservations** | Book rooms with full guest info + auto price calculation |
| 🚪 **Checkout** | One-click checkout from table or by booking ID |

---

## 🎨 UI Design

The UI follows a **retro-playful bold aesthetic**:

- **Color Palette** — Cream `#F5EDD6`, Olive `#7B8C4E`, Pink `#F28FAD`, Yellow `#F5C842`, Orange `#E86A2E`
- **Typography** — `Archivo Black` (display), `Syne` (UI labels), `DM Sans` (body)
- **Components** — Chunky 2.5px borders, pill badges, marquee ticker, hover lift cards, toast notifications
- **Layout** — Split hero, sticky nav, dot bar header, scrolling marquee

---

## 🚀 Running the Project

### Web Preview (instant — no install needed)
Just open `index.html` in any browser.

### JavaFX Desktop App

**Prerequisites:**
- Java 21+
- Maven 3.8+

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/aurelia-hotel.git
cd aurelia-hotel

# Run with Maven
mvn javafx:run
```

---

## 📁 Project Structure

```
aurelia-hotel/
│
├── index.html                          ← Web preview (standalone, no server needed)
│
├── pom.xml                             ← Maven build config (JavaFX 21)
│
├── src/main/java/hotel/
│   ├── HotelApp.java                   ← JavaFX entry point
│   │
│   ├── model/
│   │   ├── Room.java                   ← Room entity (type, status, floor, price)
│   │   ├── Guest.java                  ← Guest entity
│   │   └── Booking.java                ← Booking entity (guest + room + dates)
│   │
│   ├── data/
│   │   └── HotelDataStore.java         ← In-memory data store (Singleton pattern)
│   │
│   └── view/
│       ├── StyleManager.java           ← Centralized CSS theme (dark luxury)
│       ├── DashboardView.java          ← Stats + room grid overview
│       ├── RoomsView.java              ← Room table + add room form
│       ├── BookingView.java            ← Booking form + reservations table
│       └── CheckoutView.java           ← Active bookings + checkout actions
│
└── docs/
    └── screenshot.png                  ← UI screenshot
```

---

## 📐 Architecture

```
HotelApp (JavaFX Application)
    └── Sidebar Navigation
            ├── DashboardView   → HotelDataStore.getAllRooms()
            ├── RoomsView       → HotelDataStore.addRoom() / filterRooms()
            ├── BookingView     → HotelDataStore.addBooking()
            └── CheckoutView    → HotelDataStore.checkoutBooking()

HotelDataStore (Singleton)
    ├── List<Room>      (in-memory)
    ├── List<Booking>   (in-memory)
    └── List<Guest>     (in-memory)
```

**No database required** — all data is stored in-memory as per project guidelines.

---

## 🧪 Design Patterns Used

- **Singleton** — `HotelDataStore` ensures a single shared data source
- **MVC** — Models (`Room`, `Guest`, `Booking`) separated from Views
- **Factory-style seeding** — `seedData()` populates sample rooms on startup

---

## 📸 Screenshots

> Open `index.html` in your browser for a live interactive preview.

---

## 👨‍💻 Tech Stack

| Layer | Technology |
|-------|-----------|
| Desktop UI | JavaFX 21 |
| Web Preview | HTML5 + CSS3 + Vanilla JS |
| Build Tool | Apache Maven |
| Java Version | Java 21 (LTS) |
| Data Storage | In-memory (no DB) |
| Fonts | Archivo Black, Syne, DM Sans |

---

## 📝 License

MIT — free to use for academic and personal projects.
