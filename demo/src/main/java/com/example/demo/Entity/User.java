package com.example.demo.Entity;
import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name="users")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {

        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        private String name;
         @Column(nullable = false,unique = true)
         @NotBlank(message = "Email is required")
         @Email(message = "Enter a valid email address")
        private String email;
         @Column(nullable = false)
         @NotBlank(message = "Password is required")
         @Size(min = 6, max = 64, message = "Password must be at least 6 characters")
        private String password;
        @Column(nullable = false)
        @Pattern(regexp = "^$|^[0-9+() -]{7,20}$", message = "Enter a valid phone number")
        private String phone;

    @Column(unique = true)
    private String resetToken;

     @JoinTable (

         name="users_roles",
         joinColumns = @JoinColumn (name= "user_id",referencedColumnName = "id"),
         inverseJoinColumns = @JoinColumn (name = "roles_id", referencedColumnName = "id") 
    )
    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles = new HashSet<>();
  

}