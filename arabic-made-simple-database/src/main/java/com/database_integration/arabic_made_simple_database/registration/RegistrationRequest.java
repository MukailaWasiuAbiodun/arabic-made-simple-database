package com.database_integration.arabic_made_simple_database.registration;


import com.database_integration.arabic_made_simple_database.user.Role;
import lombok.Data;

import java.util.List;


@Data
public class RegistrationRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private List<Role> roles;
}
