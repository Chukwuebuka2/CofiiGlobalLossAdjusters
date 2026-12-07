package com.CofiiGlobal.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.CofiiGlobal.Model.User;
import com.CofiiGlobal.Model.UserPrincipal;
import com.CofiiGlobal.Repository.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UserRepo repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<User> user = repo.findByUsername(username);
		if (user == null) {
			throw new UsernameNotFoundException(username + "Not Found");
	}
		return new UserPrincipal(user);
	}

}
