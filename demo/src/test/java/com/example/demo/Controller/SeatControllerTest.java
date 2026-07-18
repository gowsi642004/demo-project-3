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

import com.example.demo.Entity.Seat;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;

@WebMvcTest(SeatController.class)
class SeatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SeatRepository seatRepository;

    @MockBean
    private TheaterRepository theaterRepository;

    @MockBean
    private ShowRepository showRepository;

    @Test
@WithMockUser(roles = "ADMIN")
void testTheaterSeats() throws Exception {

    System.out.println("\n========== testTheaterSeats START ==========");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");

    Seat seat = new Seat();
    seat.setId(1L);
    seat.setSeatNumber("A1");

    when(theaterRepository.findById(1L))
            .thenReturn(Optional.of(theater));

    when(seatRepository.findByTheaterId(1L))
            .thenReturn(List.of(seat));

    mockMvc.perform(get("/admin/theaterSeats/1"))
            .andExpect(status().isOk())
            .andExpect(view().name("seats"))
            .andExpect(model().attributeExists("theater"))
            .andExpect(model().attributeExists("seats"));

    System.out.println("Theater Seats Loaded Successfully");
    System.out.println("testTheaterSeats PASSED");
    System.out.println("==========================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testAddSeat() throws Exception {

    System.out.println("\n========== testAddSeat START ==========");

    when(theaterRepository.findAll()).thenReturn(List.of(new Theater()));

    mockMvc.perform(get("/admin/addSeat"))
            .andExpect(status().isOk())
            .andExpect(view().name("add-seat"))
            .andExpect(model().attributeExists("seat"))
            .andExpect(model().attributeExists("theaters"));

    System.out.println("Add Seat Page Loaded Successfully");
    System.out.println("testAddSeat PASSED");
    System.out.println("=======================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testSaveSeat() throws Exception {

    System.out.println("\n========== testSaveSeat START ==========");

    Theater theater = new Theater();
    theater.setId(1L);

    Seat seat = new Seat();
    seat.setId(1L);
    seat.setSeatNumber("A1");
    seat.setTheater(theater);

    Show show = new Show();
    show.setId(1L);
    show.setTheater(theater);

    when(seatRepository.save(any(Seat.class))).thenReturn(seat);
    when(showRepository.findByTheater(any(Theater.class)))
            .thenReturn(List.of(show));

    mockMvc.perform(post("/admin/saveSeat")
            .with(csrf())
            .flashAttr("seat", seat))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/seats"));

    // verify(seatRepository).save(any(Seat.class));

    verify(seatRepository, atLeastOnce()).save(any(Seat.class));

    System.out.println("Seat Saved Successfully");
    System.out.println("testSaveSeat PASSED");
    System.out.println("======================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testEditSeat() throws Exception {

    System.out.println("\n========== testEditSeat START ==========");

    Seat seat = new Seat();
    seat.setId(1L);
    seat.setSeatNumber("A1");

    when(seatRepository.findById(1L))
            .thenReturn(Optional.of(seat));

    when(theaterRepository.findAll())
            .thenReturn(List.of(new Theater()));

    mockMvc.perform(get("/admin/editSeat/1"))
            .andExpect(status().isOk())
            .andExpect(view().name("add-seat"))
            .andExpect(model().attributeExists("seat"))
            .andExpect(model().attributeExists("theaters"));

    System.out.println("Edit Seat Page Loaded Successfully");
    System.out.println("testEditSeat PASSED");
    System.out.println("========================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testUpdateSeat() throws Exception {

    System.out.println("\n========== testUpdateSeat START ==========");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("Ganesh Theater");

    when(theaterRepository.findById(1L))
            .thenReturn(Optional.of(theater));

    mockMvc.perform(post("/admin/updateSeat")
            .with(csrf())
            .param("id", "1")
            .param("seatNumber", "A1")
            .param("theaterId", "1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/seats"));

    verify(seatRepository).save(any(Seat.class));

    System.out.println("Seat Updated Successfully");
    System.out.println("testUpdateSeat PASSED");
    System.out.println("======================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testDeleteSeat() throws Exception {

    System.out.println("\n========== testDeleteSeat START ==========");

    mockMvc.perform(get("/admin/deleteSeat/1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/seats"));

    verify(seatRepository).deleteById(1L);

    System.out.println("Seat Deleted Successfully");
    System.out.println("testDeleteSeat PASSED");
    System.out.println("======================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testSeats() throws Exception {

    System.out.println("\n========== testSeats START ==========");

    Seat seat = new Seat();
    seat.setId(1L);
    seat.setSeatNumber("A1");

    when(seatRepository.findAll()).thenReturn(List.of(seat));

    mockMvc.perform(get("/admin/seats"))
            .andExpect(status().isOk())
            .andExpect(view().name("seats"))
            .andExpect(model().attributeExists("seats"));

    System.out.println("Seats Page Loaded Successfully");
    System.out.println("testSeats PASSED");
    System.out.println("======================================");
}

}