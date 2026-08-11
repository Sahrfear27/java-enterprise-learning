package com.learning.advancejava.SpringBootProject.shared;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class UserDTO {
    private String userId;
    private String firstName;
    private  String lastName;
    private String email;
    private String password;
}
