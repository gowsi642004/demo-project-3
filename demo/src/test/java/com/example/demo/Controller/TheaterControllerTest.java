
package com.example.demo.Controller;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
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
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Service.TheaterService;

@WebMvcTest(TheaterController.class)
class TheaterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TheaterRepository theaterRepository;

    @MockBean
    private TheaterService theaterService;

    @MockBean
    private ShowRepository showRepository;

    @MockBean
    private SeatRepository seatRepository;

    @Test
@WithMockUser(roles = "ADMIN")
void testAddTheaterPage() throws Exception {

    System.out.println("\n========== testAddTheaterPage START ==========");

    mockMvc.perform(get("/admin/addTheater"))
            .andExpect(status().isOk())
            .andExpect(view().name("add-theater"))
            .andExpect(model().attributeExists("theater"));

    System.out.println("Add Theater Page Loaded Successfully");
    System.out.println("testAddTheaterPage PASSED");
    System.out.println("=============================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testTheaterDetails() throws Exception {

    System.out.println("\n========== testTheaterDetails START ==========");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");

    Movie movie = new Movie();
movie.setId(1L);
movie.setTitle("Leo");

Show show = new Show();
show.setId(1L);
show.setMovie(movie);
show.setTheater(theater);

    Seat seat = new Seat();
    seat.setId(1L);
    seat.setSeatNumber("A1");
    seat.setSeatStatus(SeatStatus.AVAILABLE);
    seat.setTheater(theater);

    when(theaterRepository.findById(1L)).thenReturn(Optional.of(theater));
    when(showRepository.findByTheaterId(1L)).thenReturn(List.of(show));
    when(seatRepository.findByTheaterId(1L)).thenReturn(List.of(seat));

    mockMvc.perform(get("/admin/theaterDetails/1"))
            .andExpect(status().isOk())
            .andExpect(view().name("theater-details"))
            .andExpect(model().attributeExists("theater"))
            .andExpect(model().attributeExists("shows"))
            .andExpect(model().attributeExists("seats"));

    System.out.println("Theater Details Loaded Successfully");
    System.out.println("testTheaterDetails PASSED");
    System.out.println("=============================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testSaveTheater() throws Exception {

    System.out.println("\n========== testSaveTheater START ==========");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");
    theater.setTotalRows(2);
    theater.setSeatsPerRow(2);

    when(theaterRepository.save(any(Theater.class))).thenReturn(theater);

    mockMvc.perform(post("/admin/saveTheater")
            .with(csrf())
            .flashAttr("theater", theater))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/theaters"));

    verify(theaterRepository).save(any(Theater.class));
    verify(seatRepository, atLeastOnce()).save(any(Seat.class));

    System.out.println("Theater Saved Successfully");
    System.out.println("testSaveTheater PASSED");
    System.out.println("=============================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testTheaters() throws Exception {

    System.out.println("\n========== testTheaters START ==========");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");

    when(theaterService.getAllTheaters()).thenReturn(List.of(theater));

    mockMvc.perform(get("/admin/theaters"))
            .andExpect(status().isOk())
            .andExpect(view().name("theaters"))
            .andExpect(model().attributeExists("theaters"));

    System.out.println("Theaters Page Loaded Successfully");
    System.out.println("testTheaters PASSED");
    System.out.println("=========================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testEditTheater() throws Exception {

    System.out.println("\n========== testEditTheater START ==========");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");

    when(theaterRepository.findById(1L)).thenReturn(Optional.of(theater));

    mockMvc.perform(get("/admin/editTheater/1"))
            .andExpect(status().isOk())
            .andExpect(view().name("add-theater"))
            .andExpect(model().attributeExists("theater"));

    System.out.println("Edit Theater Page Loaded Successfully");
    System.out.println("testEditTheater PASSED");
    System.out.println("==============================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testUpdateTheater() throws Exception {

    System.out.println("\n========== testUpdateTheater START ==========");

    mockMvc.perform(post("/admin/updateTheater")
            .with(csrf())
            .param("id", "1")
            .param("name", "Ganesh Theater"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/theaters"));

    verify(theaterRepository).save(any(Theater.class));

    System.out.println("Theater Updated Successfully");
    System.out.println("testUpdateTheater PASSED");
    System.out.println("==============================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testDeleteTheater() throws Exception {

    System.out.println("\n========== testDeleteTheater START ==========");

    mockMvc.perform(get("/admin/deleteTheater/1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/theaters"));

    verify(theaterRepository).deleteById(1L);

    System.out.println("Theater Deleted Successfully");
    System.out.println("testDeleteTheater PASSED");
    System.out.println("==============================================");
}


}

