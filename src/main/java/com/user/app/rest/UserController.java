package com.user.app.rest;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.user.app.binding.UserForm;
import com.user.app.model.CountryMasterEntity;
import com.user.app.model.User;
import com.user.app.service.UserService;

@RestController
public class UserController
{
	@Autowired
	private UserService userService;

	//URL : http://localhost:9090/users
	
	
	
	@GetMapping(value = "/users")
	public ResponseEntity<List<User>> getDetails(@RequestBody User user)
	{
		 List<User> userList =userService.getAllUsers(user);
		 return new ResponseEntity<List<User>> (HttpStatus.OK);
	}
	
	@GetMapping(value = "/contries")
	public Map<Integer, String > getContries()
	{
		return userService.loadContries();
	}
	
	
	@GetMapping(value ="/states/{countryId}")
	public Map<Integer, String> getStates (@PathVariable ("countryId") Integer countryId)
	{
		return userService.loadStates(countryId);
	}
	
	@GetMapping(value ="/cities/{stateid}")
	public Map<Integer, String> getCities (@PathVariable ("stateid") Integer stateid)
	{
		return userService.loadCities(stateid);
	}
	
	
	@PostMapping(value = "/users")
	public String addDetails(@Valid @RequestBody UserForm userForm)
	{
		 
		 
		 return userService.saveDetails(userForm);
	}
	
	
	
}
	
