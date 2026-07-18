
package com.example.demo.Service.Implementation;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.demo.Dto.Seatdto;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;

@ExtendWith(MockitoExtension.class)
class SeatServiceImplTest {

    @Mock
    private SeatRepository seatRepository;

    @Mock
    private ShowRepository showRepository;

    @Mock
    private TheaterRepository theaterRepository;

    private SeatServiceImpl seatService;

    private Seat seat;
    private Seatdto seatDto;

    @BeforeEach
    void setUp() {

        seatService = new SeatServiceImpl(
                new ModelMapper(),
                seatRepository,
                showRepository,
                theaterRepository);

        seat = new Seat();
        seat.setId(1L);
        seat.setSeatNumber("A1");
        seat.setSeatStatus(SeatStatus.AVAILABLE);

        seatDto = new Seatdto();
        seatDto.setId(1L);
        seatDto.setSeatNumber("A1");
        seatDto.setSeatstatus(SeatStatus.AVAILABLE);
    }

    @Test
    void testSaveSeat() {

        System.out.println("\n========== testSaveSeat START ==========");

        when(seatRepository.save(any(Seat.class))).thenReturn(seat);

        Seatdto result = seatService.saveSeat(seatDto);

        assertNotNull(result);
        assertEquals("A1", result.getSeatNumber());

        System.out.println("Seat Saved Successfully");
        System.out.println("testSaveSeat PASSED");
        System.out.println("========================================");
    }

    @Test
    void testGetSeatById() {

        System.out.println("\n========== testGetSeatById START ==========");

        when(seatRepository.findById(1L)).thenReturn(Optional.of(seat));

        Seatdto result = seatService.getSeatById(1L);

        assertNotNull(result);
        assertEquals("A1", result.getSeatNumber());

        System.out.println("Seat Found Successfully");
        System.out.println("testGetSeatById PASSED");
        System.out.println("==========================================");
    }

    @Test
    void testGetAllSeats() {

        System.out.println("\n========== testGetAllSeats START ==========");

        when(seatRepository.findAll()).thenReturn(List.of(seat));

        List<Seatdto> result = seatService.getAllSeats();

        assertEquals(1, result.size());

        System.out.println("Seats Found : " + result.size());
        System.out.println("testGetAllSeats PASSED");
        System.out.println("===========================================");
    }

    @Test
    void testUpdateSeat() {

        System.out.println("\n========== testUpdateSeat START ==========");

        when(seatRepository.findById(1L)).thenReturn(Optional.of(seat));
        when(seatRepository.save(any(Seat.class))).thenReturn(seat);

        Seatdto result = seatService.updateSeat(seatDto);

        assertNotNull(result);
        assertEquals("A1", result.getSeatNumber());

        System.out.println("Seat Updated Successfully");
        System.out.println("testUpdateSeat PASSED");
        System.out.println("==========================================");
    }

    @Test
    void testDeleteSeat() {

        System.out.println("\n========== testDeleteSeat START ==========");

        when(seatRepository.findById(1L)).thenReturn(Optional.of(seat));

        seatService.deleteSeat(1L);

        verify(seatRepository).delete(seat);

        System.out.println("Seat Deleted Successfully");
        System.out.println("testDeleteSeat PASSED");
        System.out.println("==========================================");
    }

    @Test
    void testGetTotalSeats() {

        System.out.println("\n========== testGetTotalSeats START ==========");

        when(seatRepository.countByTheaterId(1L)).thenReturn(100L);

        long count = seatService.getTotalSeats(1L);

        assertEquals(100L, count);

        System.out.println("Total Seats : " + count);
        System.out.println("testGetTotalSeats PASSED");
        System.out.println("============================================");
    }

    @Test
    void testGetAvailableSeats() {

        System.out.println("\n========== testGetAvailableSeats START ==========");

        when(seatRepository.countByTheaterIdAndSeatStatus(1L, SeatStatus.AVAILABLE))
                .thenReturn(80L);

        long count = seatService.getAvailableSeats(1L);

        assertEquals(80L, count);

        System.out.println("Available Seats : " + count);
        System.out.println("testGetAvailableSeats PASSED");
        System.out.println("================================================");
    }

    @Test
    void testGetCancelledSeats() {

        System.out.println("\n========== testGetCancelledSeats START ==========");

        when(seatRepository.countByTheaterIdAndSeatStatus(1L, SeatStatus.CANCELLED))
                .thenReturn(20L);

        long count = seatService.getCancelledSeats(1L);

        assertEquals(20L, count);

        System.out.println("Cancelled Seats : " + count);
        System.out.println("testGetCancelledSeats PASSED");
        System.out.println("================================================");
    }
}
