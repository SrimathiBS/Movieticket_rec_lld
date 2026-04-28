package Service;

import Model.Movie;
import java.util.ArrayList;

public class MovieService {

    public ArrayList<Movie> movies = new ArrayList<>();

    public void addMovie(Movie m) {
        movies.add(m);
        System.out.println("Movie added Successfully");
    }

    public void searchByTitle(String title) {
        for (Movie m : movies) {
            if (m.title.equalsIgnoreCase(title)) {
                m.display();
            }
        }
    }

    public void searchByLanguage(String lang) {
        for (Movie m : movies) {
            if (m.language.equalsIgnoreCase(lang)) {
                m.display();
            }
        }
    }
}