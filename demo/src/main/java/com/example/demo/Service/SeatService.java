package com.example.demo.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Seatdto;

@Service
public interface SeatService {

    Seatdto saveSeat(Seatdto seatdto);

    Seatdto getSeatById(Long id);

    List<Seatdto> getAllSeats();

    Seatdto updateSeat(Seatdto seatdto);

    void deleteSeat(Long id);

    long getTotalSeats(Long theaterId);

long getAvailableSeats(Long theaterId);

long getCancelledSeats(Long theaterId);
}
