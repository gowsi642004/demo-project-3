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
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Service.TheaterService;
import lombok.AllArgsConstructor;
import lombok.Data;

@Controller
@RequestMapping("/admin")
@AllArgsConstructor
@Data
public class TheaterController {

     private TheaterRepository theaterRepository;
     private TheaterService theaterService;
     private ShowRepository showRepository;
     private SeatRepository seatRepository;

    // SHOW ADD THEATER PAGE
    @GetMapping("/addTheater")
    public String addTheaterPage(Model model){

        model.addAttribute("theater", new Theater());
        return "add-theater";
    }

    @GetMapping("/theaterDetails/{id}")
public String theaterDetails(@PathVariable Long id, Model model){

    Theater theater = theaterRepository.findById(id).orElse(null);
    List<Show> shows = showRepository.findByTheaterId(id);
    List<Seat> seats = seatRepository.findByTheaterId(id);
    model.addAttribute("theater", theater);
    model.addAttribute("shows", shows);
    model.addAttribute("seats", seats);
    return "theater-details";
}

    @PostMapping("/saveTheater")
public String saveTheater(@ModelAttribute Theater theater) {

    Theater savedTheater = theaterRepository.save(theater);

    for(int row = 0; row < theater.getTotalRows(); row++) {

        char rowLetter = (char) ('A' + row);

        for(int seat = 1; seat <= theater.getSeatsPerRow(); seat++) {

            Seat newSeat = new Seat();

            newSeat.setSeatNumber(rowLetter + String.valueOf(seat));
            // newSeat.setSeatType( row < 2 ? "VIP" : "REGULAR");
             newSeat.setSeatStatus(SeatStatus.AVAILABLE);
            newSeat.setTheater(savedTheater);
            seatRepository.save(newSeat);
        }
    }

    return "redirect:/admin/theaters";
}

    // VIEW THEATERS
    @GetMapping("/theaters")
public String theaters(Model model){

    List<Theater> theaters = theaterService.getAllTheaters();
    model.addAttribute("theaters", theaters);
    return "theaters";
}
  
    // SHOW UPDATE FORM
@GetMapping("/editTheater/{id}")
public String editTheater(@PathVariable Long id, Model model){

    Theater theater = theaterRepository.findById(id).orElse(null);
    model.addAttribute("theater", theater);
    return "add-theater";
}

@PostMapping("/updateTheater")
public String updateTheater(@ModelAttribute Theater theater){

    theaterRepository.save(theater);
    return "redirect:/admin/theaters";
}

@GetMapping("/deleteTheater/{id}")
public String deleteTheater(@PathVariable Long id){

    theaterRepository.deleteById(id);
    return "redirect:/admin/theaters";
}
    
}
