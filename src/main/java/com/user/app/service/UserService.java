package com.user.app.service;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import com.user.app.binding.LoginForm;
import com.user.app.binding.UnLockForm;
import com.user.app.binding.UserForm;
import com.user.app.model.User;


public interface UserService 
{

	

	List<User> getAllUsers(User user);

	Map<Integer, String> loadContries();

	Map<Integer, String> loadStates(Integer countryId);

	Map<Integer, String> loadCities(Integer stateid);

	String saveDetails(@Valid UserForm userForm);

	String unLockAccount(UnLockForm unlockForm);

	String loginUser(LoginForm loginform);

	String forgotpwd(String email);

	

	
	
	

}
