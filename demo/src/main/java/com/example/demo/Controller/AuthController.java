package com.example.demo.Controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final MovieRepository movieRepository;
    private final TheaterRepository theaterRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;


    @GetMapping("/admin/dashboard")
public String dashboard(Model model){

    model.addAttribute("movieCount", movieRepository.count());
    model.addAttribute("theaterCount", theaterRepository.count());
    model.addAttribute("showCount", showRepository.count());
    model.addAttribute("SeatCount", seatRepository.count());
     model.addAttribute("movies", movieRepository.findAll());
     model.addAttribute("recentMovies", movieRepository.findAll());
model.addAttribute("recentShows", showRepository.findAll());
model.addAttribute("recentTheaters", theaterRepository.findAll());
    return "admin-dashboard";
}


  



  


  
    
}
