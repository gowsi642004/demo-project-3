
package com.example.demo.Repository;
import com.example.demo.Entity.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class SeatRepositoryTest {

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ShowRepository showRepository;

    // Helper Method
    private Show createShow() {

        Movie movie = new Movie();
        movie.setTitle("Leo");
        movie.setRating(8.5);
        movie.setPosterUrl("poster.jpg");
        movie.setDuration("2h 30m");
        movie.setGenre("Action");
        movie.setLanguage("Tamil");
        movie.setLocalDate(LocalDate.now());
        movie.setDescription("Test Movie");
        movie = movieRepository.save(movie);

        Theater theater = new Theater();
        theater.setName("PVR");
        theater.setLocation("Chennai");
        theater.setTotalRows(10);
        theater.setSeatsPerRow(10);
        theater = theaterRepository.save(theater);

        Show show = new Show();
        show.setMovie(movie);
        show.setTheater(theater);
        show.setShowDate(LocalDate.now());
        show.setShowTime(LocalTime.of(10, 30));
        show.setPrice(200.0);
        show.setShowStatus(Status.AVAILABLE);

        return showRepository.save(show);
    }

    @Test
    @DisplayName("Find Seats By Show")
    void testFindByShow() {

        System.out.println("\n========== testFindByShow START ==========");

        Show show = createShow();

        Seat seat = new Seat();
        seat.setSeatNumber("A1");
        seat.setShow(show);
        seat.setTheater(show.getTheater());
        seat.setSeatStatus(SeatStatus.AVAILABLE);

        seatRepository.save(seat);

        List<Seat> result = seatRepository.findByShow(show);

        System.out.println("Seats Found : " + result.size());

        assertFalse(result.isEmpty());

        System.out.println("testFindByShow PASSED");
        System.out.println("==========================================");
    }

    @Test
    @DisplayName("Find Seats By Theater Id")
    void testFindByTheaterId() {

        System.out.println("\n========== testFindByTheaterId START ==========");

        Show show = createShow();

        Seat seat = new Seat();
        seat.setSeatNumber("A2");
        seat.setShow(show);
        seat.setTheater(show.getTheater());

        seatRepository.save(seat);

        List<Seat> result = seatRepository.findByTheaterId(show.getTheater().getId());

        System.out.println("Seats Found : " + result.size());

        assertFalse(result.isEmpty());

        System.out.println("testFindByTheaterId PASSED");
        System.out.println("==============================================");
    }

    @Test
    @DisplayName("Find Seats By Theater")
    void testFindByTheater() {

        System.out.println("\n========== testFindByTheater START ==========");

        Show show = createShow();

        Seat seat = new Seat();
        seat.setSeatNumber("A3");
        seat.setShow(show);
        seat.setTheater(show.getTheater());

        seatRepository.save(seat);

        List<Seat> result = seatRepository.findByTheater(show.getTheater());

        System.out.println("Seats Found : " + result.size());

        assertFalse(result.isEmpty());

        System.out.println("testFindByTheater PASSED");
        System.out.println("=============================================");
    }

    @Test
    @DisplayName("Count Seats By Status")
    void testCountBySeatStatus() {

        System.out.println("\n========== testCountBySeatStatus START ==========");

        Show show = createShow();

        Seat seat = new Seat();
        seat.setSeatNumber("A4");
        seat.setShow(show);
        seat.setTheater(show.getTheater());
        seat.setSeatStatus(SeatStatus.BOOKED);

        seatRepository.save(seat);

        long count = seatRepository.countBySeatStatus(SeatStatus.BOOKED);

        System.out.println("Booked Seats : " + count);

        assertEquals(1, count);

        System.out.println("testCountBySeatStatus PASSED");
        System.out.println("=================================================");
    }

    @Test
    @DisplayName("Count Seats By Theater Id And Status")
    void testCountByTheaterIdAndSeatStatus() {

        System.out.println("\n========== testCountByTheaterIdAndSeatStatus START ==========");

        Show show = createShow();

        Seat seat = new Seat();
        seat.setSeatNumber("A5");
        seat.setShow(show);
        seat.setTheater(show.getTheater());
        seat.setSeatStatus(SeatStatus.AVAILABLE);

        seatRepository.save(seat);

        long count = seatRepository.countByTheaterIdAndSeatStatus(
                show.getTheater().getId(),
                SeatStatus.AVAILABLE);

        System.out.println("Available Seats : " + count);

        assertEquals(1, count);

        System.out.println("testCountByTheaterIdAndSeatStatus PASSED");
        System.out.println("==============================================================");
    }

    @Test
    @DisplayName("Count Seats By Theater Id")
    void testCountByTheaterId() {

        System.out.println("\n========== testCountByTheaterId START ==========");

        Show show = createShow();

        Seat seat = new Seat();
        seat.setSeatNumber("A6");
        seat.setShow(show);
        seat.setTheater(show.getTheater());

        seatRepository.save(seat);

        long count = seatRepository.countByTheaterId(show.getTheater().getId());

        System.out.println("Seat Count : " + count);

        assertEquals(1, count);

        System.out.println("testCountByTheaterId PASSED");
        System.out.println("===============================================");
    }
}