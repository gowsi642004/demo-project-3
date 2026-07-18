package com.example.demo.Controller;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Entity.Seat;
import com.example.demo.Entity.Show;
import com.example.demo.Repository.BookingRepository;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Controller
@RequestMapping("/admin")
@AllArgsConstructor
@Data
public class ShowController {

   private ShowRepository showRepository;
    private MovieRepository movieRepository;
    private TheaterRepository theaterRepository;
    private SeatRepository seatRepository;
    private BookingRepository bookingRepository;


    // SHOW ADD PAGE
    @GetMapping("/addShow")
    public String addShowPage(Model model){

        model.addAttribute("show", new Show());
        model.addAttribute("movies", movieRepository.findAll());
        model.addAttribute("theaters", theaterRepository.findAll());

        return "add-show";
    }

    //  SAVE SHOW
    @PostMapping("/saveShow")
public String saveShow(@ModelAttribute Show show) {

    Show savedShow = showRepository.save(show);
    List<Seat> seats =seatRepository.findByTheater(show.getTheater());

    for(Seat seat : seats) {

        Seat newSeat = new Seat();
        newSeat.setSeatNumber(seat.getSeatNumber());
        newSeat.setSeatStatus(seat.getSeatStatus());
        newSeat.setShow(savedShow);
        newSeat.setTheater(savedShow.getTheater());

    seatRepository.save(newSeat);
    }

    return "redirect:/admin/shows";
}


    // VIEW SHOWS
    @GetMapping("/shows")
    public String shows(Model model){

        model.addAttribute("shows", showRepository.findAll());
        return "shows";
    }

    // EDIT SHOW
    @GetMapping("/editShow/{id}")
    public String editShow(@PathVariable Long id, Model model){

        Show show = showRepository.findById(id).orElse(null);

        model.addAttribute("show", show);
        model.addAttribute("movies", movieRepository.findAll());
        model.addAttribute("theaters", theaterRepository.findAll());
        return "add-show";
    }

    // UPDATE SHOW
    @PostMapping("/updateShow")
    public String updateShow(@ModelAttribute Show show){

        showRepository.save(show);
        return "redirect:/admin/shows";
    }

    // DELETE SHOW
    @GetMapping("/deleteShow/{id}")
    public String deleteShow(@PathVariable Long id){

        showRepository.deleteById(id);
        return "redirect:/admin/shows";
    }

}

