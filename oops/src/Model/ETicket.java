package Model;

public class ETicket {

    public void generate(Booking b) {
        System.out.println("\n--- E-TICKET ---");
        System.out.println("Booking ID: " + b.id);
        System.out.println("Movie: " + b.show.movie.title);
        System.out.println("Time: " + b.show.date + " " + b.show.time);
        System.out.print("Seats: ");

        for (Seat s : b.seats) {
            System.out.print(s.number + " ");
        }

        System.out.println("\n----------------");
    }
}