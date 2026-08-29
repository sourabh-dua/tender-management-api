package com.tmapi.tendermgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tmapi.tendermgmt.model.UserModel;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Integer>{

	UserModel findByUsername(String username);

	UserModel findByUsernameOrEmail(String username, String email);

}
