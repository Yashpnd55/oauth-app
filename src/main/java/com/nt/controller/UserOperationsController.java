package com.nt.controller;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserOperationsController {
	
	@GetMapping("/home")
	public ResponseEntity<String> showHome() {
		return new ResponseEntity<String>("Hello, WELCOME to Homepage!!", HttpStatus.OK);
	}
	
	@GetMapping("/after")
	public ResponseEntity<String> afterLoginPage() {
		return new ResponseEntity<String>("Successfully Logged In!!", HttpStatus.OK);
	}
	
	@GetMapping("/user")
	public ResponseEntity<Authentication> showUserDetails(Principal principal) {
		System.out.println("Logged in details:: "+principal.getName());
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return new ResponseEntity<Authentication>(auth, HttpStatus.OK);
	}

}
