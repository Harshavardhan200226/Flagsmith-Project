package com.normal.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.normal.dto.UserDTO;
import com.normal.exceptions.ResourceNotFoundException;
import com.normal.model.User;
import com.normal.request.CreateUserRequest;
import com.normal.request.UserUpdateRequest;
import com.normal.response.ApiResponse;
import com.normal.service.user.IUserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/users")
public class UserController {
	private final IUserService userService;
	@GetMapping("/{userId}/user")
	public ResponseEntity<ApiResponse> getUserById(@PathVariable Long userId){
		try {
			User user=userService.getUserById(userId);
			UserDTO userDTO=userService.convertUserToDto(user);
			return ResponseEntity.ok(new ApiResponse("Success",userDTO));
		}catch(ResourceNotFoundException e) {
			return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
	}
	@PostMapping("/add")
	public ResponseEntity<ApiResponse> createUser(@RequestBody CreateUserRequest request){
		try {
			User user=userService.createUser(request);
			UserDTO userDTO=userService.convertUserToDto(user);
			return ResponseEntity.ok(new ApiResponse("Success",userDTO));
		}catch(Exception e) {
			return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
	}
	@PostMapping("/add")
	public ResponseEntity<ApiResponse> updateUser(@RequestBody UserUpdateRequest request,@PathVariable Long userId){
	try {
	User user=userService.updateUser(request,userId);
	UserDTO userDTO=userService.convertUserToDto(user);
	return ResponseEntity.ok(new ApiResponse("Update User Success!",null));
	}
	catch(ResourceNotFoundException e){
		return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
	}
	@DeleteMapping("/{userId}/delete")
	public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long userId){
		try {
			userService.deleteUser(userId);
			return ResponseEntity.ok(new ApiResponse("Delete User Success!",null));
		}catch(ResourceNotFoundException e) {
			return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
	}

}
