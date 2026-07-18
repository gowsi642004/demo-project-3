
 package com.example.demo.Controller;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.Payment;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.User;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.BookingService;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor

public class BookingController {

    private final BookingService bookingService;
    private final ShowRepository showRepository;
    private final PaymentRepository paymentRepository;
    private final SeatRepository seatRepository;
    private final UserRepository userRepository;
    


    @GetMapping("/bookSeat")
public String bookSeat(@RequestParam Long showId, @RequestParam Long seatId, Authentication authentication, RedirectAttributes redirectAttributes) {

    User user = userRepository.findByEmail(authentication.getName()) .orElseThrow(() -> new RuntimeException("User not found"));

    String result = bookingService.bookSeat(showId, seatId, user.getId());

    redirectAttributes.addFlashAttribute("message", result);

    return "redirect:/shows";
}

  @GetMapping("/bookSeats/{showId}")
public String bookSeatsPage(@PathVariable Long showId, Model model) {

    Show show = showRepository.findById(showId).orElse(null);

    List<Seat> seats = seatRepository.findByShow(show);

    model.addAttribute("show", show);
    model.addAttribute("seats", seats);

    return "book-seats";
}
    

@GetMapping("/myBookings")
public String myBookings(Authentication authentication, Model model) {

    String email = authentication.getName();   // logged-in user's email

    User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

    List<Booking> bookings = bookingService.getUserBookings(user.getId());

    model.addAttribute("bookings", bookings);

    return "my-bookings";
}


@GetMapping("/confirmBooking")
public String confirmBooking( @RequestParam Long showId, @RequestParam Long seatId, Model model) {

    model.addAttribute("showId", showId);
    model.addAttribute("seatId", seatId);

    return "redirect:/payment?showId=" + showId + "&seatId=" + seatId;
}

@PostMapping("/cancelBooking/{id}")
public String cancelBooking(@PathVariable("id") Long bookingId) {

    bookingService.cancelBooking(bookingId);

    return "redirect:/myBookings";
}


@GetMapping("/payment")
public String paymentPage(@RequestParam Long showId, @RequestParam Long seatId, Model model) {

    Show show = showRepository.findById(showId).orElse(null);

    model.addAttribute("amount",  show.getPrice());
    model.addAttribute("showId", showId);
    model.addAttribute("seatId", seatId);

    return "payment";
}

@PostMapping("/pay")
public String pay(@RequestParam Long showId, @RequestParam Long seatId, @RequestParam String paymentMethod,
                Authentication authentication) {

    
    String email = authentication.getName();

User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
Long userId = user.getId();

    bookingService.bookSeat(showId, seatId, userId);
    Show show = showRepository.findById(showId) .orElseThrow(() -> new RuntimeException("Show not found"));

    Payment payment = new Payment();

    payment.setAmount(show.getPrice());
    payment.setPaymentMethod(paymentMethod);
    payment.setPaymentStatus("SUCCESS");
    payment.setPaymentTime(LocalDateTime.now());

    paymentRepository.save(payment);

    return "redirect:/myBookings";
}

}
