package com.bus.reservation.Repository;

import com.bus.reservation.entity.User;

public interface UserRepository {

	void save(User user);

	User findById(long userId);

	User findByUsername(String username);

}
