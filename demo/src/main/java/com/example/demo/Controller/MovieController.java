package com.example.demo.Controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Entity.Movie;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Service.MovieService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Controller
@RequestMapping("/admin")
@AllArgsConstructor
@Data
public class MovieController {

    private MovieService movieService;
    private MovieRepository movieRepository;
    private ShowRepository showRepository;


     // SHOW ADD MOVIE PAGE
    @GetMapping("/addMovie")
    public String addMoviePage(Model model){

        model.addAttribute("movie", new Movie());
        return "add-movie";
    }

    // SAVE MOVIE
    @PostMapping("/saveMovie")
public String saveMovie(@Valid @ModelAttribute Movie movie,BindingResult result){

    if(result.hasErrors()){ return "add-movie"; }
    movieRepository.save(movie);
    return "redirect:/admin/movies";
}
   
    // SHOW UPDATE FORM
@GetMapping("/editMovie/{id}")
public String editMovie(@PathVariable Long id, Model model){

    Movie movie = movieRepository.findById(id).orElse(null);
    model.addAttribute("movie", movie);
    return "add-movie";
}

    @PostMapping("/updateMovie")
public String updateMovie(@ModelAttribute Movie movie){

    movieRepository.save(movie);
    return "redirect:/admin/movies";
}

// DELETE MOVIE
@GetMapping("/deleteMovie/{id}")
public String deleteMovie(@PathVariable Long id){

    movieRepository.deleteById(id);
    return "redirect:/admin/movies";
}

    // VIEW MOVIES
    @GetMapping("/movies")
    public String movies(Model model){

        model.addAttribute("movies",movieRepository.findAll());
        return "movies";
    }

}

