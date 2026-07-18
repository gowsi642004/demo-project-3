package com.example.demo.Dto;
import com.example.demo.Entity.SeatStatus;
import com.example.demo.Entity.Show;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Seatdto {

     private Long id;

    private Show show;

    private String seatNumber;

    private SeatStatus Seatstatus;

   
}
