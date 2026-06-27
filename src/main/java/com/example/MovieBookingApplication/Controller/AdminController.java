package com.example.MovieBookingApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.MovieBookingApplication.DTO.RegisterRequestDTO;
import com.example.MovieBookingApplication.DTO.UserResponseDTO;
import com.example.MovieBookingApplication.Entity.User;
import com.example.MovieBookingApplication.Service.AuthenticationService;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
	
	@Autowired
	private AuthenticationService authenticationService;
	  
	@PostMapping("/registeradminuser")
	public ResponseEntity<UserResponseDTO> registerAdminUser(@RequestBody RegisterRequestDTO registerRequestDTO){
		User user=authenticationService.registerAdminUser(registerRequestDTO);
		UserResponseDTO response=new UserResponseDTO();
		response.setId(user.getId());
		response.setUsername(user.getUsername());
		response.setEmial(user.getEmail());
		return ResponseEntity.ok(response);
		
		
	}

}
