package com.user.app.service;


import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.persistence.Entity;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.user.app.binding.LoginForm;
import com.user.app.binding.UnLockForm;
import com.user.app.binding.UserForm;
import com.user.app.model.CityMasterEntity;
import com.user.app.model.CountryMasterEntity;
import com.user.app.model.StateMasterEntity;
import com.user.app.model.User;
import com.user.app.repository.CityRepository;
import com.user.app.repository.CountryRepository;
import com.user.app.repository.StateRepository;
import com.user.app.repository.UserRepository;

import com.user.app.rest.UnclockRestController;
import com.user.app.utils.EmailUtils;

import io.swagger.models.auth.In;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private StateRepository stateRepository; 
	
	@Autowired
	private CityRepository CityRepository;
	
	//@Autowired
	//private UserRepository userRepository;
	
	//@Autowired
	//private UserLockFormRepository userLockFormRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private Email_Service email_Service;
	
	@Autowired
	private CountryRepository countryRepository;
	
	
	
	@Autowired
	private EmailUtils mailSender;
	
	
	@Override
	public List<User> getAllUsers(User user) {
		List<User> findAll = userRepository.findAll();
		return findAll;
	}
	
	@Override
	public Map<java.lang.Integer, String> loadContries() {
		List<CountryMasterEntity> countryList = countryRepository.findAll();
		Map<Integer, String> countryMap = new HashMap<Integer, String>();
		
			for(CountryMasterEntity entity : countryList)
			{
				countryMap.put(entity.getCountryId(), entity.getCountryName());
			}
		return countryMap;
	}
	
	@Override
	public Map<Integer, String> loadStates(Integer countryId) {
		 List<StateMasterEntity> states = stateRepository.findByCountryId(countryId);
		Map<Integer, String> stateMap = new HashMap<Integer, String>();
		
		for (StateMasterEntity entity : states)
		{
			stateMap.put(entity.getStateid(), entity.getStateName());
		}
		
		return stateMap;
		
	}
	@Override
	public Map<Integer, String> loadCities(Integer stateid) {
		List<CityMasterEntity> cities = CityRepository.findByStateId(stateid);
		Map<Integer, String> cityMap = new HashMap<Integer, String>();
		
		for(CityMasterEntity entity : cities)
		{
			cityMap.put(entity.getCityId(), entity.getCityName());
		}
				
		return cityMap;
	}
	
	//POST  OR ADD  DETAZILS
	@Override
	public String saveDetails(UserForm userForm) {
		
		User entity = new User();
		BeanUtils.copyProperties(userForm, entity);
		entity.setAcc_Status("Locked");
		entity.setPassword(generatePswd());

		//ToDo :Send Registrarion mail 
		//Send mail to this user
				entity = userRepository.save(entity);
				
				String to = entity.getEmail();
				String subject = "User-Registration-Management-System";
				String body ="";
				String fileName = "UnlocK_Acc_Email_Body_Templete.txt";
				
				body = readEmamailBodyContent(fileName, entity);
				
				
			boolean isSent	= mailSender.sendEmail(to, subject, body); 
			if(entity.getUid() != null && isSent)
			{
				return "Success";
				
			}
				
		return "Fail";
	}

	private String readEmamailBodyContent(String fileName, User entity) {
		String body ="";
		
		StringBuffer sb  =   new StringBuffer();
		try
		{
			FileReader fr = new FileReader(fileName);
			BufferedReader br = new BufferedReader(fr);
						
			String str = br.readLine();
			
			while (str != null)
			{
				sb.append(str);
				str= br.readLine();
			}
			body = sb.toString();
			
			body = body.replace("{fname}", entity.getFirst_name());
			body = body.replace("{lname}", entity.getLast_name());
			body = body.replace("{Temp_Pass}", entity.getPassword());
		
			
			br.close();
			
		}catch (Exception e) {
			
		}
		
		
		return body;
	}

	private String generatePswd() {
		int leftLimit = 48; //numeral 0
		int rightLimit = 122; //letter z
		int targetStringLength = 6;
		
		 Random random = new Random();
		 
		   String generatedString = random.ints(leftLimit, rightLimit+1)
				   .filter(i -> (i <= 57 || i >= 65) && (i <= 90 || i >= 97)).limit(targetStringLength)
				   .collect(StringBuilder :: new, StringBuilder::appendCodePoint, StringBuilder :: append).toString();
		   
		return generatedString;
	}

	
	@Override
	public String unLockAccount(UnLockForm unlockForm) 
	{
		if(!unlockForm.getNewPass().equals(unlockForm.getConfirmPass()))
		{
			return "Password and ConfirmedPassword should be same..";
		}
	
		User entity =	userRepository.findByEmailAndPassword(unlockForm.getEmail(),unlockForm.getTempPass());
		
		if(entity == null)
		{
			return "Invalid Credentials";
		}
		
		entity.setAcc_Status("Unlocked");
		entity.setPassword(unlockForm.getNewPass());
		
		userRepository.save(entity);
		
		return "Account Unlocked";
		
			
		}
	
	@Override
	public String loginUser(LoginForm loginform) {
		
		User entity = userRepository.findByEmailAndPassword(loginform.getEmail(), loginform.getPassword());
		if(entity ==null) 
		{
			return "Invalid Credentials..";
		}
		
		if(entity != null && entity.getAcc_Status().equals("Locked"))
		{
			return "Your Account is Locked..";
		}
		
		return "Success";
	}
	
	
	@Override
	public String forgotpwd(String email)
	{
		
		User entity = userRepository.findByEmail(email);
		
		if(entity == null)
		{
			return "Invalis Email-Id..";
			
		}
		
		String fileName ="Recover_Pass_Email_Body_Template.txt";
		
		String to = entity.getEmail();
		String subject = "Recover your password here..";
		String body = readEmamailBodyContent(fileName, entity);
		
		boolean isSent = mailSender.sendEmail(to, subject, body);
		if(!isSent)
		{
			return "ERROR";
		}
		return "Password sent to your registered email..";
		
	}
	
}
	
	
	
	
	
	
	
	
	
	
	

