package com.api.restapi.dao;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.api.restapi.model.GroupsData;
import com.api.restapi.model.UserDetails;
import com.api.restapi.repo.GroupsDataRepo;
import com.api.restapi.repo.UserDetailsRepo;



@Repository
public class UserDetailsDao {

	@Autowired
	private UserDetailsRepo userDetailsRepo;
	@Autowired
	private GroupsDataRepo groupsDataRepo;
	
	
	public UserDetails saveUserDetails(UserDetails userDetails) {
		return userDetailsRepo.save(userDetails);
	}
	
	public GroupsData saveGroupsData(GroupsData groupsData) {
		return groupsDataRepo.save(groupsData);
	}
	
	
	public Optional<UserDetails> getUserById(int userId) {
		return userDetailsRepo.findById(userId);
	}
	
	public Optional<GroupsData> getGroupsById(int groupId) {
		return groupsDataRepo.findById(groupId);
	}
	
	
}
