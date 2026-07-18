
package com.example.demo.Repository;
import com.example.demo.Entity.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BookingRepositoryTest {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Test
    @DisplayName("Find Booking By User Id")
    void testFindByUserId() {

        System.out.println("\n========== testFindByUserId START ==========");

        // Create User
        User user = new User();
        user.setName("Gowsi");
        user.setEmail("gowsi@gmail.com");
        user.setPassword("12345");
        user.setPhone("9876543210");
        user = userRepository.saveAndFlush(user);

        // Create Movie
        Movie movie = new Movie();
        movie.setTitle("Leo");
        movie.setDescription("Action Movie");
        movie.setGenre("Action");
        movie.setLanguage("Tamil");
        movie.setDuration("2h 45m");
        movie.setPosterUrl("leo.jpg");
        movie.setRating(4.8);
        movie.setLocalDate(LocalDate.now());
        movie = movieRepository.saveAndFlush(movie);

        // Create Theater
        Theater theater = new Theater();
        theater.setName("PVR");
        theater.setLocation("Chennai");
        theater.setTotalRows(10);
        theater.setSeatsPerRow(10);
        theater = theaterRepository.saveAndFlush(theater);

        // Create Show
Show show = new Show();
show.setMovie(movie);
show.setTheater(theater);
show.setShowDate(LocalDate.now());
show.setShowTime(LocalTime.of(18, 30));
show.setPrice(200.0);
show.setShowStatus(Status.AVAILABLE);   // REQUIRED
show = showRepository.saveAndFlush(show);

// Create Seat
Seat seat = new Seat();
seat.setSeatNumber("A1");
seat.setShow(show);
seat.setTheater(theater);
seat.setSeatStatus(SeatStatus.AVAILABLE);   // Better to set explicitly
seat = seatRepository.saveAndFlush(seat);


        // Create Booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setSeats(List.of(seat));
        booking.setBookingTime(LocalDateTime.now());
        booking.setStatus(BookingStatus.CONFIRMED);

        bookingRepository.saveAndFlush(booking);

        System.out.println("Booking saved successfully.");

        List<Booking> bookings =
                bookingRepository.findByUserId(user.getId());

        System.out.println("Bookings Found : " + bookings.size());

        assertFalse(bookings.isEmpty());
        assertEquals(user.getId(), bookings.get(0).getUser().getId());

        System.out.println("testFindByUserId PASSED");
        System.out.println("============================================");
    }
}