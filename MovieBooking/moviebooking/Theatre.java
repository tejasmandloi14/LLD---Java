package moviebooking;


import java.util.List;

public class Theatre {

    private int theatreId;
    private String name;
    private String location;
    private List<Screen> screens;

    public Theatre(int theatreId, String name,
                   String location, List<Screen> screens) {

        this.theatreId = theatreId;
        this.name = name;
        this.location = location;
        this.screens = screens;
    }

    public int getTheatreId() {
        return theatreId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public List<Screen> getScreens() {
        return screens;
    }
}