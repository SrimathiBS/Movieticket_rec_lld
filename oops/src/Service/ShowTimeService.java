package Service;

import Model.*;
import java.util.ArrayList;

public class ShowTimeService {

    public ArrayList<ShowTime> shows = new ArrayList<>();

    public void addShow(ShowTime s) {
        shows.add(s);
        System.out.println("Show added successfully");
    }

    public void showByMovie(Movie m) {
        for (ShowTime s : shows) {
            if (s.movie == m) {
                s.display();
            }
        }
    }

    public ShowTime getShow(int id) {
        for (ShowTime s : shows) {
            if (s.id == id){
                s.display();
                return s;
            }
        }
        System.out.println("no show found");
        return null;
    }
}