package com.api.restapi.service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.restapi.dao.UserDetailsDao;
import com.api.restapi.model.GroupsData;
import com.api.restapi.model.UserDetails;
import com.api.restapi.repo.GroupsDataRepo;


@Service
public class UserDetailsServices {
	@Autowired
	private GroupsDataRepo groupsDataRepo;
	
	@Autowired
	private UserDetailsDao userDetailsDao;
	
	public void saveUserDetails(UserDetails userDetails) {
		if(userDetails.getGroups() != null) {
			List<GroupsData> groupData = new ArrayList<>();
			for(GroupsData groupsData : userDetails.getGroups()) {
				GroupsData checkExisitingGroup = groupsDataRepo.findByGroupName(groupsData.getGroupName());
				if(checkExisitingGroup != null) {
					groupData.add(checkExisitingGroup);
					
				}
				else {
					GroupsData saveGroup = groupsDataRepo.save(groupsData);
					groupData.add(saveGroup);
				}
			}
			userDetails.setGroups(groupData);
			
		}
		userDetailsDao.saveUserDetails(userDetails);
	}
	
	public boolean addGroups(GroupsData addingGroups) {
		GroupsData checkExisitingGroup = groupsDataRepo.findByGroupName(addingGroups.getGroupName());
		if(checkExisitingGroup == null) {
			userDetailsDao.saveGroupsData(addingGroups);
			return true;
			
		}
		else {
			return false;
		}
	}
	
	public Optional<UserDetails> getUserByIdMethod(int userId) {
		return userDetailsDao.getUserById(userId);
	}
	public Optional<GroupsData> getGroupByIdMethod(int groupId) {
		return userDetailsDao.getGroupsById(groupId);
	}
}



