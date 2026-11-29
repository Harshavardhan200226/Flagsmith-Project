package com.bus.reservation.Repository;

import java.util.Optional;

import com.bus.reservation.entity.users1;

public interface  UserRepository {
Optional<users1> findByUsername(String username);
boolean existsByUsername(String username);
}
