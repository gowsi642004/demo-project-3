package com.example.demo.Service;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Userdto;


@Service
public interface UserService {

    Userdto createUser(Userdto userdto);

    Userdto getUserByEmail(String email);

     void deleteUser (Long id);

    Userdto UpdateUser(Userdto userdto);
    
}
