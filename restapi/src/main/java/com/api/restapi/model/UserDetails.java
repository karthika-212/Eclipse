package com.api.restapi.model;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;

	@Entity
	public class UserDetails {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		
		private int userId;
	    private String name;
	    private String type;
	    private String status;
	    private String department;
	    @Column(nullable = false, unique = true)
	    private String email;
	    private String location;
	    private LocalDate joinDate;
	    private LocalDate endDate;
	    private LocalDate createdDate;
	    private LocalDate modifiedDate;
	    @ManyToMany
	    @JsonIgnore
	   // @JsonBackReference
	    @JoinTable(name = "demo_groups_mapping", joinColumns = @JoinColumn(name = "userId"), inverseJoinColumns = @JoinColumn(name = "groupId"))
	    private List<GroupsData> groups;
		public int getUserId() {
			return userId;
		}
		public void setUserId(int userId) {
			this.userId = userId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public LocalDate getJoinDate() {
			return joinDate;
		}
		public void setJoinDate(LocalDate joinDate) {
			this.joinDate = joinDate;
		}
		public LocalDate getEndDate() {
			return endDate;
		}
		public void setEndDate(LocalDate endDate) {
			this.endDate = endDate;
		}
		public LocalDate getCreatedDate() {
			return createdDate;
		}
		public void setCreatedDate(LocalDate createdDate) {
			this.createdDate = createdDate;
		}
		public LocalDate getModifiedDate() {
			return modifiedDate;
		}
		public void setModifiedDate(LocalDate modifiedDate) {
			this.modifiedDate = modifiedDate;
		}
		public List<GroupsData> getGroups() {
			return groups;
		}
		public void setGroups(List<GroupsData> groups) {
			this.groups = groups;
		}
		public UserDetails() {
			this.createdDate = LocalDate.now();
			this.modifiedDate = LocalDate.now();
			
		}
	    
	    
	}



