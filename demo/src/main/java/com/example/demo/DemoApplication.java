package com.example.demo;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {


	@Bean

	ModelMapper modelMapper() {

		  ModelMapper modelMapper = new ModelMapper();

		  return modelMapper;
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

	}

}

//  {

//     "title" : " Ace",
//     "description" : "A hero and heroine love story ",
//     "duration" : 150,
//     "language" : "Tamil",
//     "genre" : "Family drama",
//     "theaterName" : "Ganesh theater, Balaji theater",
//     "localDate" : "2026-09-09"
//  }