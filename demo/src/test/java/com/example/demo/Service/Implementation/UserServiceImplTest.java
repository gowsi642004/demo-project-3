
package com.example.demo.Service.Implementation;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.demo.Dto.Userdto;
import com.example.demo.Entity.User;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(
                userRepository,
                roleRepository,
                new ModelMapper());
    }

    // Test methods...

    @Test
void testGetUserByEmail() {

    System.out.println("\n========== testGetUserByEmail START ==========");

    // Arrange
    User user = new User();
    user.setId(1L);
    user.setName("Gowsi");
    user.setEmail("gowsi@gmail.com");

    when(userRepository.findByEmail("gowsi@gmail.com"))
            .thenReturn(Optional.of(user));

    // Act
    Userdto result = userService.getUserByEmail("gowsi@gmail.com");

    // Assert
    assertNotNull(result);
    assertEquals("Gowsi", result.getName());
    assertEquals("gowsi@gmail.com", result.getEmail());

    System.out.println("User Found Successfully");
    System.out.println("testGetUserByEmail PASSED");
    System.out.println("==============================================");
}

@Test
void testUpdateUser() {

    System.out.println("\n========== testUpdateUser START ==========");

    // Arrange
    Userdto userDto = new Userdto();
    userDto.setId(1L);
    userDto.setName("Updated User");
    userDto.setEmail("updated@gmail.com");

    User user = new User();
    user.setId(1L);
    user.setName("Old User");
    user.setEmail("old@gmail.com");

    when(userRepository.findById(1L)).thenReturn(Optional.of(user));
    when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // Act
    Userdto result = userService.UpdateUser(userDto);

    // Assert
    assertNotNull(result);
    assertEquals("Updated User", result.getName());
    assertEquals("updated@gmail.com", result.getEmail());

    System.out.println("User Updated Successfully");
    System.out.println("testUpdateUser PASSED");
    System.out.println("===========================================");
}

@Test
void testDeleteUser() {

    System.out.println("\n========== testDeleteUser START ==========");

    // Arrange
    User user = new User();
    user.setId(1L);
    user.setName("Gowsi");
    user.setEmail("gowsi@gmail.com");

    when(userRepository.findById(1L)).thenReturn(Optional.of(user));
    doNothing().when(userRepository).delete(user);

    // Act
    userService.deleteUser(1L);

    // Assert
    verify(userRepository, times(1)).delete(user);

    System.out.println("User Deleted Successfully");
    System.out.println("testDeleteUser PASSED");
    System.out.println("==========================================");
}

@Test
void testCreateUser() {

    System.out.println("\n========== testCreateUser START ==========");

    // Arrange
    Userdto userDto = new Userdto();
    userDto.setName("Gowsi");
    userDto.setEmail("gowsi@gmail.com");

    User user = new User();
    user.setId(1L);
    user.setName("Gowsi");
    user.setEmail("gowsi@gmail.com");

    when(userRepository.findByEmail("gowsi@gmail.com"))
            .thenReturn(Optional.of(user));

    when(userRepository.save(any(User.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

    // Act
    Userdto result = userService.createUser(userDto);

    // Assert
    assertNotNull(result);
    assertEquals("Gowsi", result.getName());
    assertEquals("gowsi@gmail.com", result.getEmail());

    System.out.println("User Created Successfully");
    System.out.println("testCreateUser PASSED");
    System.out.println("==========================================");
}


}
 

 



   
