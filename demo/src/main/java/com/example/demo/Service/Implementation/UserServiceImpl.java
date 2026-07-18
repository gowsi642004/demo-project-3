package com.example.demo.Service.Implementation;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Userdto;
import com.example.demo.Entity.User;
import com.example.demo.Exception.ResourceAlreadyExist;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.UserService;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private ModelMapper modelMapper;

     @Override
      public Userdto createUser(Userdto userdto) {

        Optional <User> isExist = userRepository.findByEmail(userdto.getEmail());

        if (userRepository.existsByEmail(userdto.getEmail())) {
    throw new ResourceAlreadyExist("user", "userEmail");
}

      User user = modelMapper.map(isExist, User.class);
        User user2 =   userRepository.save(user);

        return modelMapper.map(user2, Userdto.class);

    }
   
     @Override
    public Userdto getUserByEmail(String email) {
      
        User user1 = userRepository.findByEmail(email) .orElseThrow(() ->new ResourceNotFoundException("user", "email", "User email ID"));

          return modelMapper.map(user1, Userdto.class);

    }

     @Override
     public void deleteUser(Long id) {
     
        User user =  userRepository.findById(id) .orElseThrow(()-> new ResourceNotFoundException("user", "id", "userId"));
          userRepository.delete(user);
      
     }

     @Override
     public Userdto UpdateUser(Userdto userdto) {
   
           User user1 = userRepository.findById(userdto.getId()). orElseThrow(()-> new ResourceNotFoundException("user", "id", "User id"));

            user1.setName(userdto.getName());
        user1.setEmail(userdto.getEmail());
      
        User saveddto = userRepository.save(user1);

        return modelMapper.map (saveddto, Userdto.class);
     }




    }

