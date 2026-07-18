
package com.example.demo.Controller;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.BookingStatus;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Payment;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;
import com.example.demo.Entity.User;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.BookingService;

@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookingService bookingService;

    @MockBean
    private ShowRepository showRepository;

    @MockBean
    private PaymentRepository paymentRepository;

    @MockBean
    private SeatRepository seatRepository;

    @MockBean
    private UserRepository userRepository;

    @Test
    @WithMockUser(username = "gowsi@gmail.com")
    void testBookSeat() throws Exception {

        System.out.println("\n========== testBookSeat START ==========");

        User user = new User();
        user.setId(1L);
        user.setEmail("gowsi@gmail.com");

        when(userRepository.findByEmail("gowsi@gmail.com"))
                .thenReturn(Optional.of(user));

        when(bookingService.bookSeat(1L, 1L, 1L))
                .thenReturn("Seat booked successfully!");

        mockMvc.perform(get("/bookSeat")
                .param("showId", "1")
                .param("seatId", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/shows"));

        System.out.println("Seat Booked Successfully");
        System.out.println("testBookSeat PASSED");
        System.out.println("=======================================");
    }

    @Test
    @WithMockUser
    void testBookSeatsPage() throws Exception {

        System.out.println("\n========== testBookSeatsPage START ==========");

        Show show = new Show();
        show.setId(1L);

        Seat seat = new Seat();
        seat.setId(1L);
        seat.setShow(show);

        when(showRepository.findById(1L))
                .thenReturn(Optional.of(show));

        when(seatRepository.findByShow(show))
                .thenReturn(List.of(seat));

        mockMvc.perform(get("/bookSeats/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("book-seats"))
                .andExpect(model().attributeExists("show"))
                .andExpect(model().attributeExists("seats"));

        System.out.println("Book Seats Page Loaded Successfully");
        System.out.println("testBookSeatsPage PASSED");
        System.out.println("============================================");
    }


@Test
@WithMockUser
void testConfirmBooking() throws Exception {

    System.out.println("\n========== testConfirmBooking START ==========");

    mockMvc.perform(get("/confirmBooking")
            .param("showId", "1")
            .param("seatId", "1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/payment?showId=1&seatId=1"));

    System.out.println("Confirm Booking Redirect Successful");
    System.out.println("testConfirmBooking PASSED");
    System.out.println("==============================================");
}

@Test
@WithMockUser
void testCancelBooking() throws Exception {

    System.out.println("\n========== testCancelBooking START ==========");

    mockMvc.perform(post("/cancelBooking/1")
            .with(csrf()))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/myBookings"));

    verify(bookingService).cancelBooking(1L);

    System.out.println("Booking Cancelled Successfully");
    System.out.println("testCancelBooking PASSED");
    System.out.println("==========================================");
}

@Test
@WithMockUser(username = "gowsi@gmail.com")
void testMyBookings() throws Exception {

    System.out.println("\n========== testMyBookings START ==========");

    User user = new User();
    user.setId(1L);
    user.setEmail("gowsi@gmail.com");

    Movie movie = new Movie();
    movie.setTitle("Leo");

    Theater theater = new Theater();
    theater.setName("Ganesh Theater");

    Show show = new Show();
    show.setMovie(movie);
    show.setTheater(theater);
    show.setShowDate(LocalDate.now());
    show.setShowTime(LocalTime.of(10, 30));

    Seat seat = new Seat();
    seat.setSeatNumber("A1");

    Booking booking = new Booking();
    booking.setId(1L);
    booking.setShow(show);
    booking.setSeats(List.of(seat));
    booking.setStatus(BookingStatus.CONFIRMED);

    when(userRepository.findByEmail("gowsi@gmail.com"))
            .thenReturn(Optional.of(user));

    when(bookingService.getUserBookings(1L))
            .thenReturn(List.of(booking));

    mockMvc.perform(get("/myBookings"))
            .andExpect(status().isOk())
            .andExpect(view().name("my-bookings"))
            .andExpect(model().attributeExists("bookings"));

    System.out.println("My Bookings Loaded Successfully");
    System.out.println("testMyBookings PASSED");
    System.out.println("=========================================");
}

@Test
@WithMockUser
void testPaymentPage() throws Exception {

    System.out.println("\n========== testPaymentPage START ==========");

    Show show = new Show();
    show.setId(1L);
    show.setPrice(250.0);

    when(showRepository.findById(1L))
            .thenReturn(Optional.of(show));

    mockMvc.perform(get("/payment")
            .param("showId", "1")
            .param("seatId", "1"))
            .andExpect(status().isOk())
            .andExpect(view().name("payment"))
            .andExpect(model().attributeExists("amount"))
            .andExpect(model().attributeExists("showId"))
            .andExpect(model().attributeExists("seatId"));

    System.out.println("Payment Page Loaded Successfully");
    System.out.println("testPaymentPage PASSED");
    System.out.println("==========================================");
}

@Test
@WithMockUser(username = "gowsi@gmail.com")
void testPay() throws Exception {

    System.out.println("\n========== testPay START ==========");

    User user = new User();
    user.setId(1L);
    user.setEmail("gowsi@gmail.com");

    Show show = new Show();
    show.setId(1L);
    show.setPrice(250.0);

    when(userRepository.findByEmail("gowsi@gmail.com"))
            .thenReturn(Optional.of(user));

    when(showRepository.findById(1L))
            .thenReturn(Optional.of(show));

    mockMvc.perform(post("/pay")
            .with(csrf())
            .param("showId", "1")
            .param("seatId", "1")
            .param("paymentMethod", "UPI"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/myBookings"));

    verify(bookingService).bookSeat(1L, 1L, 1L);
    verify(paymentRepository).save(any(Payment.class));

    System.out.println("Payment Successful");
    System.out.println("testPay PASSED");
    System.out.println("=================================");
}

}
