
package com.example.demo.Repository;
import com.example.demo.Entity.Movie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepository;

    @Test
    @DisplayName("Find Movies By Local Date")
    void testFindByLocalDate() {

        System.out.println("\n========== testFindByLocalDate START ==========");

        Movie movie = new Movie();
        movie.setTitle("Leo");
        movie.setDescription("Action Movie");
        movie.setGenre("Action");
        movie.setLanguage("Tamil");
        movie.setDuration("2h 45m");
        movie.setPosterUrl("leo.jpg");
        movie.setRating(4.8);
        movie.setLocalDate(LocalDate.of(2025, 7, 10));

        movieRepository.saveAndFlush(movie);

        System.out.println("Movie saved successfully.");

        List<Movie> movies = movieRepository.findByLocalDate(LocalDate.of(2025, 7, 10));

        System.out.println("Movies Found : " + movies.size());

        assertFalse(movies.isEmpty());
        assertEquals("Leo", movies.get(0).getTitle());

        System.out.println("testFindByLocalDate PASSED");
        System.out.println("==============================================");
    }

    @Test
    @DisplayName("Find Movies By Genre")
    void testFindByGenre() {

        System.out.println("\n========== testFindByGenre START ==========");

        Movie movie = new Movie();
        movie.setTitle("Leo");
        movie.setDescription("Action Movie");
        movie.setGenre("Action");
        movie.setLanguage("Tamil");
        movie.setDuration("2h 45m");
        movie.setPosterUrl("leo.jpg");
        movie.setRating(4.8);
        movie.setLocalDate(LocalDate.now());

        movieRepository.saveAndFlush(movie);

        System.out.println("Movie saved successfully.");

        List<Movie> movies = movieRepository.findByGenre("Action");

        System.out.println("Movies Found : " + movies.size());

        assertFalse(movies.isEmpty());
        assertEquals("Action", movies.get(0).getGenre());

        System.out.println("testFindByGenre PASSED");
        System.out.println("===========================================");
    }

    @Test
    @DisplayName("Search Movie By Title, Genre Or Language")
    void testSearchMovie() {

        System.out.println("\n========== testSearchMovie START ==========");

        Movie movie = new Movie();
        movie.setTitle("Leo");
        movie.setDescription("Action Movie");
        movie.setGenre("Action");
        movie.setLanguage("Tamil");
        movie.setDuration("2h 45m");
        movie.setPosterUrl("leo.jpg");
        movie.setRating(4.8);
        movie.setLocalDate(LocalDate.now());

        movieRepository.saveAndFlush(movie);

        System.out.println("Movie saved successfully.");

        List<Movie> movies =
                movieRepository.findByTitleContainingIgnoreCaseOrGenreContainingIgnoreCaseOrLanguageContainingIgnoreCase(
                        "Leo",
                        "Action",
                        "Tamil"
                );

        System.out.println("Movies Found : " + movies.size());

        assertFalse(movies.isEmpty());
        assertEquals("Leo", movies.get(0).getTitle());

        System.out.println("testSearchMovie PASSED");
        System.out.println("===========================================");
    }

}