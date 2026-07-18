package com.example.demo.Service;
import java.util.stream.Collectors;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.User;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    // Generic Email Method
    public void sendMail(String to, String subject, String body) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }

    public void sendResetPasswordMail(User user, String token) {

    String resetLink = "http://localhost:8081/reset-password?token=" + token;

    String body =
            "Hello " + user.getName() + ",\n\n" +

            "We received a request to reset your password.\n\n" +

            "Click the link below to reset your password:\n" +

            resetLink + "\n\n" +

            "If you didn't request this, you can safely ignore this email.";

    sendMail(
            user.getEmail(),
            "Reset Your Password",
            body
    );
}

    // Booking Confirmation Email
    public void sendBookingConfirmation(User user, Booking booking) {

        String seats = booking.getSeats()
                .stream()
                .map(seat -> seat.getSeatNumber())
                .collect(Collectors.joining(", "));

        String body =
                "Hello " + user.getName() + ",\n\n" +

                "🎉 Your booking has been confirmed successfully.\n\n" +

                "Movie : " + booking.getShow().getMovie().getTitle() + "\n" +

                "Theater : " + booking.getShow().getTheater().getName() + "\n" +

                "Date : " + booking.getShow().getShowDate() + "\n" +

                "Time : " + booking.getShow().getShowTime() + "\n" +

                "Seat(s) : " + seats + "\n" +

                "Amount : ₹" + booking.getShow().getPrice() + "\n\n" +

                "Payment Status : SUCCESS\n" +

                "Booking Status : CONFIRMED\n\n" +

                "Thank you for choosing MovieZone.\n" +

                "Enjoy your movie! 🎬";

        sendMail(
                user.getEmail(),
                "🎟 Movie Ticket Booking Confirmation",
                body
        );
    }

    // Booking Cancellation Email
    public void sendCancellationMail(User user, Booking booking) {

        String seats = booking.getSeats()
                .stream()
                .map(seat -> seat.getSeatNumber())
                .collect(Collectors.joining(", "));

        String body =
                "Hello " + user.getName() + ",\n\n" +

                "Your booking has been cancelled successfully.\n\n" +

                "Movie : " + booking.getShow().getMovie().getTitle() + "\n" +

                "Theater : " + booking.getShow().getTheater().getName() + "\n" +

                "Date : " + booking.getShow().getShowDate() + "\n" +

                "Time : " + booking.getShow().getShowTime() + "\n" +

                "Seat(s) : " + seats + "\n\n" +

                "Your seats are now available for booking again.\n\n" +

                "Thank you for using MovieZone.";

        sendMail(
                user.getEmail(),
                "❌ Movie Ticket Booking Cancelled",
                body
        );
    }
}