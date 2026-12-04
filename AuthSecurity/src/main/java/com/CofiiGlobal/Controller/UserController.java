package com.CofiiGlobal.Controller;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CofiiGlobal.Model.SystemRole;
import com.CofiiGlobal.Model.User;
import com.CofiiGlobal.Service.UserService;

@RestController
@RequestMapping("/cofii")
public class UserController {
	
	@Autowired
	private UserService service;
	
	@PostMapping("/register")
	public void addNewUser(@RequestBody User user, Set<SystemRole> role) {
		service.addNewUser(user, role);
	}
	
	@GetMapping("/login")
	public String login(@RequestBody User user){
		return service.verifyUser(user);
	}

}
