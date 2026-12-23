package moviebooking;

public class Seat {

    private int seatId;
    private String seatNumber;
    private double price;
    private boolean booked;

    public Seat(int seatId, String seatNumber, double price) {
        this.seatId = seatId;
        this.seatNumber = seatNumber;
        this.price = price;
        this.booked = false;
    }

    public int getSeatId() {
        return seatId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}