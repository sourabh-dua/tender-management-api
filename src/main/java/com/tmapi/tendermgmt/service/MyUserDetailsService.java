package com.tmapi.tendermgmt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.tmapi.tendermgmt.model.UserModel;
import com.tmapi.tendermgmt.model.UserPrincipal;
import com.tmapi.tendermgmt.repository.UserRepository;

@Service
public class MyUserDetailsService implements UserDetailsService {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
		
		UserModel user = userRepository.findByUsernameOrEmail(usernameOrEmail, usernameOrEmail);
		
		if (user == null) {
			throw new UsernameNotFoundException("Username Not Found");
		}
		
		return new UserPrincipal(user);
	}
	
}
