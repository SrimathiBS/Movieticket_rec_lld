package Service;

import Model.Screen;
import java.util.ArrayList;

public class ScreenService {

    public ArrayList<Screen> screens = new ArrayList<>();

    // Add screen
    public void addScreen(Screen s) {
        screens.add(s);
        System.out.println("Screen added successfully");
    }

    // Get screen by ID
    public Screen getScreen(int id) {
        for (Screen s : screens) {
            if (s.id == id) return s;
        }
        return null;
    }

    // View all screens
    public void viewScreens() {
        for (Screen s : screens) {
            System.out.println(s.id + " - " + s.name);
        }
    }
}