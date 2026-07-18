package com.example.demo.Service.Implementation;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Seatdto;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Service.SeatService;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor

@Data
public class SeatServiceImpl implements SeatService{

    private final ModelMapper modelMapper;
    private final SeatRepository seatRepository;
    private ShowRepository showRepository;
    private TheaterRepository theaterRepository;

    
    @Override
    public void deleteSeat(Long id) {

        Seat seat = seatRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Seat", "id", id.toString()));
        seatRepository.delete(seat); 
    }

    @Override
    public List<Seatdto> getAllSeats() {

        List<Seat> seats = seatRepository.findAll();
      return seats.stream().map(seat -> modelMapper.map(seat, Seatdto.class)).toList();   
    }

    @Override
    public Seatdto getSeatById(Long id) {

        Seat seat = seatRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Seat", "id", id.toString()));
        return modelMapper.map(seat, Seatdto.class);   
    }

    @Override
    public Seatdto updateSeat(Seatdto seatdto) {

        Seat seat = seatRepository.findById(seatdto.getId()) .orElseThrow(() -> new ResourceNotFoundException("Seat", "id", seatdto.getId().toString()));

        seat.setSeatNumber(seatdto.getSeatNumber());
        seat.setSeatStatus(SeatStatus.AVAILABLE);

        Seat updatedSeat = seatRepository.save(seat);
        return modelMapper.map(updatedSeat, Seatdto.class);
    }

    @Override
    public Seatdto saveSeat(Seatdto seatdto) {

        Seat seat = new Seat();

        seat.setSeatNumber(seatdto.getSeatNumber());
        seat.setSeatStatus(SeatStatus.AVAILABLE);

        Seat savedSeat = seatRepository.save(seat);
        return modelMapper.map(savedSeat, Seatdto.class);
      
    }

    @Override
    public long getAvailableSeats(Long theaterId) {
       
          return seatRepository.countByTheaterIdAndSeatStatus( theaterId, SeatStatus.AVAILABLE);
    }

    @Override
    public long getCancelledSeats(Long theaterId) {

        return seatRepository.countByTheaterIdAndSeatStatus( theaterId, SeatStatus.CANCELLED);
       
    }

    @Override
    public long getTotalSeats(Long theaterId) {
        
        return seatRepository.countByTheaterId(theaterId);
       
    }



 


}

