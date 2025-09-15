package com.user.app.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.user.app.Login.service.UserManagementService;
import com.user.app.binding.UnLockForm;
import com.user.app.service.UserService;

@RestController
public class UnclockRestController 
{
	@Autowired
	private UserService userService;
	
	@PostMapping(value="/unlock")
	public  String unlockAccount (@RequestBody UnLockForm unlockForm)
	{
		return userService.unLockAccount(unlockForm);
	}
	

}
