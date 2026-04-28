package Model;

public abstract class Show {
    private int bookingId;
    private int showtimeId;
    public Show(int bookingId,int showtimeId){
        this.bookingId=bookingId;
        this.showtimeId=showtimeId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getShowtimeId() {
        return showtimeId;
    }
    public abstract void display();
}
