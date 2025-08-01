package com.api.restapi.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.api.restapi.model.GroupsData;


public interface GroupsDataRepo extends JpaRepository<GroupsData, Integer>{
	
	GroupsData findByGroupName(String groupName);
}
