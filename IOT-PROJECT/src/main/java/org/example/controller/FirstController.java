package org.example.controller;

import org.example.dto.UserDto;
import org.example.entity.Register;
import org.example.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {
    private static final Logger logger = LoggerFactory.getLogger(FirstController.class);
@Autowired
UserService userService;

	@GetMapping("/api")
	public String firstApi(){
		return "Welcome to render Web service";
 	}
	
	@PostMapping("/register")
	 public  Register formRegister (@RequestBody UserDto dto){
		logger.info("User data is recived"+dto.getFname());
		return userService.registerUser(dto);
	}
	@PostMapping("/login")
	public String login() {
		
		return ""; 
		}
	}
	

