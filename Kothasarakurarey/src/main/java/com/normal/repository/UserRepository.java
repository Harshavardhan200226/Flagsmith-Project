package com.normal.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
