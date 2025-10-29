package com.database_integration.arabic_made_simple_database.registration.token;

import com.database_integration.arabic_made_simple_database.user.User;
import com.database_integration.arabic_made_simple_database.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class VerificationTokenService  implements IVerificationTokenService{
    private final VerificationTokenRepository tokenRepository;
    private final UserRepository userRepository;

    @Override
    public String validateToken(String token) {
        Optional <VerificationToken> theToken = tokenRepository.findByToken(token);
        if(theToken.isEmpty()){
            return "INVALID";
        }
        User user=theToken.get().getUser();
        Calendar calendar=Calendar.getInstance();
        if(theToken.get().getExpirationTime().getTime()-calendar.getTime().getTime()<=0){
            return "Expired";

        }
        user.setEnabled(true);
        userRepository.save(user);
        return "VALID";
    }

    @Override
    public void saveVerificationTokenForUser(User user, String token){
        var verificationToken= new VerificationToken(token, user);
        tokenRepository.save(verificationToken);
    }

    @Override
    public Optional<VerificationToken> findByToken(String token) {
        return tokenRepository.findByToken(token) ;
    }
}
