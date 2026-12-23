package moviebooking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Show {

    private int showId;
    private Movie movie;
    private Screen screen;
    private LocalDateTime startTime;
    private List<ShowSeat> showSeats;

    public Show(int showId, Movie movie,
                Screen screen, LocalDateTime startTime) {

        this.showId = showId;
        this.movie = movie;
        this.screen = screen;
        this.startTime = startTime;
        this.showSeats = new ArrayList<>();

        for (Seat seat : screen.getSeats()) {
            showSeats.add(new ShowSeat(seat));
        }
    }
    
    public List<ShowSeat> getShowSeats() {
        return showSeats;
    }

    public int getShowId() {
        return showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public Screen getScreen() {
        return screen;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }
}