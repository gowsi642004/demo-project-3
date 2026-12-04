
package com.example.demo.Controller;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.mockito.ArgumentCaptor;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;
import com.example.demo.Entity.User;
import com.example.demo.Config.SecurityConfig;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.EmailService;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;


@WebMvcTest(HomeController.class)
@Import(SecurityConfig.class)
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MovieRepository movieRepository;

    @MockBean
    private ShowRepository showRepository;

    @MockBean
    private TheaterRepository theaterRepository;

    @MockBean
    private RoleRepository roleRepository;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private PasswordEncoder passwordEncoder;

    @MockBean
    private EmailService emailService;

    @Test
    @WithMockUser
    void testHome() throws Exception {

        System.out.println("\n========== testHome START ==========");

        when(movieRepository.findAll()).thenReturn(Collections.emptyList());
        when(theaterRepository.findAll()).thenReturn(Collections.emptyList());
        when(showRepository.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(model().attributeExists("movies"))
                .andExpect(model().attributeExists("theaters"))
                .andExpect(model().attributeExists("shows"));

        System.out.println("Home page loaded successfully.");
        System.out.println("testHome PASSED");
        System.out.println("====================================");
    }

    @Test
    @WithMockUser
    void testMovieDetails() throws Exception {

        System.out.println("\n========== testMovieDetails START ==========");

        Movie movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Leo");
        movie.setPosterUrl("poster.jpg");
        movie.setGenre("Action");
        movie.setLanguage("Tamil");
        movie.setRating(4.5);
        movie.setDuration("1h 2M");
        movie.setDescription("Test Movie");
        movie.setLocalDate(LocalDate.now());

        Theater theater = new Theater();
        theater.setId(1L);
        theater.setName("PVR");

        Show show = new Show();
        show.setId(1L);
        show.setMovie(movie);
        show.setTheater(theater);
        show.setShowDate(LocalDate.now());
        show.setShowTime(LocalTime.of(10, 30));
        show.setPrice(200.0);

        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(showRepository.findByMovie(movie)).thenReturn(List.of(show));

        mockMvc.perform(get("/movie/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("movie-details"))
                .andExpect(model().attributeExists("movie"))
                .andExpect(model().attributeExists("shows"));

        System.out.println("Movie details displayed successfully.");
        System.out.println("testMovieDetails PASSED");
        System.out.println("============================================");
    }

    @Test
@WithMockUser
void testSearchMovies() throws Exception {

    System.out.println("\n========== testSearchMovies START ==========");

    Movie movie = new Movie();
    movie.setId(1L);
    movie.setTitle("Leo");

    Theater theater = new Theater();
    theater.setId(1L);
    theater.setName("PVR");

    Show show = new Show();
    show.setMovie(movie);
    show.setTheater(theater);

    when(movieRepository
            .findByTitleContainingIgnoreCaseOrGenreContainingIgnoreCaseOrLanguageContainingIgnoreCase(
                    "Leo", "Leo", "Leo"))
            .thenReturn(List.of(movie));

    when(showRepository.findByTheater_NameContainingIgnoreCase("Leo"))
            .thenReturn(List.of(show));

    when(showRepository.findByShowDate(any(LocalDate.class)))
            .thenReturn(Collections.emptyList());

    mockMvc.perform(get("/searchMovies")
            .param("keyword", "Leo"))
            .andExpect(status().isOk())
            .andExpect(view().name("search-results"))
            .andExpect(model().attributeExists("movies"));

    System.out.println("Search Movies Successful");
    System.out.println("testSearchMovies PASSED");
    System.out.println("===========================================");
}

@Test
@WithMockUser
void testShowMovies() throws Exception {

    System.out.println("\n========== testShowMovies START ==========");

    Movie movie = new Movie();
    movie.setId(1L);
    movie.setTitle("Leo");

    when(movieRepository.findAll()).thenReturn(List.of(movie));

    mockMvc.perform(get("/showMovies"))
            .andExpect(status().isOk())
            .andExpect(view().name("show-movies"))
            .andExpect(model().attributeExists("movies"));

    System.out.println("Show Movies Successful");
    System.out.println("testShowMovies PASSED");
    System.out.println("=========================================");
}



@Test
@WithMockUser
void testRegisterPage() throws Exception {

    System.out.println("\n========== testRegisterPage START ==========");

    mockMvc.perform(get("/register"))
            .andExpect(status().isOk())
            .andExpect(view().name("register"))
            .andExpect(model().attributeExists("user"))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("ROLE_ADMIN")));

    System.out.println("Register Page Loaded Successfully");
    System.out.println("testRegisterPage PASSED");
    System.out.println("============================================");
}

@Test
@WithMockUser
void testSaveUser() throws Exception {

    System.out.println("\n========== testSaveUser START ==========");

    Role role = new Role();
    role.setId(1L);
    role.setName("ROLE_USER");

    User user = new User();
    user.setId(1L);
    user.setName("Gowsi");
    user.setEmail("gowsi@gmail.com");
    user.setPassword("123456");

    when(roleRepository.findByName("ROLE_USER")).thenReturn(role);
    when(passwordEncoder.encode("123456")).thenReturn("encodedPassword");
    when(userRepository.save(any(User.class))).thenReturn(user);

    mockMvc.perform(post("/saveUser")
            .with(csrf())
            .param("name", "Gowsi")
            .param("email", "gowsi@gmail.com")
            .param("password", "123456")
            .param("role", "ROLE_USER"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login"));

    verify(userRepository).save(any(User.class));

    System.out.println("User Saved Successfully");
    System.out.println("testSaveUser PASSED");
    System.out.println("========================================");
}

@Test
@WithMockUser
void testSaveAdminUser() throws Exception {

    Role adminRole = new Role();
    adminRole.setId(2L);
    adminRole.setName("ROLE_ADMIN");

    when(roleRepository.findByName("ROLE_ADMIN")).thenReturn(null);
    when(roleRepository.save(any(Role.class))).thenReturn(adminRole);
    when(passwordEncoder.encode("123456")).thenReturn("encodedPassword");

    mockMvc.perform(post("/saveUser")
            .with(csrf())
            .param("name", "Admin")
            .param("email", "admin@example.com")
            .param("password", "123456")
            .param("phone", "")
            .param("role", "ROLE_ADMIN"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login"));

    ArgumentCaptor<User> savedUser = ArgumentCaptor.forClass(User.class);
    verify(userRepository).save(savedUser.capture());
    assertTrue(savedUser.getValue().getRoles().contains(adminRole));
    verify(roleRepository).save(any(Role.class));
}

@Test
@WithMockUser
void testSaveUserRejectsUnrecognizedRole() throws Exception {

    mockMvc.perform(post("/saveUser")
            .with(csrf())
            .param("name", "Attacker")
            .param("email", "attacker@example.com")
            .param("password", "123456")
            .param("phone", "")
            .param("role", "ROLE_SUPERADMIN"))
            .andExpect(status().isOk())
            .andExpect(view().name("register"))
            .andExpect(model().attributeHasErrors("user"));

    verify(roleRepository, never()).findByName("ROLE_SUPERADMIN");
    verify(userRepository, never()).save(any(User.class));
}

@Test
@WithMockUser(roles = "USER")
void testUserDashboard() throws Exception {
    mockMvc.perform(get("/user/dashboard"))
            .andExpect(status().isOk())
            .andExpect(view().name("user-dashboard"));
}

@Test
@WithMockUser(roles = "ADMIN")
void testAdminCannotOpenUserDashboard() throws Exception {
    mockMvc.perform(get("/user/dashboard"))
            .andExpect(status().isForbidden());
}

@Test
@WithMockUser
void testSaveUserRejectsInvalidData() throws Exception {

    mockMvc.perform(post("/saveUser")
            .with(csrf())
            .param("name", "")
            .param("email", "not-an-email")
            .param("password", "123")
            .param("phone", "")
            .param("role", "ROLE_USER"))
            .andExpect(status().isOk())
            .andExpect(view().name("register"))
            .andExpect(model().attributeHasFieldErrors("user", "name", "email", "password"));

    verify(userRepository, never()).save(any(User.class));
}

@Test
@WithMockUser
void testSaveUserRejectsDuplicateEmail() throws Exception {

    when(userRepository.existsByEmail("gowsi@gmail.com")).thenReturn(true);

    mockMvc.perform(post("/saveUser")
            .with(csrf())
            .param("name", "Gowsi")
            .param("email", "Gowsi@gmail.com")
            .param("password", "123456")
            .param("phone", "")
            .param("role", "ROLE_USER"))
            .andExpect(status().isOk())
            .andExpect(view().name("register"))
            .andExpect(model().attributeHasFieldErrors("user", "email"));

    verify(userRepository, never()).save(any(User.class));
}

@Test
@WithMockUser
void testForgotPasswordPage() throws Exception {

    System.out.println("\n========== testForgotPasswordPage START ==========");

    mockMvc.perform(get("/forgot-password"))
            .andExpect(status().isOk())
            .andExpect(view().name("forgot-password"));

    System.out.println("Forgot Password Page Loaded Successfully");
    System.out.println("testForgotPasswordPage PASSED");
    System.out.println("===============================================");
}

@Test
@WithMockUser
void testForgotPassword() throws Exception {

    System.out.println("\n========== testForgotPassword START ==========");

    User user = new User();
    user.setId(1L);
    user.setName("Gowsi");
    user.setEmail("gowsi@gmail.com");

    when(userRepository.findByEmail("gowsi@gmail.com"))
            .thenReturn(Optional.of(user));

    when(userRepository.save(any(User.class)))
            .thenReturn(user);

    doNothing().when(emailService)
            .sendResetPasswordMail(any(User.class), any(String.class));

    mockMvc.perform(post("/forgot-password")
            .with(csrf())
            .param("email", "gowsi@gmail.com"))
            .andExpect(status().isOk())
            .andExpect(view().name("forgot-password"))
            .andExpect(model().attributeExists("success"));

    verify(emailService).sendResetPasswordMail(any(User.class), any(String.class));

    System.out.println("Forgot Password Email Sent Successfully");
    System.out.println("testForgotPassword PASSED");
    System.out.println("========================================");
}

@Test
@WithMockUser
void testShowResetPassword() throws Exception {

    System.out.println("\n========== testShowResetPassword START ==========");

    User user = new User();
    user.setId(1L);
    user.setEmail("gowsi@gmail.com");
    user.setResetToken("token123");

    when(userRepository.findByResetToken("token123"))
            .thenReturn(Optional.of(user));

    mockMvc.perform(get("/reset-password")
            .param("token", "token123"))
            .andExpect(status().isOk())
            .andExpect(view().name("reset-password"))
            .andExpect(model().attributeExists("token"));

    System.out.println("Reset Password Page Loaded Successfully");
    System.out.println("testShowResetPassword PASSED");
    System.out.println("==============================================");
}

@Test
@WithMockUser
void testResetPassword() throws Exception {

    System.out.println("\n========== testResetPassword START ==========");

    User user = new User();
    user.setId(1L);
    user.setName("Gowsi");
    user.setEmail("gowsi@gmail.com");
    user.setResetToken("token123");

    when(userRepository.findByResetToken("token123"))
            .thenReturn(Optional.of(user));

    when(passwordEncoder.encode("123456"))
            .thenReturn("encodedPassword");

    when(userRepository.save(any(User.class)))
            .thenReturn(user);

    mockMvc.perform(post("/reset-password")
            .with(csrf())
            .param("token", "token123")
            .param("password", "123456"))
            .andExpect(status().isOk())
            .andExpect(view().name("login"))
            .andExpect(model().attributeExists("success"));

    verify(userRepository).save(any(User.class));

    System.out.println("Password Reset Successfully");
    System.out.println("testResetPassword PASSED");
    System.out.println("========================================");
}


}
