package com.example.demo.Service.Implementation;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.demo.Dto.Moviedto;
import com.example.demo.Entity.Movie;
import com.example.demo.Repository.MovieRepository;

@ExtendWith(MockitoExtension.class)
class MovieServiceImplTest {

    @Mock
    private MovieRepository movieRepository;

    @InjectMocks
    private MovieServiceImpl movieService;

    private ModelMapper modelMapper;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);

        modelMapper = new ModelMapper();

        movieService = new MovieServiceImpl(modelMapper, movieRepository);
    }

    // ================= Helper Methods =================

    private Movie createMovie() {

        Movie movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Leo");
        movie.setDescription("Action Movie");
        movie.setDuration("170");
        movie.setLanguage("Tamil");
        movie.setGenre("Action");
        movie.setLocalDate(LocalDate.now());
        movie.setPosterUrl("poster.jpg");
        movie.setRating(8.5);

        return movie;
    }

    private Moviedto createMovieDto() {

        Moviedto dto = new Moviedto();
        dto.setId(1L);
        dto.setTitle("Leo");
        dto.setDescription("Action Movie");
        dto.setDuration(170);
        dto.setLanguage("Tamil");

        return dto;
    }

    // ================= Tests =================

    @Test
    void testGetAllMovies() {

        System.out.println("\n========== testGetAllMovies START ==========");

        Movie movie = createMovie();

        when(movieRepository.findAll()).thenReturn(List.of(movie));

        List<Moviedto> result = movieService.getAllMovies();

        assertNotNull(result);
        assertEquals(1, result.size());

        System.out.println("Movies Found : " + result.size());
        System.out.println("testGetAllMovies PASSED");
        System.out.println("============================================");
    }

    @Test
    void testCancelMovie() {

        System.out.println("\n========== testCancelMovie START ==========");

        Movie movie = createMovie();

        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));

        doNothing().when(movieRepository).delete(movie);

        movieService.canellMovie(1L);

        verify(movieRepository, times(1)).delete(movie);

        System.out.println("Movie Deleted Successfully");
        System.out.println("testCancelMovie PASSED");
        System.out.println("===========================================");
    }

    @Test
    void testUpdateMovie() {

        System.out.println("\n========== testUpdateMovie START ==========");

        Movie movie = createMovie();

        Movie updatedMovie = createMovie();
        updatedMovie.setTitle("GOAT");

        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(movieRepository.save(any(Movie.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Moviedto result = movieService.updateMovie(1L, updatedMovie);

        assertNotNull(result);
        assertEquals("GOAT", result.getTitle());

        System.out.println("Movie Updated Successfully");
        System.out.println("testUpdateMovie PASSED");
        System.out.println("===========================================");
    }

    @Test
    void testSearchMovies() {

        System.out.println("\n========== testSearchMovies START ==========");

        Movie movie = createMovie();

        when(movieRepository
                .findByTitleContainingIgnoreCaseOrGenreContainingIgnoreCaseOrLanguageContainingIgnoreCase(
                        "Leo", "Action", "Leo"))
                .thenReturn(List.of(movie));

        List<Moviedto> result =
                movieService.Searchmovies(LocalDate.now(), "Action", "Leo");

        assertEquals(1, result.size());

        System.out.println("Movies Found : " + result.size());
        System.out.println("testSearchMovies PASSED");
        System.out.println("============================================");
    }

    @Test
    void testAddMovies() {

        System.out.println("\n========== testAddMovies START ==========");

        Moviedto dto = createMovieDto();

        Movie movie = createMovie();

        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(movieRepository.save(any(Movie.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Moviedto result = movieService.addMovies(dto);

        assertNotNull(result);
        assertEquals("Leo", result.getTitle());

        System.out.println("Movie Added Successfully");
        System.out.println("testAddMovies PASSED");
        System.out.println("==========================================");
    }
}