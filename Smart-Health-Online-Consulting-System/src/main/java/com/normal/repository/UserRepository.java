package com.normal.repository;


import com.normal.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {
 Optional<User> findByEmail(String email);
 List<User> findByRoleNot(Role role);
 List<User> findByRole(Role role);
}
