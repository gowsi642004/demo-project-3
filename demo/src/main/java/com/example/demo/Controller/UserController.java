package com.example.demo.Controller;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.demo.Entity.User;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.EmailService;
import lombok.AllArgsConstructor;
import lombok.Data;

@Controller
// @RequestMapping("/user")
@AllArgsConstructor
@Data
public class UserController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

@GetMapping("/profile")
public String profile(Authentication authentication, Model model) {

    String email = authentication.getName();

    User user = userRepository.findByEmail(email) .orElseThrow(() -> new RuntimeException("User not found"));

    model.addAttribute("user", user);

    return "profile";
}

@PostMapping("/updateProfile")
public String updateProfile(@ModelAttribute User updatedUser, Authentication authentication, RedirectAttributes redirectAttributes){

    String email = authentication.getName();

User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

    if(user != null){

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPhone(updatedUser.getPhone());
        user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));

        userRepository.save(user);

        redirectAttributes.addFlashAttribute( "success", "✅ Profile updated successfully!");
    }

    return "redirect:/profile";
}
}
