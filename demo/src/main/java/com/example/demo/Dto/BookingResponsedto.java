package com.example.demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class BookingResponsedto {

        private Long userId;
    private Long showId;
    private String seatNumber;
    
}
