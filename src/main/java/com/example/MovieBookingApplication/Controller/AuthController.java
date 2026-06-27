package com.example.MovieBookingApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.MovieBookingApplication.DTO.LoginRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.MovieBookingApplication.DTO.LoginResponseDTO;
import com.example.MovieBookingApplication.DTO.RegisterRequestDTO;
import com.example.MovieBookingApplication.DTO.UserResponseDTO;
import com.example.MovieBookingApplication.Entity.User;
import com.example.MovieBookingApplication.Service.AuthenticationService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	private AuthenticationService authenticationService;
	
	@PostMapping("/registernormaluser")
	public ResponseEntity<UserResponseDTO> registerNormalUser(@RequestBody RegisterRequestDTO registerRequestDTO){
		User user=authenticationService.registerNormalUser(registerRequestDTO);
		UserResponseDTO response =new UserResponseDTO();
		response.setId(user.getId());
		response.setUsername(user.getUsername());
		response.setEmial(user.getEmail());
		return ResponseEntity.ok(response);
	}
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
		return ResponseEntity.ok(authenticationService.login(loginRequestDTO));
	}

}
