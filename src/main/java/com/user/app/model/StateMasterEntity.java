package com.user.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name="State_Master")
public class StateMasterEntity 
{
	@Id
	@Column(name ="State_Id")
	private Integer stateid;
	
	@Column(name ="State_Name")
	private String stateName;
	
	@Column(name ="Country_Id")
	private Integer countryId;
		
	
}
