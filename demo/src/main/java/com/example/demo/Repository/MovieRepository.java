package com.example.demo.Repository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long>{

    List<Movie> findByLocalDate(LocalDate localDate);

    List<Movie> findByGenre(String genre);

   List<Movie> findByTitleContainingIgnoreCaseOrGenreContainingIgnoreCaseOrLanguageContainingIgnoreCase(
        String title,  String genre,  String language);                                                 
}
