package com.database_integration.arabic_made_simple_database.event.listener;

import com.database_integration.arabic_made_simple_database.event.RegistrationCompleteEvent;
import com.database_integration.arabic_made_simple_database.registration.token.VerificationTokenService;
import com.database_integration.arabic_made_simple_database.user.User;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationListener;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;


import java.util.Properties;

import java.io.UnsupportedEncodingException;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RegistrationCompleteEventListener implements ApplicationListener<RegistrationCompleteEvent> {
    private final VerificationTokenService tokenService;
    private final JavaMailSender mailSender;
    private User user;

    @Override
    public void onApplicationEvent(RegistrationCompleteEvent event) {
        // Get the user
        user = event.getUser();
        //2. Generate a token
        String vToken= UUID.randomUUID().toString();
        // 3.save the token fo the user
        tokenService.saveVerificationTokenForUser(user, vToken);
        //4. Build the verification url
        String url=event.getConfirmationUrl()+"/registration/verifyEmail?token="+ vToken;
        //5. send email to the user
        try {
            sendVerificationEmail(url);
        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }


    }

    public void sendVerificationEmail(String url) throws MessagingException, UnsupportedEncodingException {
        String subject="Email verification ";
        String senderName= "Users Verification Service";
        String mailContent= "<p> Hi, " + user.getFirstName()+ ", </p>" +
                "<p> Thank you for registering with us"+ " " + "Please follow the link below to complete your registration. </p>"+
                "<a href=\"" + url + "\"> Verify your email to activate your account </a>"+
                "<p> Thank you<br> User Registration Portal Service";
                emailMessage(subject,senderName,mailContent,mailSender,user);
    }


    private static void emailMessage(String subject, String senderName, String mailContent, JavaMailSender mailSender, User userName)
    throws MessagingException, UnsupportedEncodingException {
        MimeMessage message = mailSender.createMimeMessage();
        var messageHelper= new MimeMessageHelper(message,true,"UTF-8");
        messageHelper.setFrom("mwabiodun@gmail.com",senderName);
        messageHelper.setTo(userName.getEmail());
        messageHelper.setSubject(subject);
        messageHelper.setText(mailContent,true);
        mailSender.send(message);

    }
}
