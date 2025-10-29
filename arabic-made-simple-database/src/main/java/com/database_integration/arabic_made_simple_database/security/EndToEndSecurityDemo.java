package com.database_integration.arabic_made_simple_database.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class EndToEndSecurityDemo {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF if you’re building an API (keep enabled for form apps)
                .csrf(csrf -> csrf.disable())

                // Authorization rules
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/registration/**").permitAll()
                        .anyRequest().authenticated()
                )

                // Login configuration
                .formLogin(form -> form
                        .loginPage("/login")          // custom login page
                        .failureUrl("/login?error")   // <--- this line sends failed logins to /login?error
                        .usernameParameter("email")   // login form input name
                        .defaultSuccessUrl("/", true) // redirect after success
                        .permitAll()
                )

                // Logout configuration (no matcher needed unless you want a custom path)
                .logout(logout -> logout
                        .logoutUrl("/logout")           // optional, default is "/logout"
                        .logoutSuccessUrl("/")          // redirect after logout
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll()
                );

        return http.build();
    }
}

