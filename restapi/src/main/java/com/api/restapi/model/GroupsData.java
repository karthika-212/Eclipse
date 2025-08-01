package com.api.restapi.model;


	import java.util.List;

	import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
	import jakarta.persistence.FetchType;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.ManyToMany;

	@Entity
	public class GroupsData {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int groupId;
		@Column(unique = true,nullable = false)
		private String groupName;
	    
		@ManyToMany(mappedBy = "groups", fetch = FetchType.LAZY)
		//@JsonManagedReference
		@JsonIgnore
		private List<UserDetails> userDetails;


		public int getGroupId() {
			return groupId;
		}

		public void setGroupId(int groupId) {
			this.groupId = groupId;
		}

		public String getGroupName() {
			return groupName;
		}

		public void setGroupName(String groupName) {
			this.groupName = groupName;
		}

		public List<UserDetails> getUserDetaiils() {
			return userDetails;
		}

		public void setUserDetaiils(List<UserDetails> userDetails) {
			this.userDetails = userDetails;
		}

		public GroupsData() {
			
		}

	/*	@Override
		public String toString() {
			return "GroupsData [groupId=" + groupId + ", groupName=" + groupName + ", userDetaiils=" + userDetails + "]";
		}
		*/
		
		
//		@Override
//		public String toString() {
//		    return "GroupsData [groupId=" + groupId + ", groupName=" + groupName + "]";
//		}

	}



