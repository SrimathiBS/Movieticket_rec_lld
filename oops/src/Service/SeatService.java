package Service;

import Model.Seat;
import java.util.ArrayList;

public class SeatService {

    public ArrayList<Seat> seats = new ArrayList<>();

    public SeatService() {
        for (int i = 1; i <= 10; i++) {
            seats.add(new Seat(i));
        }
    }

    public void showSeats() {
        for (Seat s : seats) {
            if (s.isBooked)
                System.out.print("[X] ");
            else
                System.out.print("[" + s.number + "] ");
        }
        System.out.println();
    }

    public Seat selectSeat(int num) {
        for (Seat s : seats) {
            if (s.number == num && !s.isBooked) {
                return s;
            }
        }
        return null;
    }
}