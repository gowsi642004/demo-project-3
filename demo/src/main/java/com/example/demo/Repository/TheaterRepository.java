package com.example.demo.Repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Theater;

public interface TheaterRepository extends JpaRepository <Theater,Long>{
  
    Optional<Theater> findByName(String name);


}

