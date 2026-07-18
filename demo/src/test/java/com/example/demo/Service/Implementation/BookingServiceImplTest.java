package com.example.demo.Service.Implementation;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.BookingStatus;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Status;
import com.example.demo.Entity.Theater;
import com.example.demo.Entity.User;
import com.example.demo.Repository.BookingRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.EmailService;

@ExtendWith(MockitoExtension.class)
class BookingServiceImplTest {

    @Mock
    private ShowRepository showRepository;

    @Mock
    private TheaterRepository theaterRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private SeatRepository seatRepository;

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private EmailService emailService;

    private BookingServiceImpl bookingService;

    private User user;
    private Movie movie;
    private Theater theater;
    private Show show;
    private Seat seat;
    private Booking booking;

    @BeforeEach
    void setUp() {

        bookingService = new BookingServiceImpl(
                new ModelMapper(),
                showRepository,
                theaterRepository,
                userRepository,
                seatRepository,
                bookingRepository,
                emailService);

        user = new User();
        user.setId(1L);
        user.setName("Gowsi");
        user.setEmail("gowsi@gmail.com");

        movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Leo");
        movie.setDescription("Action");
        movie.setDuration("170");
        movie.setGenre("Action");
        movie.setLanguage("Tamil");
        movie.setPosterUrl("poster.jpg");
        movie.setRating(9.0);
        movie.setLocalDate(LocalDate.now());

        theater = new Theater();
        theater.setId(1L);
        theater.setName("PVR");
        theater.setLocation("Chennai");

        show = new Show();
        show.setId(1L);
        show.setMovie(movie);
        show.setTheater(theater);
        show.setShowDate(LocalDate.now());
        show.setShowTime(LocalTime.of(10, 30));
        show.setPrice(200.0);
        show.setShowStatus(Status.AVAILABLE);

        seat = new Seat();
        seat.setId(1L);
        seat.setSeatNumber("A1");
        seat.setSeatStatus(SeatStatus.AVAILABLE);
        seat.setShow(show);
        seat.setTheater(theater);

        booking = new Booking();
        booking.setId(1L);
        booking.setUser(user);
        booking.setShow(show);
        booking.setSeats(Collections.singletonList(seat));
        booking.setStatus(BookingStatus.CONFIRMED);
    }

    @Test
    void testBookSeat() {

        System.out.println("\n========== testBookSeat START ==========");

        when(seatRepository.findById(1L)).thenReturn(Optional.of(seat));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(showRepository.findById(1L)).thenReturn(Optional.of(show));

        String result = bookingService.bookSeat(1L, 1L, 1L);

        assertEquals("Seat booked successfully!", result);

        verify(seatRepository).save(any(Seat.class));
        verify(bookingRepository).save(any(Booking.class));
        verify(emailService).sendBookingConfirmation(any(User.class), any(Booking.class));

        System.out.println("Seat Booked Successfully");
        System.out.println("testBookSeat PASSED");
        System.out.println("========================================");
    }

    @Test
    void testCancelBooking() {

        System.out.println("\n========== testCancelBooking START ==========");

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));

        bookingService.cancelBooking(1L);

        assertEquals(BookingStatus.CANCELLED, booking.getStatus());

        verify(bookingRepository).save(booking);
        verify(emailService).sendCancellationMail(user, booking);

        System.out.println("Booking Cancelled Successfully");
        System.out.println("testCancelBooking PASSED");
        System.out.println("===========================================");
    }

    @Test
    void testGetUserBookings() {

        System.out.println("\n========== testGetUserBookings START ==========");

        when(bookingRepository.findByUserId(1L))
                .thenReturn(List.of(booking));

        List<Booking> bookings = bookingService.getUserBookings(1L);

        assertNotNull(bookings);
        assertEquals(1, bookings.size());

        System.out.println("Bookings Found : " + bookings.size());
        System.out.println("testGetUserBookings PASSED");
        System.out.println("==============================================");
    }

}