package com.example.demo.Repository;
import com.example.demo.Entity.Role;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;

    @Test
    @DisplayName("Find Role By Name")
    void testFindByName() {

        System.out.println("\n========== testFindByName START ==========");

        Role role = new Role();
        role.setName("ADMIN");

        roleRepository.save(role);

        System.out.println("Role saved successfully.");

        Role result = roleRepository.findByName("ADMIN");

        System.out.println("Role Found : " + (result != null));

        assertNotNull(result);
        assertEquals("ADMIN", result.getName());

        System.out.println("testFindByName PASSED");
        System.out.println("==========================================");
    }

}