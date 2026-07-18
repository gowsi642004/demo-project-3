
package com.example.demo.Controller;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MovieRepository movieRepository;

    @MockBean
    private TheaterRepository theaterRepository;

    @MockBean
    private ShowRepository showRepository;

    @MockBean
    private SeatRepository seatRepository;

    @Test
    @WithMockUser(roles = "ADMIN")
    void testDashboard() throws Exception {

        System.out.println("\n========== testDashboard START ==========");

        when(movieRepository.count()).thenReturn(5L);
        when(theaterRepository.count()).thenReturn(2L);
        when(showRepository.count()).thenReturn(10L);
        when(seatRepository.count()).thenReturn(100L);

        when(movieRepository.findAll()).thenReturn(Collections.emptyList());
        when(showRepository.findAll()).thenReturn(Collections.emptyList());
        when(theaterRepository.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin-dashboard"))
                .andExpect(model().attributeExists("movieCount"))
                .andExpect(model().attributeExists("theaterCount"))
                .andExpect(model().attributeExists("showCount"))
                .andExpect(model().attributeExists("SeatCount"))
                .andExpect(model().attributeExists("movies"))
                .andExpect(model().attributeExists("recentMovies"))
                .andExpect(model().attributeExists("recentShows"))
                .andExpect(model().attributeExists("recentTheaters"));

        System.out.println("Dashboard loaded successfully.");
        System.out.println("testDashboard PASSED");
        System.out.println("=========================================");
    }
}
