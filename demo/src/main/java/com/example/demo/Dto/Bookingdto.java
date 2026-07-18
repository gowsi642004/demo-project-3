package com.example.demo.Dto;

import java.time.LocalDateTime;

import com.example.demo.Entity.Seat;
import com.example.demo.Entity.Show;
import com.example.demo.Entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Bookingdto {

     private Long id;

    private User user;

    private Show show;

    private Seat seat;

    private LocalDateTime bookingTime;
    
}
