package com.normal.service.user;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;

import org.hibernate.internal.util.Optional;
import org.springframework.stereotype.Service;

import com.normal.dto.UserDTO;
import com.normal.model.User;
import com.normal.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService{
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;
	@Override
	public User getUserById(Long userId) {
		return userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found"));
	}
	@Override
	public User createUser(CreateUserRequest request) {
		return Optional.of(request)
				.filter(user -> !userRepository.existsByEmail(request.getEmail()))
				.map(req -> {
					User user=new User();
					User.setEmail(request.getEmail());
					user.setPassword(request.getPassword());
					user.setFirstName(request.getFirstName());
					user.setLastName(request.getLastName());
					return userRepository.save(user);
				}).orElseThrow(() -> new AlreadyExistsException("Oops!"+request.getEmail()+" already exists!"));
	}
	@Override
	public User updateUser(UserUpdateRequest request, Long userId) {
		return userRepository.findById(userId).map(existingUser -> {
				existingUser.setFirstName(requestName.getFirstName());
				existingUser.setLastName(requestName.getLastName());
				return userRepository.save(existingUser);
		}).orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}
	@Override
	public void deleteUser(Long userId) {
		userRepository.findById(userId).ifPresentOrElse(userRepository :: delete, () ->{
			throw new ResourceNotFoundException("User not found");
		});
	}
	@Override
	public UserDTO convertUserToDto(User user) {
		return modelMapper.map(user, UserDTO.class);
	}
}
