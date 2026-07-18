package com.example.demo.Service;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;
import com.example.demo.Entity.User;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    private User user;
    private Booking booking;

    @BeforeEach
    void setUp() {

        user = new User();
        user.setName("Gowsi");
        user.setEmail("gowsi@gmail.com");

        Movie movie = new Movie();
        movie.setTitle("Leo");

        Theater theater = new Theater();
        theater.setName("PVR");

        Show show = new Show();
        show.setMovie(movie);
        show.setTheater(theater);
        show.setShowDate(LocalDate.now());
        show.setShowTime(LocalTime.of(10, 30));
        show.setPrice(200.0);

        Seat seat = new Seat();
        seat.setSeatNumber("A1");

        booking = new Booking();
        booking.setShow(show);
        booking.setSeats(Collections.singletonList(seat));
    }

    @Test
    void testSendMail() {

        System.out.println("\n========== testSendMail START ==========");

        emailService.sendMail(
                "gowsi@gmail.com",
                "Test Subject",
                "Test Body");

        verify(mailSender, times(1))
                .send(any(SimpleMailMessage.class));

        System.out.println("Email Sent Successfully");
        System.out.println("testSendMail PASSED");
    }

    @Test
    void testSendResetPasswordMail() {

        System.out.println("\n========== testSendResetPasswordMail START ==========");

        emailService.sendResetPasswordMail(user, "abc123");

        verify(mailSender, times(1))
                .send(any(SimpleMailMessage.class));

        System.out.println("Reset Password Email Sent");
        System.out.println("testSendResetPasswordMail PASSED");
    }

    @Test
    void testSendBookingConfirmation() {

        System.out.println("\n========== testSendBookingConfirmation START ==========");

        emailService.sendBookingConfirmation(user, booking);

        verify(mailSender, times(1))
                .send(any(SimpleMailMessage.class));

        System.out.println("Booking Confirmation Email Sent");
        System.out.println("testSendBookingConfirmation PASSED");
    }

    @Test
    void testSendCancellationMail() {

        System.out.println("\n========== testSendCancellationMail START ==========");

        emailService.sendCancellationMail(user, booking);

        verify(mailSender, times(1))
                .send(any(SimpleMailMessage.class));

        System.out.println("Cancellation Email Sent");
        System.out.println("testSendCancellationMail PASSED");
    }
}