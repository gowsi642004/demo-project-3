package com.example.demo.Service.Implementation;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Showdto;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Status;
import com.example.demo.Entity.Theater;
import com.example.demo.Exception.ResourceAlreadyExist;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Service.ShowService;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor

@Data
public class ShowServiceImpl implements ShowService {

    private  ModelMapper modelMapper;
    private ShowRepository showRepository;
    private MovieRepository movieRepository;
    private TheaterRepository theaterRepository;


    @Override
    public Showdto addShow(Showdto showdto) {

        Theater theater2 = theaterRepository.findByName(showdto.getTheater().getName()).orElseThrow(()-> new ResourceNotFoundException("Admin", "Theater", "Theater Name"));
  
        Movie movie = movieRepository.findById(showdto.getMovie().getId()).orElseThrow(()-> new ResourceNotFoundException("user","movie ID ", "ID"));

        Show show = modelMapper.map(showdto, Show.class);
        show.setTheater(theater2);
        show.setMovie(movie);
        show.setShowStatus(Status.AVAILABLE);
            if (showRepository.existsById(show.getId())) {

                throw new ResourceAlreadyExist("Show", "show.getId()");
            }
        
         Show show2 = showRepository.save(show);

         return modelMapper.map(show2, Showdto.class);
    }

  

    @Override
     public void deleteShow (Long id) {
      
        Show show = showRepository.findById(id) .orElseThrow(()-> new ResourceNotFoundException("Admin", "Show", "Show ID"));

         if (show.getShowStatus().equals("CANCELLED")) {

            throw new RuntimeException("Show is already cancelled");

        }  else { showRepository.delete(show); }
   
        show.setShowStatus(Status.CANCELLED);
        showRepository.save(show);

    }


    @Override
    public Showdto UpdateShow(Showdto showdto) {
       
        Show show = showRepository.findById(showdto.getId()).orElseThrow(()-> new ResourceNotFoundException("Admin", "Show", "Show ID"));

        if (show.getShowStatus().equals("CANCELLED")) {

            throw new RuntimeException("Show is already cancelled");

        } else {
            show.setShowTime(showdto.getShowTime());
            show.setShowDate(showdto.getShowDate());
            show.setPrice(showdto.getPrice());
            show.setShowStatus(Status.valueOf(showdto.getShowStatus().toString()));
            Show updatedShow = showRepository.save(show);
            return modelMapper.map(updatedShow, Showdto.class);
        }
    }



    @Override
    public List<Showdto> getActiveShows() {

        List <Show> shows = showRepository.findByShowStatus(Status.AVAILABLE);

        return shows.stream().map(show -> modelMapper.map(show, Showdto.class)).toList();
     
    }

   
    
    
    
}
