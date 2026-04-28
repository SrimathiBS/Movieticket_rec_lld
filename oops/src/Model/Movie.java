package Model;

public class Movie {
    public int id;
    public String title;
    public String language;

    public Movie(int id, String title, String language) {
        this.id = id;
        this.title = title;
        this.language = language;
    }

    public void display() {
        System.out.println(id + " - " + title + " (" + language + ")");
    }
}