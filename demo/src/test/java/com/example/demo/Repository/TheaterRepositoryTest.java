package com.example.demo.Repository;
import com.example.demo.Entity.Theater;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TheaterRepositoryTest {

    @Autowired
    private TheaterRepository theaterRepository;

    @Test
    @DisplayName("Find Theater By Name")
    void testFindByName() {

        System.out.println("\n========== testFindByName START ==========");

        Theater theater = new Theater();
        theater.setName("PVR Cinemas");
        theater.setLocation("Chennai");
        theater.setTotalRows(10);
        theater.setSeatsPerRow(15);

        theaterRepository.save(theater);

        System.out.println("Theater saved successfully.");

        Optional<Theater> result = theaterRepository.findByName("PVR Cinemas");

        System.out.println("Theater Found : " + result.isPresent());

        assertTrue(result.isPresent());
        assertEquals("Chennai", result.get().getLocation());

        System.out.println("testFindByName PASSED");
        System.out.println("===========================================");
    }

    @Test
    @DisplayName("Find Theater By Id")
    void testFindById() {

        System.out.println("\n========== testFindById START ==========");

        Theater theater = new Theater();
        theater.setName("INOX");
        theater.setLocation("Bangalore");
        theater.setTotalRows(12);
        theater.setSeatsPerRow(20);

        Theater savedTheater = theaterRepository.save(theater);

        System.out.println("Theater saved successfully.");

        Optional<Theater> result = theaterRepository.findById(savedTheater.getId());

        System.out.println("Theater Found : " + result.isPresent());

        assertTrue(result.isPresent());
        assertEquals("INOX", result.get().getName());

        System.out.println("testFindById PASSED");
        System.out.println("=========================================");
    }
}