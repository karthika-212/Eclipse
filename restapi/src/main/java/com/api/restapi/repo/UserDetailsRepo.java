package com.api.restapi.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.restapi.model.UserDetails;

public interface UserDetailsRepo extends JpaRepository<UserDetails, Integer> {

}
