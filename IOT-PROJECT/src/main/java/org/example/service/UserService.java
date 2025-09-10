package org.example.service;


import org.example.dto.UserDto;
import org.example.entity.Register;
import org.example.exception.UserAlreadyExistsException;
import org.example.repository.Registration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
@Autowired
Registration regRepo;
	private static final Logger logger = LoggerFactory.getLogger(UserService.class);

	  public Register registerUser(UserDto dto) {
	        logger.info("Received registration request for email: {}", dto.getGmail());

	        // Check if user already exists
	        Register existingUser = regRepo.findByEmailId(dto.getGmail()).orElse(null);

	        if (existingUser != null) {
	            logger.warn("User with email {} already exists", dto.getGmail());
	            throw new UserAlreadyExistsException(
	                    "User with email " + dto.getGmail() + " already exists"
	            );
	        }

	        // Create new entity from DTO
	        Register user = new Register();
	        user.setFname(dto.getFname());
	        user.setLname(dto.getLname());
	        user.setGmail(dto.getGmail());
	        user.setPassword(dto.getPassword());

	        Register savedUser = regRepo.save(user);
	        logger.info("User with email {} registered successfully", dto.getGmail());

	        return savedUser;
	    }
//	  this is for login logic
//	  public Register userLogin(LoginDto ldto) {
//		  
//	  }
	  
	 }
 

