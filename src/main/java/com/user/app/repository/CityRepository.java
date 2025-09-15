package com.user.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user.app.model.CityMasterEntity;
import com.user.app.model.StateMasterEntity;

@Repository
public interface CityRepository  extends JpaRepository<CityMasterEntity, Integer>{

	public List<CityMasterEntity> findByStateId (Integer stateId);
	
	
	

}
