
package com.example.demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class loginRequestdto {

    private Long id;
    private String username;
    private String password;
    
}
