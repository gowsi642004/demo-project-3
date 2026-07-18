package com.example.demo.Entity;
import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="movies")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Movie {

      @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Title is required")
       @Column(nullable = false,unique = true)
    private String title;

      @DecimalMin(value ="0.0", message = "Rating must be at least 0")
      @DecimalMax(value = "10.0", message = "Rating must be at most 10")
       @Column(nullable = false)
      private Double rating;

      @NotBlank(message = "Poster URL  is required")
    private String posterUrl;

      @NotBlank(message = "Duration is required")
        @Column(nullable = false)
    private String duration;
    
      @NotBlank(message = "Language is required")
      @Column(nullable = false)
    private String genre;

    @NotNull(message = "Release date is required")
      @Column(nullable = false)
    private LocalDate localDate;

    @NotBlank(message = "Language is required")
       @Column(nullable = false)
    private String language;

      @NotBlank(message = "Description is required")
         @Column(nullable = false,length = 2000)
    private String description;

}

   //  @ManyToOne
   //  @ToString.Exclude
   //  private Theater theater;

  
    

