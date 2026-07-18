package com.example.demo.Service.Implementation;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.demo.Entity.Theater;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;

@ExtendWith(MockitoExtension.class)
class TheaterServiceImplTest {

    @Mock
    private TheaterRepository theaterRepository;

    @Mock
    private ShowRepository showRepository;

    @Mock
    private MovieRepository movieRepository;

    private TheaterServiceImpl theaterService;

    private Theater theater;

    @BeforeEach
    void setUp() {

        theaterService = new TheaterServiceImpl(
                new ModelMapper(),
                theaterRepository,
                showRepository,
                movieRepository);

        theater = new Theater();
        theater.setId(1L);
        theater.setName("PVR");
        theater.setLocation("Chennai");
        theater.setTotalRows(10);
        theater.setSeatsPerRow(20);
    }

    @Test
    void testAddTheater() {

        System.out.println("\n========== testAddTheater START ==========");

        when(theaterRepository.findById(1L)).thenReturn(Optional.empty());
        when(theaterRepository.save(theater)).thenReturn(theater);

        Theater result = theaterService.addTheater(theater);

        assertNotNull(result);
        assertEquals("PVR", result.getName());

        System.out.println("Theater Added Successfully");
        System.out.println("testAddTheater PASSED");
        System.out.println("==========================================");
    }

    @Test
    void testGetAllTheaters() {

        System.out.println("\n========== testGetAllTheaters START ==========");

        when(theaterRepository.findAll()).thenReturn(Arrays.asList(theater));

        List<Theater> theaters = theaterService.getAllTheaters();

        assertEquals(1, theaters.size());

        System.out.println("Theaters Found : " + theaters.size());
        System.out.println("testGetAllTheaters PASSED");
        System.out.println("==============================================");
    }

    @Test
    void testUpdateTheater() {

        System.out.println("\n========== testUpdateTheater START ==========");

        Theater updated = new Theater();
        updated.setId(1L);
        updated.setName("INOX");
        updated.setLocation("Coimbatore");

        when(theaterRepository.findById(1L)).thenReturn(Optional.of(theater));
        when(theaterRepository.save(any(Theater.class))).thenReturn(updated);

        Theater result = theaterService.updateTheater(updated);

        assertNotNull(result);
        assertEquals("INOX", result.getName());

        System.out.println("Theater Updated Successfully");
        System.out.println("testUpdateTheater PASSED");
        System.out.println("============================================");
    }

    @Test
    void testDeleteTheater() {

        System.out.println("\n========== testDeleteTheater START ==========");

        when(theaterRepository.findById(1L)).thenReturn(Optional.of(theater));

        theaterService.deleteTheater(1L);

        verify(theaterRepository).delete(theater);

        System.out.println("Theater Deleted Successfully");
        System.out.println("testDeleteTheater PASSED");
        System.out.println("============================================");
    }
}