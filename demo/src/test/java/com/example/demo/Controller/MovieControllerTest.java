package com.example.demo.Controller;
import static org.mockito.ArgumentMatchers.any;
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
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Service.MovieService;

@WebMvcTest(MovieController.class)
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MovieService movieService;

    @MockBean
    private MovieRepository movieRepository;

    @MockBean
    private ShowRepository showRepository;

        @Test
    @WithMockUser(roles = "ADMIN")
    void testAddMoviePage() throws Exception {

        System.out.println("\n========== testAddMoviePage START ==========");

        mockMvc.perform(get("/admin/addMovie"))
                .andExpect(status().isOk())
                .andExpect(view().name("add-movie"))
                .andExpect(model().attributeExists("movie"));

        System.out.println("Add Movie Page Loaded Successfully");
        System.out.println("testAddMoviePage PASSED");
        System.out.println("============================================");
    }

    @Test
@WithMockUser(roles = "ADMIN")
void testSaveMovie() throws Exception {

    System.out.println("\n========== testSaveMovie START ==========");

    Movie movie = new Movie();
    movie.setId(1L);
    movie.setTitle("Leo");

    when(movieRepository.save(any(Movie.class))).thenReturn(movie);

    mockMvc.perform(post("/admin/saveMovie")
            .with(csrf())
            .param("title", "Leo")
            .param("description", "Action Movie")
            .param("duration", "180")
            .param("language", "Tamil")
            .param("genre", "Action")
            .param("posterUrl", "https://image.jpg")
            .param("localDate", "2026-09-09"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/movies"));

    verify(movieRepository).save(any(Movie.class));

    System.out.println("Movie Saved Successfully");
    System.out.println("testSaveMovie PASSED");
    System.out.println("======================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testUpdateMovie() throws Exception {

    System.out.println("\n========== testUpdateMovie START ==========");

    Movie movie = new Movie();
    movie.setId(1L);
    movie.setTitle("Updated Movie");

    when(movieRepository.save(any(Movie.class))).thenReturn(movie);

    mockMvc.perform(post("/admin/updateMovie")
            .with(csrf())
            .param("id", "1")
            .param("title", "Updated Movie")
            .param("description", "Updated Description")
            .param("duration", "170")
            .param("language", "Tamil")
            .param("genre", "Action")
            .param("posterUrl", "https://image.jpg")
            .param("localDate", "2026-09-09"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/movies"));

    verify(movieRepository).save(any(Movie.class));

    System.out.println("Movie Updated Successfully");
    System.out.println("testUpdateMovie PASSED");
    System.out.println("========================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testMovies() throws Exception {

    System.out.println("\n========== testMovies START ==========");

    Movie movie = new Movie();
    movie.setId(1L);
    movie.setTitle("Leo");

    when(movieRepository.findAll()).thenReturn(List.of(movie));

    mockMvc.perform(get("/admin/movies"))
            .andExpect(status().isOk())
            .andExpect(view().name("movies"))
            .andExpect(model().attributeExists("movies"));

    System.out.println("Movies Page Loaded Successfully");
    System.out.println("testMovies PASSED");
    System.out.println("======================================");
}

@Test
@WithMockUser(roles = "ADMIN")
void testDeleteMovie() throws Exception {

    System.out.println("\n========== testDeleteMovie START ==========");

    mockMvc.perform(get("/admin/deleteMovie/1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/admin/movies"));

    verify(movieRepository).deleteById(1L);

    System.out.println("Movie Deleted Successfully");
    System.out.println("testDeleteMovie PASSED");
    System.out.println("========================================");
}

        @Test
    @WithMockUser(roles = "ADMIN")
    void testEditMovie() throws Exception {

        System.out.println("\n========== testEditMovie START ==========");

        Movie movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Leo");

        when(movieRepository.findById(1L))
                .thenReturn(Optional.of(movie));

        mockMvc.perform(get("/admin/editMovie/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("add-movie"))
                .andExpect(model().attributeExists("movie"));

        System.out.println("Edit Movie Page Loaded Successfully");
        System.out.println("testEditMovie PASSED");
        System.out.println("============================================");
    }



}