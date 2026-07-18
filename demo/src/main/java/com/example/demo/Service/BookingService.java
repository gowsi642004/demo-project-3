package com.example.demo.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Booking;

@Service
public interface BookingService {

      String bookSeat(Long showId, Long seatId, Long userId);

    void cancelBooking(Long bookingId);

    List<Booking> getUserBookings(Long userId);
    
}
