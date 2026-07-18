
package com.example.demo.Controller;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;
import com.example.demo.Repository.BookingRepository;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;

@WebMvcTest(ShowController.class)
class ShowControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ShowRepository showRepository;

    @MockBean
    private MovieRepository movieRepository;

    @MockBean
    private TheaterRepository theaterRepository;

    @MockBean
    private SeatRepository seatRepository;

    @MockBean
    private BookingRepository bookingRepository;

    @Test
@WithMockUser(roles = "ADMIN")
void testAddShowPage() throws Exception {

    System.out.println("\n========== testAddShowPage START ==========");

    when(movieRepository.findAll()).thenReturn(List.of(new Movie()));
    when(theaterRepository.findAll()).thenReturn(List.of(new Theater()));

    mockMvc.perform(get("/admin/addShow"))
            .andExpect(status().isOk())
            .andExpect(view().name("add-show"))
            .andExpect(model().attributeExists("show"))
            .andExpect(model().attributeExists("movies"))
            .andExpect(model().attributeExists("theaters"));

    System.out.println("Add Show Page Loaded Successfully");
    System.out.println("testAddShowPage PASSED");
    System.out.println("==========================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testSaveShow() throws Exception {

    System.out.println("\n========== testSaveShow START ==========");

    Theater theater = new Theater();
    theater.setId(1L);

    Show show = new Show();
    show.setId(1L);
    show.setTheater(theater);

    Seat seat = new Seat();
    seat.setSeatNumber("A1");
    seat.setSeatStatus(SeatStatus.AVAILABLE);
    seat.setTheater(theater);

    when(showRepository.save(any(Show.class))).thenReturn(show);
    when(seatRepository.findByTheater(any(Theater.class)))
            .thenReturn(List.of(seat));

    mockMvc.perform(post("/admin/saveShow")
            .with(csrf())
            .flashAttr("show", show))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/shows"));

    verify(showRepository).save(any(Show.class));
    verify(seatRepository, atLeastOnce()).save(any(Seat.class));

    System.out.println("Show Saved Successfully");
    System.out.println("testSaveShow PASSED");
    System.out.println("========================================");
}


@Test
@WithMockUser(roles = "ADMIN")
void testShows() throws Exception {

    System.out.println("\n========== testShows START ==========");

    Movie movie = new Movie();
    movie.setId(1L);
    movie.setTitle("Leo");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");

    Show show = new Show();
    show.setId(1L);
    show.setMovie(movie);
    show.setTheater(theater);
    show.setShowDate(LocalDate.now());
    show.setShowTime(LocalTime.of(10, 30));
    show.setPrice(200.0);

    when(showRepository.findAll()).thenReturn(List.of(show));

    mockMvc.perform(get("/admin/shows"))
            .andExpect(status().isOk())
            .andExpect(view().name("shows"))
            .andExpect(model().attributeExists("shows"));

    System.out.println("Shows Page Loaded Successfully");
    System.out.println("testShows PASSED");
    System.out.println("======================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testEditShow() throws Exception {

    System.out.println("\n========== testEditShow START ==========");

    Movie movie = new Movie();
    movie.setId(1L);
    movie.setTitle("Leo");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");

    Show show = new Show();
    show.setId(1L);
    show.setMovie(movie);
    show.setTheater(theater);

    when(showRepository.findById(1L)).thenReturn(Optional.of(show));
    when(movieRepository.findAll()).thenReturn(List.of(movie));
    when(theaterRepository.findAll()).thenReturn(List.of(theater));

    mockMvc.perform(get("/admin/editShow/1"))
            .andExpect(status().isOk())
            .andExpect(view().name("add-show"))
            .andExpect(model().attributeExists("show"))
            .andExpect(model().attributeExists("movies"))
            .andExpect(model().attributeExists("theaters"));

    System.out.println("Edit Show Page Loaded Successfully");
    System.out.println("testEditShow PASSED");
    System.out.println("========================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testUpdateShow() throws Exception {

    System.out.println("\n========== testUpdateShow START ==========");

    mockMvc.perform(post("/admin/updateShow")
            .with(csrf())
            .param("id", "1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/shows"));

    verify(showRepository).save(any(Show.class));

    System.out.println("Show Updated Successfully");
    System.out.println("testUpdateShow PASSED");
    System.out.println("========================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testDeleteShow() throws Exception {

    System.out.println("\n========== testDeleteShow START ==========");

    mockMvc.perform(get("/admin/deleteShow/1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/shows"));

    verify(showRepository).deleteById(1L);

    System.out.println("Show Deleted Successfully");
    System.out.println("testDeleteShow PASSED");
    System.out.println("========================================");
}

}