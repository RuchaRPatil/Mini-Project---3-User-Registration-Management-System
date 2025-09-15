package com.user.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user.app.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>
{

	User findByEmailAndPassword(String email, String tempPass);

	User findByEmail(String email);

	//User findByEmailAndPassword(String email, String tempPass);

}
