package az.edu.turing.springdemo2.model;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}

