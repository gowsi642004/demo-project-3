
package com.example.demo.Config;
import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class CustomUserDetails extends User {

    private final String name;

    public CustomUserDetails(
            String email,
            String password,
            Collection<? extends GrantedAuthority> authorities,
            String name) {

        super(email, password, authorities);
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
