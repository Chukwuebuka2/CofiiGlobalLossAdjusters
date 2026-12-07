package com.CofiiGlobal.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import com.CofiiGlobal.Model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer>{

	Optional<User> findByUsername(String username);

	boolean existsByUsername(String username);

}
