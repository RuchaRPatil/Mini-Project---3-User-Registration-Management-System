package com.user.app.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.user.app.Login.service.UserManagementService;
import com.user.app.service.UserService;

@RestController
public class ForgotPasswordController 
{
	@Autowired
	private UserService userService;
	
	@GetMapping(value = "/forgorpwd/{emailId}")
	public String forgotPassword(@PathVariable("emailId") String email)
	{
		return userService.forgotpwd(email);
	}

}
