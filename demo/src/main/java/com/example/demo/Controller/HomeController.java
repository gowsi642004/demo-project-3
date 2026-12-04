package com.example.demo.Controller;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.User;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.EmailService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class HomeController {

    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final TheaterRepository theaterRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute( "movies", movieRepository.findAll() );
        model.addAttribute("theaters", theaterRepository.findAll() );
        model.addAttribute("shows", showRepository.findAll() );
        return "home";
    }

    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "user-dashboard";
    }

    @GetMapping("/movie/{id}")
public String movieDetails( @PathVariable Long id, Model model) {

    Movie movie = movieRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("user", "movie", "movie name"));
    List<Show> shows = showRepository.findByMovie(movie);

    model.addAttribute("movie", movie);
    model.addAttribute("shows", shows);

    return "movie-details";
}


@GetMapping("/searchMovies")
public String searchMovies(@RequestParam("keyword") String keyword, Model model) {

    Set<Movie> movieSet = new HashSet<>();

    movieSet.addAll(movieRepository.findByTitleContainingIgnoreCaseOrGenreContainingIgnoreCaseOrLanguageContainingIgnoreCase(
                    keyword, keyword, keyword));

    List<Show> theaterShows = showRepository.findByTheater_NameContainingIgnoreCase(keyword);

    for (Show show : theaterShows) {
        movieSet.add(show.getMovie());
    }
    try { LocalDate date = LocalDate.parse(keyword);

        List<Show> dateShows =  showRepository.findByShowDate(date);

        for (Show show : dateShows) {
            movieSet.add(show.getMovie());
        }

    } catch (Exception e) {

        // Ignore if keyword is not a date

    }

    System.out.println("Final Movies = " + movieSet.size());
    model.addAttribute("movies", new ArrayList<>(movieSet));

    return "search-results";
}


@GetMapping("/showMovies")
public String showMovies(Model model) {

    List<Movie> movies = movieRepository.findAll();
    model.addAttribute("movies", movies);
    return "show-movies";
    
}

        @GetMapping("/login")
public String login() {

    return "login";
}

   @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/saveUser")
     public String saveUser(@Valid @ModelAttribute("user") User user,
                            BindingResult bindingResult,
                            @RequestParam(required = false) String role,
                            RedirectAttributes redirectAttributes,
                            Model model) {

         if (bindingResult.hasErrors()) {
             return "register";
         }

         String email = user.getEmail().trim().toLowerCase();
         if (userRepository.existsByEmail(email)) {
             bindingResult.rejectValue("email", "email.exists", "An account with this email already exists");
             return "register";
         }

         if (!"ROLE_USER".equals(role) && !"ROLE_ADMIN".equals(role)) {
             bindingResult.reject("role.invalid", "Select a valid account role");
             model.addAttribute("selectedRole", role);
             return "register";
         }

         Role userRole = roleRepository.findByName(role);
         if (userRole == null) {
             userRole = new Role();
             userRole.setName(role);
             userRole = roleRepository.save(userRole);
         }

         user.setName(user.getName().trim());
         user.setEmail(email);
         user.setPhone(user.getPhone() == null ? "" : user.getPhone().trim());
         user.getRoles().clear();
         user.getRoles().add(userRole);
         user.setPassword(passwordEncoder.encode(user.getPassword()));

         userRepository.save(user);
         redirectAttributes.addFlashAttribute("success", "Account created successfully. Please login.");
         return "redirect:/login";
     }

    @GetMapping("/forgot-password")
public String forgotPasswordPage() {
    return "forgot-password";
}

@PostMapping("/forgot-password")
public String forgotPassword(@RequestParam String email, Model model) {

       System.out.println("Forgot password called");
    System.out.println("Email: " + email);                            

    Optional<User> optionalUser = userRepository.findByEmail(email);

    System.out.println(optionalUser.isPresent());

    if (optionalUser.isEmpty()) {

        model.addAttribute("error", "Email not found");

        return "forgot-password";
    }

    User user = optionalUser.get();

    String token = java.util.UUID.randomUUID().toString();

    user.setResetToken(token);

    userRepository.save(user);

    emailService.sendResetPasswordMail(user, token);

    model.addAttribute("success", "Password reset link has been sent to your email.");

    return "forgot-password";
}

@GetMapping("/reset-password")
public String showResetPassword(@RequestParam String token,
                                Model model) {

    Optional<User> optionalUser =
            userRepository.findByResetToken(token);

    if (optionalUser.isEmpty()) {

        model.addAttribute("error",
                "Invalid reset link.");

        return "login";
    }

    model.addAttribute("token", token);

    return "reset-password";
}

@PostMapping("/reset-password")
public String resetPassword(@RequestParam String token,
                            @RequestParam String password,
                            Model model) {

    Optional<User> optionalUser =
            userRepository.findByResetToken(token);

    if (optionalUser.isEmpty()) {

        model.addAttribute("error",
                "Invalid reset link.");

        return "login";
    }

    User user = optionalUser.get();

    user.setPassword(passwordEncoder.encode(password));

    user.setResetToken(null);

    userRepository.save(user);

    model.addAttribute("success",
            "Password changed successfully. Please login.");

    return "login";
}

}
