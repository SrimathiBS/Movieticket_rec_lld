package Model;

public class ShowTime {
    public int id;
    public Movie movie;
    public Screen screen;
    public String time;
    public String date;

    public ShowTime(int id, Movie movie, Screen screen, String date, String time) {
        this.id = id;
        this.movie = movie;
        this.screen = screen;
        this.date = date;
        this.time = time;
    }

    public void display() {
        System.out.println("ShowID: " + id + " | " + movie.title + " | " + date + " " + time);
    }
}