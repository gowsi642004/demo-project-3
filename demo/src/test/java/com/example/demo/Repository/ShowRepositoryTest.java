package com.example.demo.Repository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Status;
import com.example.demo.Entity.Theater;

@DataJpaTest
class ShowRepositoryTest {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    private Show createShow() {

    Movie movie = new Movie();
    movie.setTitle("Leo");
    movie.setRating(8.5);
    movie.setPosterUrl("poster");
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
void testFindByTheaterId() {

    System.out.println("\n========== testFindByTheaterId START ==========");

    Show show = createShow();

    List<Show> result = showRepository.findByTheaterId(show.getTheater().getId());

    System.out.println("Shows Found : " + result.size());

    assertFalse(result.isEmpty());

    System.out.println("testFindByTheaterId PASSED");
}

@Test
@DisplayName("Find Show By Movie")
void testFindByMovie() {

    System.out.println("\n========== testFindByMovie START ==========");

    Show show = createShow();

    List<Show> result = showRepository.findByMovie(show.getMovie());

    System.out.println("Shows Found : " + result.size());

    assertFalse(result.isEmpty());
    assertEquals(1, result.size());

    System.out.println("testFindByMovie PASSED");
    System.out.println("===========================================");
}

@Test
@DisplayName("Find Show By Theater")
void testFindByTheater() {

    System.out.println("\n========== testFindByTheater START ==========");

    Show show = createShow();

    List<Show> result = showRepository.findByTheater(show.getTheater());

    System.out.println("Shows Found : " + result.size());

    assertFalse(result.isEmpty());
    assertEquals(1, result.size());

    System.out.println("testFindByTheater PASSED");
    System.out.println("=============================================");
}

@Test
@DisplayName("Find Show By Show Date")
void testFindByShowDate() {

    System.out.println("\n========== testFindByShowDate START ==========");

    Show show = createShow();

    List<Show> result = showRepository.findByShowDate(show.getShowDate());

    System.out.println("Shows Found : " + result.size());

    assertFalse(result.isEmpty());
    assertEquals(1, result.size());

    System.out.println("testFindByShowDate PASSED");
    System.out.println("==============================================");
}

@Test
@DisplayName("Find Show By Movie Title And Status")
void testFindByMovieTitleAndShowStatus() {

    System.out.println("\n========== testFindByMovieTitleAndShowStatus START ==========");

    Show show = createShow();

    List<Show> result = showRepository.findByMovie_TitleAndShowStatus(
            show.getMovie().getTitle(),
            Status.AVAILABLE);

    System.out.println("Shows Found : " + result.size());

    assertFalse(result.isEmpty());
    assertEquals(1, result.size());

    System.out.println("testFindByMovieTitleAndShowStatus PASSED");
    System.out.println("=============================================================");
}

@Test
@DisplayName("Find Show By Theater Name")
void testFindByTheaterNameContainingIgnoreCase() {

    System.out.println("\n========== testFindByTheaterName START ==========");

    Show show = createShow();

    List<Show> result =
            showRepository.findByTheater_NameContainingIgnoreCase("PVR");

    System.out.println("Shows Found : " + result.size());

    assertFalse(result.isEmpty());
    assertEquals(1, result.size());

    System.out.println("testFindByTheaterName PASSED");
    System.out.println("===============================================");
}

}