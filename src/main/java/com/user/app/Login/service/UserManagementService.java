package com.user.app.Login.service;

import java.util.Map;

import com.user.app.binding.LoginForm;
import com.user.app.binding.UserForm;


public interface UserManagementService 
{

	// Login functionality
	
	public String loginUser(LoginForm loginForm);
	
	// Registration functionality
	
	public String emailCheck(String mail);
	
	public Map<Integer , String>loadContries();
	
	public Map<Integer, String> loadStates(Integer countryId);
	
	public Map<Integer, String> loadCities(Integer stateId);
	
	public String registerUser(UserForm userform);
	
	//Unlock Account Functionality
	
	public String unLockAccount(UserForm unlockForm);
	
	//Forgot Password Functionality
	
	public String forgotPwd(String mail);
	
}

