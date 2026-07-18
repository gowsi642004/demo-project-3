package com.example.demo.Dto;
import java.time.LocalDate;
import java.time.LocalTime;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.Theater;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Showdto {
    
      private Long id;

    private Movie movie;

    private Theater theater;

    private LocalDate showDate;
    
      private LocalTime showTime;
  
      private Double price;
  
      private String showStatus;
}
