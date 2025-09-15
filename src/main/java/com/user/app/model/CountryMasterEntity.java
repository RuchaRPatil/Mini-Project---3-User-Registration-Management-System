package com.user.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Table(name="Country_Master")
@Data
@Entity
public class CountryMasterEntity
{
	@Id
	@Column(name="Country_Id")
	private Integer countryId;
	
	@Column(name="Country_Name")
	private String countryName;
	

}
