package com.CofiiGlobal.Controller;

import java.security.Principal;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CofiiGlobal.Model.ChangePasswordRequest;
import com.CofiiGlobal.Model.SystemRole;
import com.CofiiGlobal.Model.User;
import com.CofiiGlobal.Service.UserService;

@RestController
@RequestMapping("/cofii")
@PreAuthorize("hasAnyRole('SUPER_ADMIN, ADMIN')")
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
	
	@PreAuthorize("permitAll()")
	@PatchMapping("/changepassword")
	public ResponseEntity<String> changePassword(@RequestBody ChangePasswordRequest request,
			Principal principal){
		
		service.changePassword(request, principal.getName());
		
		return ResponseEntity.ok("Password Changed");
	}

}
