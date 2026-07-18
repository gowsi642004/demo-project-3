package com.example.demo.Controller;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entity.Seat;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;
import com.example.demo.Repository.SeatRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import lombok.AllArgsConstructor;

@Controller
@RequestMapping("/admin")
@AllArgsConstructor
public class SeatController {

   private SeatRepository seatRepository;
    private TheaterRepository theaterRepository;
    private ShowRepository showRepository;

    @GetMapping("/theaterSeats/{id}")
public String theaterSeats( @PathVariable Long id, Model model){

    Theater theater = theaterRepository.findById(id).orElse(null);
    List<Seat> seats =seatRepository.findByTheaterId(id);
    model.addAttribute("theater", theater);
    model.addAttribute("seats", seats);
    return "seats";
}

    // ADD PAGE
    @GetMapping("/addSeat")
    public String addSeat(Model model){

        model.addAttribute("seat", new Seat());
        model.addAttribute("theaters", theaterRepository.findAll());
        return "add-seat";
    }


@PostMapping("/saveSeat")
public String saveSeat(@ModelAttribute Seat seat){

    Seat savedSeat = seatRepository.save(seat);

    List<Show> shows = showRepository.findByTheater(seat.getTheater());

    for(Show show : shows){

        Seat showSeat = new Seat();
        showSeat.setSeatNumber(savedSeat.getSeatNumber());
        showSeat.setSeatStatus(SeatStatus.AVAILABLE);
        showSeat.setTheater(show.getTheater());
        showSeat.setShow(show);

        seatRepository.save(showSeat);
    }

    return "redirect:/admin/seats";
}

    // EDIT
    @GetMapping("/editSeat/{id}")
    public String editSeat(@PathVariable Long id, Model model){

        Seat seat = seatRepository.findById(id).orElse(null);
        model.addAttribute("seat", seat);
        model.addAttribute("theaters", theaterRepository.findAll());
        return "add-seat";
    }

    // UPDATE
    @PostMapping("/updateSeat")
    public String updateSeat(@ModelAttribute Seat seat, @RequestParam Long theaterId){

         Theater theater = theaterRepository.findById(theaterId).orElseThrow(() -> new RuntimeException("Theater not found"));
          seat.setTheater(theater);
          seatRepository.save(seat);

        return "redirect:/admin/seats";
    }

    // DELETE
    @GetMapping("/deleteSeat/{id}")
    public String deleteSeat(@PathVariable Long id){

        seatRepository.deleteById(id);
        return "redirect:/admin/seats";
    }


    // VIEW SEATS
    @GetMapping("/seats")
    public String seats(Model model){

        model.addAttribute("seats", seatRepository.findAll());
        return "seats";
    }

}
