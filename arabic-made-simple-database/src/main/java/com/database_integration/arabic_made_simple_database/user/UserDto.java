package com.database_integration.arabic_made_simple_database.user;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class UserDto {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private boolean enabled;
}
