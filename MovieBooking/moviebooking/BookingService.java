package moviebooking;
import java.util.ArrayList;
import java.util.List;

public class BookingService {

    private int bookingCounter = 1;

    // Create a booking and lock selected seats
    public synchronized Booking createBooking(
            User user, Show show, List<Integer> seatIds) {

        List<ShowSeat> selectedSeats = new ArrayList<>();

        // Check seat availability
        for (ShowSeat showSeat : show.getShowSeats()) {

            if (seatIds.contains(showSeat.getSeat().getSeatId())) {

                if (showSeat.getStatus() != SeatStatus.AVAILABLE) {
                    throw new RuntimeException("Seat not available");
                }

                selectedSeats.add(showSeat);
            }
        }

        if (selectedSeats.size() != seatIds.size()) {
            throw new RuntimeException("Invalid seat selection");
        }

        // Lock seats
        for (ShowSeat seat : selectedSeats) {
            seat.setStatus(SeatStatus.LOCKED);
        }

        // Calculate total amount
        double amount = 0;

        for (ShowSeat seat : selectedSeats) {
            amount += seat.getSeat().getPrice();
        }

        return new Booking(
                bookingCounter++,
                user,
                show,
                selectedSeats,
                amount
        );
    }

    // Confirm booking
    public synchronized void confirmBooking(Booking booking) {

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking cannot be confirmed");
        }

        for (ShowSeat seat : booking.getSeats()) {

            if (seat.getStatus() != SeatStatus.LOCKED) {
                throw new RuntimeException("Seat is not locked");
            }
        }

        for (ShowSeat seat : booking.getSeats()) {
            seat.setStatus(SeatStatus.BOOKED);
        }

        booking.setStatus(BookingStatus.CONFIRMED);

        System.out.println("Booking confirmed!");
    }

    // Cancel booking
    public synchronized void cancelBooking(Booking booking) {

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking cannot be cancelled");
        }

        for (ShowSeat seat : booking.getSeats()) {
            seat.setStatus(SeatStatus.AVAILABLE);
        }

        booking.setStatus(BookingStatus.CANCELLED);

        System.out.println("Booking cancelled!");
    }
}