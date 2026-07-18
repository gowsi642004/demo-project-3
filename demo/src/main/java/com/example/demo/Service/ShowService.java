package com.example.demo.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Showdto;

@Service
public interface ShowService {

      Showdto addShow(Showdto showdto);

     void deleteShow (Long id);

    Showdto UpdateShow (Showdto showdto);

    List<Showdto> getActiveShows();

}
