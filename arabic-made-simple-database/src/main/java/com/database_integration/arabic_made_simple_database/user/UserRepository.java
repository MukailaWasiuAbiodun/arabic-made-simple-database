package com.database_integration.arabic_made_simple_database.user;



import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;



public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);

    String email(String email);
}
