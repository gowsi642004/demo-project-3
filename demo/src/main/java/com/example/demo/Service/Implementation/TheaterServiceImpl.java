package com.example.demo.Service.Implementation;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Theater;
import com.example.demo.Exception.ResourceAlreadyExist;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.MovieRepository;
import com.example.demo.Repository.ShowRepository;
import com.example.demo.Repository.TheaterRepository;
import com.example.demo.Service.TheaterService;

import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor

@Data
public class TheaterServiceImpl implements TheaterService{

    private final ModelMapper modelMapper;

    private TheaterRepository theaterRepository;
    private ShowRepository showRepository;
    private MovieRepository movieRepository;


    @Override
    public Theater addTheater(Theater theater) {

       Optional < Theater > theater2 = theaterRepository.findById(theater.getId());
       
        if (theater2.isPresent()) {

            throw new ResourceAlreadyExist("admin", "theater Id");
        }

          return theaterRepository.save(theater);
    }

    @Override
    public List<Theater> getAllTheaters() {
        
          return theaterRepository.findAll();
   
    }

    @Override
    public void deleteTheater(Long id) {

          Theater theater2 = theaterRepository.findById(id)
         .orElseThrow(()-> new ResourceNotFoundException("Admin", "theater", "Theater id"));
      
         theaterRepository.delete(theater2);
        
    }

    @Override
    public Theater updateTheater(Theater theater) {

        
          Theater theater2 = theaterRepository.findById(theater.getId())
         .orElseThrow(()-> new ResourceNotFoundException("Admin", "theater", "Theater id"));
      
         theater2.setName(theater.getName());
         theater2.setLocation(theater.getLocation());

         return theaterRepository.save(theater2);

    }

    


    
    
}
