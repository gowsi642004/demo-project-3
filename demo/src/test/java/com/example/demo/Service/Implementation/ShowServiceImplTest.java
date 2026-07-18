
package com.example.demo.Service.Implementation;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.demo.Dto.Showdto;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Status;
import com.example.demo.Entity.Theater;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;

@ExtendWith(MockitoExtension.class)
class ShowServiceImplTest {

    @Mock
    private ShowRepository showRepository;

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private TheaterRepository theaterRepository;

    private ShowServiceImpl showService;

    private Movie movie;
    private Theater theater;
    private Show show;
    private Showdto showDto;

    @BeforeEach
    void setUp() {

        showService = new ShowServiceImpl(
                new ModelMapper(),
                showRepository,
                movieRepository,
                theaterRepository);

        movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Leo");
        movie.setDescription("Action");
        movie.setDuration("170");
        movie.setLanguage("Tamil");
        movie.setGenre("Action");
        movie.setPosterUrl("poster.jpg");
        movie.setRating(9.0);
        movie.setLocalDate(LocalDate.now());

        theater = new Theater();
        theater.setId(1L);
        theater.setName("PVR");
        theater.setLocation("Chennai");

        show = new Show();
        show.setId(1L);
        show.setMovie(movie);
        show.setTheater(theater);
        show.setShowDate(LocalDate.now());
        show.setShowTime(LocalTime.of(10, 30));
        show.setPrice(200.0);
        show.setShowStatus(Status.AVAILABLE);

        showDto = new Showdto();
        showDto.setId(1L);
        showDto.setMovie(movie);
        showDto.setTheater(theater);
        showDto.setShowDate(LocalDate.now());
        showDto.setShowTime(LocalTime.of(10, 30));
        showDto.setPrice(200.0);
        showDto.setShowStatus("AVAILABLE");
    }

    @Test
    void testAddShow() {

        System.out.println("\n========== testAddShow START ==========");

        when(theaterRepository.findByName("PVR"))
                .thenReturn(Optional.of(theater));

        when(movieRepository.findById(1L))
                .thenReturn(Optional.of(movie));

        when(showRepository.existsById(anyLong()))
                .thenReturn(false);

        when(showRepository.save(any(Show.class)))
                .thenReturn(show);

        Showdto result = showService.addShow(showDto);

        assertNotNull(result);
        assertEquals(200.0, result.getPrice());

        System.out.println("Show Added Successfully");
        System.out.println("testAddShow PASSED");
        System.out.println("=======================================");
    }

    @Test
    void testDeleteShow() {

        System.out.println("\n========== testDeleteShow START ==========");

        when(showRepository.findById(1L))
                .thenReturn(Optional.of(show));

        showService.deleteShow(1L);

        verify(showRepository).delete(show);
        verify(showRepository).save(show);

        System.out.println("Show Deleted Successfully");
        System.out.println("testDeleteShow PASSED");
        System.out.println("==========================================");
    }

    @Test
    void testUpdateShow() {

        System.out.println("\n========== testUpdateShow START ==========");

        when(showRepository.findById(1L))
                .thenReturn(Optional.of(show));

        when(showRepository.save(any(Show.class)))
                .thenReturn(show);

        Showdto result = showService.UpdateShow(showDto);

        assertNotNull(result);
        assertEquals(200.0, result.getPrice());

        System.out.println("Show Updated Successfully");
        System.out.println("testUpdateShow PASSED");
        System.out.println("==========================================");
    }

    @Test
    void testGetActiveShows() {

        System.out.println("\n========== testGetActiveShows START ==========");

        when(showRepository.findByShowStatus(Status.AVAILABLE))
                .thenReturn(List.of(show));

        List<Showdto> result = showService.getActiveShows();

        assertNotNull(result);
        assertEquals(1, result.size());

        System.out.println("Shows Found : " + result.size());
        System.out.println("testGetActiveShows PASSED");
        System.out.println("=============================================");
    }
}
