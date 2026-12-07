package com.CofiiGlobal.Service;

import java.security.Principal;
import java.security.SecureRandom;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.Argon2Password4jPasswordEncoder;
import org.springframework.stereotype.Service;

import com.CofiiGlobal.Model.ChangePasswordRequest;
import com.CofiiGlobal.Model.SystemRole;
import com.CofiiGlobal.Model.User;
import com.CofiiGlobal.Repository.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo repo;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JWTservice jwtservice;
	
	private BCryptPasswordEncoder encode = new BCryptPasswordEncoder(12);
	
	private static final String CHARS =
		    "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789";
		private final SecureRandom random = new SecureRandom();
		
		private String generatePassword() {
			StringBuilder sb = new StringBuilder(10);
			for(int i = 0; i < 10; i++) {
				sb.append(CHARS.charAt(random.nextInt(CHARS.length())));
			}
			return sb.toString();
		}
		
		private String generateUsername(String first, String last) {
			String base = (first + " " + last);
			String username = base;
			int count = 1;
			while (repo.existsByUsername(username)) {
				username = base + count;
			}
			return username;
		}

	public void addNewUser(User user, Set<SystemRole> role) {
		String password = generatePassword();
		user.setUsername(generateUsername(user.getFirstname(), user.getLastname()));
		user.setPassword(encode.encode(password));
	}

	public String verifyUser(User user) {
		Authentication authentication = authManager
				.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		if (authentication.isAuthenticated())
			return jwtservice.generateToken(user.getUsername());
		else
		// TODO Auto-generated method stub
		return "Failed";
	}

	public void changePassword(ChangePasswordRequest request, String username) {
		User user = repo.findByUsername(username).orElseThrow(() ->
		new UsernameNotFoundException("Invalid Username"));
		
		if (!encode.matches(request.getOldPassword(), user.getPassword())) {
			throw new IllegalArgumentException("Old Password is Incorrect"); 
 		}
		
		user.setPassword(encode.encode(request.getNewPassword()));
		repo.save(user);
		
		// TODO Auto-generated method stub
		
	}

}
