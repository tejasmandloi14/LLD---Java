package moviebooking;



import java.util.List;

public class Booking {

    private int bookingId;
    private User user;
    private Show show;
    private List<ShowSeat> seats;
    private double amount;
    private BookingStatus status;

    public Booking(int bookingId, User user, Show show,
                   List<ShowSeat> seats, double amount) {

        this.bookingId = bookingId;
        this.user = user;
        this.show = show;
        this.seats = seats;
        this.amount = amount;
        this.status = BookingStatus.PENDING;
    }

    public int getBookingId() {
        return bookingId;
    }

    public User getUser() {
        return user;
    }

    public Show getShow() {
        return show;
    }

    public List<ShowSeat> getSeats() {
        return seats;
    }

    public double getAmount() {
        return amount;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }
}