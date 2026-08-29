package com.tmapi.tendermgmt.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tmapi.tendermgmt.model.AuthModel;
import com.tmapi.tendermgmt.service.UserService;

@RestController
public class AuthController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> login(@RequestBody AuthModel user) {
		Map<String, Object> response = new HashMap<String, Object>();
		String token = userService.verify(user);
		if (token != null) {
			response.put("jwt", token);
			response.put("status", 200);
			return ResponseEntity.ok(response);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}
}
