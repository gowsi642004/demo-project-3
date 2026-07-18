package com.example.demo.Service.Implementation;
import java.time.LocalDate;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Moviedto;
import com.example.demo.Entity.Movie;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Service.MovieService;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class MovieServiceImpl implements MovieService{

    private final ModelMapper modelMapper;
    private MovieRepository movieRepository;


    @Override
    public void canellMovie(Long movieID) {

         Movie movie = movieRepository.findById(movieID).orElseThrow(()-> new ResourceNotFoundException("Admin", "ID", "MovieID"));
        
        movieRepository.delete(movie);
      
    }


    @Override
    public List<Moviedto> getAllMovies() {

      List< Movie> movies =  movieRepository.findAll();

      return movies.stream().map(movie -> modelMapper.map(movie, Moviedto.class)).toList();
      
    }

    @Override
    public Moviedto updateMovie(Long movieID,Movie updateMovie) {

        Movie movie = movieRepository.findById(movieID).orElseThrow(()-> new ResourceNotFoundException("admin", "id", "Movie ID"));

        movie.setId(updateMovie.getId());
        movie.setLanguage(updateMovie.getLanguage());
        movie.setTitle(updateMovie.getTitle());
        movie.setGenre(updateMovie.getGenre());
        movie.setDuration(updateMovie.getDuration());
        movie.setDescription(updateMovie.getDescription());

         movieRepository.save(movie);

         return modelMapper.map(movie, Moviedto.class);

    }

      @Override
    public List<Moviedto> Searchmovies( LocalDate localDate, String genre,String name) {

      List<Movie> movies = movieRepository.findByTitleContainingIgnoreCaseOrGenreContainingIgnoreCaseOrLanguageContainingIgnoreCase(name, genre, name);
        return movies.stream().map(movie -> modelMapper.map(movie, Moviedto.class)).toList();
    }


      @Override
      public Moviedto addMovies(Moviedto moviedto) {

          Movie movie = movieRepository.findById(moviedto.getId()).orElseThrow(()-> new ResourceNotFoundException("admin", "id", "movie ID"));

        Movie movie1 = modelMapper.map(movie, Movie.class);

        Movie movie2 =  movieRepository.save(movie);

        return modelMapper.map(movie2, Moviedto.class);


      }


    
    
}
