package com.database_integration.arabic_made_simple_database.user;

import com.database_integration.arabic_made_simple_database.registration.RegistrationRequest;

import java.util.List;
import java.util.Optional;

public interface IUserService
{
    List<User> getAllUsers();
    User registerUser(RegistrationRequest registrationRequest);
    User findByEmail();

    User findByEmail(String email);
}
