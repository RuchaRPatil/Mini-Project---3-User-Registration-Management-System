package com.user.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user.app.model.StateMasterEntity;

@Repository
public interface StateRepository  extends JpaRepository<StateMasterEntity, Integer>
{
	public List<StateMasterEntity> findByCountryId  (Integer countryId);

}
