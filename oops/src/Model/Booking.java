package Model;

import java.util.List;

public class Booking {
    public int id;
    public ShowTime show;
    public List<Seat> seats;

    public Booking(int id, ShowTime show, List<Seat> seats) {
        this.id = id;
        this.show = show;
        this.seats = seats;
    }
}