package com.example.demo.Entity;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Show show;

    @ManyToMany (fetch = FetchType.EAGER)
    private List<Seat> seats;

    private LocalDateTime bookingTime;

    @Enumerated(EnumType.STRING)
private BookingStatus status;
  
}

