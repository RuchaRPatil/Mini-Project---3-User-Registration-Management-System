package com.user.app.model;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.UniqueElements;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer uid;

	@NotBlank(message = "First name is required")
	@Size(min = 2, max = 30, message = "First name must be between 2 and 30 characters")
	private String first_name;

	@NotBlank(message = "Last name is required")
	@Size(min = 2, max = 30, message = "Last name must be between 2 and 30 characters")
	private String last_name;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	@Column(unique = true) // Ensures the email is unique in the database
	//private String emailId;
	private String email;
	
	private String password;

	@Column(unique = true)
	@Size(min = 10, max = 10, message = "Mobile number must be exactly 10 digits")
	@Pattern(regexp = "^[7-9]\\d{9}$", message = "Invalid mobile number")
	private String mobileNo;
	
	@Past(message="DOB must be in Past")
	private LocalDate dob;

	@NotNull(message = "Age is required")
	@Min(value = 18, message = "Age must be at least 18")
	@Max(value = 100, message = "Age must be less than or equal to 100")
	private Integer age;
	
	@NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be MALE, FEMALE, or OTHER")
	private String gender;

	private Integer country;
	private Integer state;
	private Integer city;
	
	private String acc_Status;

}
