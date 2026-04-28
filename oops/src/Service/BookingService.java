package Service;

import Model.*;
import java.util.*;

public class BookingService {

    public Booking book(int id, ShowTime show, List<Seat> seats) {

        for (Seat s : seats) {
            s.isBooked = true; // lock seat
        }

        System.out.println("Proceeding to payment...");
        System.out.println("Payment Successful!");

        return new Booking(id, show, seats);
    }
}