package com.user.app.binding;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UserForm 
{
	private String first_name;
	
	private String last_name;
	
	private String email;
	
	private String mobileNo;
	
	private LocalDate dob;
	
	private Integer age;
	
	private String gender;
	
	private Integer country;
	
	private Integer state;
	
	private Integer city;
	

}
