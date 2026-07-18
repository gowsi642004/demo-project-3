
package com.example.demo.Controller;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import com.example.demo.Entity.User;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.EmailService;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private RoleRepository roleRepository;

    @MockBean
    private EmailService emailService;

    @MockBean
    private PasswordEncoder passwordEncoder;

@Test
@WithMockUser(username = "gowsi@gmail.com")
void testUpdateProfile() throws Exception {

    User user = new User();
    user.setId(1L);
    user.setName("Old");
    user.setEmail("gowsi@gmail.com");

    when(userRepository.findByEmail("gowsi@gmail.com"))
            .thenReturn(Optional.of(user));

    when(passwordEncoder.encode(anyString()))
            .thenReturn("encoded");

    mockMvc.perform(post("/updateProfile")
            .with(csrf())
            .param("name", "New Name")
            .param("email", "gowsi@gmail.com")
            .param("phone", "9876543210")
            .param("password", "123456"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/profile"));

    verify(userRepository).save(any(User.class));


    System.out.println("Profile page loaded successfully.");
    System.out.println("testUpdateProfile PASSED");
    System.out.println("=======================================");
}

    @Test
@WithMockUser(username = "gowsi@gmail.com")
void testProfile() throws Exception {

    User user = new User();
    user.setId(1L);
    user.setName("Gowsi");
    user.setEmail("gowsi@gmail.com");

    when(userRepository.findByEmail("gowsi@gmail.com"))
            .thenReturn(Optional.of(user));

    mockMvc.perform(get("/profile"))
            .andExpect(status().isOk())
            .andExpect(view().name("profile"))
            .andExpect(model().attributeExists("user"));
     
    
    System.out.println("Profile page loaded successfully.");
    System.out.println("testProfile PASSED");
    System.out.println("=======================================");
    
}

  

}