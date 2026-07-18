package com.example.demo.Entity;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Theater {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     @Column(nullable = false)
    private String name;
     @Column(nullable = false)
    private String location;

     private Integer totalRows;

    private Integer seatsPerRow;

    @OneToMany(mappedBy = "theater",cascade = CascadeType.ALL)
    private List<Seat> seats;

    @OneToMany(mappedBy = "theater" , fetch= FetchType.EAGER)
private List<Show> shows;
    
    
}

