package com.example.demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Moviedto {
    

       private Long id;
    private String title;
    private String description;
    private int duration;
    private String language;
}
