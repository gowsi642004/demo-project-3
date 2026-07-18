
package com.example.demo.Repository;
import com.example.demo.Entity.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Find User By Email")
    void testFindByEmail() {

        System.out.println("\n========== testFindByEmail START ==========");

        User user = new User();
        user.setName("Gowsi");
        user.setEmail("gowsi@gmail.com");
        user.setPassword("12345");
        user.setPhone("9876543210");

        userRepository.saveAndFlush(user);

        System.out.println("User saved successfully.");

        Optional<User> result = userRepository.findByEmail("gowsi@gmail.com");

        System.out.println("User Found : " + result.isPresent());

        assertTrue(result.isPresent());
        assertEquals("Gowsi", result.get().getName());
        assertEquals("gowsi@gmail.com", result.get().getEmail());

        System.out.println("testFindByEmail PASSED");
        System.out.println("===========================================");
    }

    @Test
    @DisplayName("Check Email Exists")
    void testExistsByEmail() {

        System.out.println("\n========== testExistsByEmail START ==========");

        User user = new User();
        user.setName("Gowsi");
        user.setEmail("gowsi@gmail.com");
        user.setPassword("12345");
        user.setPhone("9876543210");

        userRepository.saveAndFlush(user);

        System.out.println("User saved successfully.");

        boolean exists = userRepository.existsByEmail("gowsi@gmail.com");

        System.out.println("Email Exists : " + exists);

        assertTrue(exists);

        System.out.println("testExistsByEmail PASSED");
        System.out.println("=============================================");
    }

    @Test
    @DisplayName("Find User By Reset Token")
    void testFindByResetToken() {

        System.out.println("\n========== testFindByResetToken START ==========");

        User user = new User();
        user.setName("Gowsi");
        user.setEmail("gowsi@gmail.com");
        user.setPassword("12345");
        user.setPhone("9876543210");
        user.setResetToken("TOKEN123");

        userRepository.saveAndFlush(user);

        System.out.println("User saved with reset token.");

        Optional<User> result = userRepository.findByResetToken("TOKEN123");

        System.out.println("Reset Token Found : " + result.isPresent());

        assertTrue(result.isPresent());
        assertEquals("TOKEN123", result.get().getResetToken());

        System.out.println("testFindByResetToken PASSED");
        System.out.println("================================================");
    }
}
