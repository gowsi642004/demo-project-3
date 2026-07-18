package com.example.demo.Service.Implementation;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.BookingStatus;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.User;
import com.example.demo.Repository.BookingRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.BookingService;
import com.example.demo.Service.EmailService;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class BookingServiceImpl implements BookingService {

     private final  ModelMapper modelMapper;
    private final ShowRepository showRepository;
    private final TheaterRepository theaterRepository;
    private final UserRepository userRepository;
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;
    private final EmailService emailService;


    @Override
    public String bookSeat(Long showId, Long seatId, Long userId) {

        Seat seat = seatRepository.findById(seatId).orElseThrow(() -> new RuntimeException("Seat not found"));

                    if (seat.getSeatStatus() == SeatStatus.BOOKED) {
            return "Seat already booked!";}

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
       
        Show show = showRepository.findById(showId) .orElseThrow(() -> new RuntimeException("Show not found"));

        seat.setSeatStatus(SeatStatus.BOOKED);
        seatRepository.save(seat);

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setShow(show);
        booking.setSeats(Collections.singletonList(seat));
        booking.setBookingTime(LocalDateTime.now());
        booking.setStatus(BookingStatus.CONFIRMED);

        bookingRepository.save(booking);

        emailService.sendBookingConfirmation(user, booking);

        return "Seat booked successfully!";
       
    }
  
    @Override
public void cancelBooking(Long bookingId) {

    Booking booking = bookingRepository.findById(bookingId) .orElseThrow(() -> new RuntimeException("Booking not found"));

    User user = booking.getUser();

    booking.setStatus(BookingStatus.CANCELLED);

    bookingRepository.save(booking);

    emailService.sendCancellationMail(user, booking);
}

    @Override
    public List<Booking> getUserBookings(Long userId) {
        
        return bookingRepository.findByUserId(userId);
    }
  

    


}