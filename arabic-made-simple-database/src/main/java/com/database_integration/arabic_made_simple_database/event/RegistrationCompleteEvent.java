package com.database_integration.arabic_made_simple_database.event;

import com.database_integration.arabic_made_simple_database.user.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
public class RegistrationCompleteEvent extends ApplicationEvent {
    private User user;
    private String confirmationUrl;
    public RegistrationCompleteEvent(User user, String confirmationUrl) {
        super(user);
        this.user=user;
        this.confirmationUrl=confirmationUrl;

    }
}
