package com.normal.service.user;

import com.normal.dto.UserDTO;
import com.normal.model.User;

public interface IUserService {
	User getUserById(Long userId);
	User createUser(CreateUserRequest request);
	User updateUser(UserUpdateRequest request, Long userId);
	void deleteUser(Long userId);
	UserDTO convertUserDTO(User user);
}
