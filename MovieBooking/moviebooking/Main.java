package moviebooking;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1. Create Movie
        Movie movie = new Movie(1, "Avengers", 180);

        // 2. Create Seats
        Seat seat1 = new Seat(1, "A1", 200);
        Seat seat2 = new Seat(2, "A2", 200);
        Seat seat3 = new Seat(3, "A3", 200);

        // 3. Create Screen
        Screen screen = new Screen(
                1,
                Arrays.asList(seat1, seat2, seat3)
        );

        // 4. Create Theatre
        Theatre theatre = new Theatre(
                1,
                "PVR Cinemas",
                "Indore",
                Arrays.asList(screen)
        );

        // 5. Create Show
        Show show = new Show(
                1,
                movie,
                screen,
                LocalDateTime.now()
        );

        // 6. Create User
        User user = new User(1, "Rahul");

        // 7. Create Booking Service
        BookingService bookingService = new BookingService();

        // 8. Book seats A1 and A2
        List<Integer> seatIds = Arrays.asList(1, 2);

        Booking booking = bookingService.createBooking(
                user,
                show,
                seatIds
        );

        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Amount: " + booking.getAmount());
        System.out.println("Status: " + booking.getStatus());

        // 9. Confirm booking
        bookingService.confirmBooking(booking);

        System.out.println("Final Status: " + booking.getStatus());

        // 10. Display seat availability
        for (ShowSeat showSeat : show.getShowSeats()) {

            System.out.println(
                    showSeat.getSeat().getSeatNumber()
                    + " : "
                    + showSeat.getStatus()
            );
        }
    }
}