package com.example.demo.Service;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Moviedto;
import com.example.demo.Entity.Movie;

@Service
public interface MovieService {

   List< Moviedto > Searchmovies (LocalDate localDate,String genre, String name);

   Moviedto updateMovie(Long movieID, Movie updateMovie);

   void canellMovie(Long movieID);

   List<Moviedto> getAllMovies();

    Moviedto addMovies(Moviedto moviedto);
    
}
