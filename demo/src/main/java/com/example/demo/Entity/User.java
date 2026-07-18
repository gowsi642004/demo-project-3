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
    private String name;
     @Column(nullable = false,unique = true)
    private String email;
     @Column(nullable = false)
    private String password;
    @Column(nullable = false)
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