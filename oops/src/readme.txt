#Movie Ticket Booking System (Console-Based Java Project)

##  Overview

This is a simple **console-based movie ticket booking system** built using **Core Java**.
The project simulates a real-world flow similar to online platforms where users can search for movies, view showtimes, select seats, and book tickets.

---

##  Features

*  Search movies by title or language
* View available showtimes
*  View screens (theaters)
*  Display seat layout
*  Select and book seats
*  Seat locking mechanism during booking
*  Simulated payment process
*  Generate E-Ticket after booking

---

##  Project Structure (Layered Architecture)

The project follows a **Layered Architecture Pattern**:

```
Model → Service → Main (UI)
```

###  Model Classes

* `Movie` – stores movie details
* `Screen` – represents theater screens
* `ShowTime` – holds show timing info
* `Seat` – manages seat availability
* `Booking` – stores booking details
* `ETicket` – generates ticket output

###  Service Classes

* `MovieService` – handles movie search
* `ScreenService` – manages screens
* `ShowTimeService` – manages showtimes
* `SeatService` – handles seat selection
* `BookingService` – handles booking logic

### Main Class

* Handles user input and menu using `switch-case`
* Connects all services

---

##  OOP Concepts Used

* **Encapsulation** → Used in classes like `Seat` (private fields + methods)
* **Abstraction** → Common structure using abstract class (`Content`)
* **Inheritance** → `Movie` extends base class
* **Polymorphism** → `display()` method overridden

---

## Booking Flow

1. User searches for a movie
2. System displays available showtimes
3. User selects a show
4. System shows seat layout
5. User selects seats
6. System locks seats
7. Payment is processed (simulated)
8. Booking confirmed
9. E-Ticket is generated

---

## ▶️ How to Run

1. Open project in **IntelliJ IDEA**
2. Make sure all files are inside correct packages:

   * `Model`
   * `Service`
3. Run `Main.java`
4. Follow on-screen menu

---

## 🛠️ Technologies Used

* Java (Core Java)
* IntelliJ IDEA
* ArrayList (for data storage)

---
