package com.example.demo.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Seat;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.Theater;


public interface SeatRepository extends JpaRepository <Seat,Long> {

    List<Seat> findByShow(Show show);

    List<Seat> findByTheaterId(Long theaterId);

     List<Seat> findByTheater(Theater theater);

      long countBySeatStatus(SeatStatus seatStatus);

    long countByTheaterIdAndSeatStatus(Long theaterId,SeatStatus seatStatus);

       long countByTheaterId(Long theaterId);

}

