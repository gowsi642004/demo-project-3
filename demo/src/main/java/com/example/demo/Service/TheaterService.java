package com.example.demo.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Theater;

@Service
public interface TheaterService {

    Theater addTheater(Theater theater);

    List<Theater> getAllTheaters();

     void deleteTheater (Long id);

    Theater updateTheater(Theater theater);
 
}

 //  List <Showdto> AvaiableShow(String name);
