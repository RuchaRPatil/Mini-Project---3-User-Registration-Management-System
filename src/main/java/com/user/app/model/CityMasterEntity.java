package com.user.app.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name ="City_Master")
public class CityMasterEntity 
{
	@Id
	private Integer cityId;
	
	private String cityName;
	
	private Integer stateId;

}
