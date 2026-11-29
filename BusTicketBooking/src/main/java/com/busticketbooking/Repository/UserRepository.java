package com.busticketbooking.Repository;

import com.bus.reservation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Find user by username for JWT authentication
    Optional<User> findByUsername(String username);
    
    // Check if a username already exists during registration
    Boolean existsByUsername(String username);
}
