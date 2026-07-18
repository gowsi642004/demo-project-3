package com.example.demo.Repository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Status;
import com.example.demo.Entity.Theater;

public interface ShowRepository extends JpaRepository <Show,Long> {
    
          List<Show> findByShowStatus(Status showStatus);

           List<Show>  findByTheaterId(Long theaterId);    

    List<Show> findByMovie_TitleAndShowStatus(String title, Status showStatus);

   List<Show> findByMovie(Movie movie);

    List<Show> findByTheater(Theater theater);

    List<Show> findByShowDate(LocalDate showDate);

    List<Show> findByTheater_NameContainingIgnoreCase(String theaterName);

     boolean existsById(Long id);
}



