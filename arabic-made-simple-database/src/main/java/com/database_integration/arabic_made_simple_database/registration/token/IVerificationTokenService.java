package com.database_integration.arabic_made_simple_database.registration.token;

import com.database_integration.arabic_made_simple_database.user.User;

import java.util.Optional;

public interface IVerificationTokenService {
    String validateToken(String token);
    void saveVerificationTokenForUser(User user, String token);
    Optional<VerificationToken> findByToken(String token);

}
