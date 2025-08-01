package com.api.restapi.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.api.restapi.model.GroupsData;
import com.api.restapi.model.UserDetails;
import com.api.restapi.service.UserDetailsServices;

@RestController

public class UserDetailsController {
	@Autowired
	private UserDetailsServices userDetailsServices;

	@PostMapping("/users")
	public ResponseEntity<?> saveDemoUser(@RequestBody UserDetails userDetails) {
		try {
			userDetailsServices.saveUserDetails(userDetails);
			return ResponseEntity.status(200).body(Map.of("message", userDetails.getName() + " inserted succesfully.",
					"userid", userDetails.getUserId()));
		} catch (Exception e) {
			return ResponseEntity.status(500).body(Map.of("message", userDetails.getName() + "  not inserted"));
		}
	}

	@PostMapping("/groups")
	public ResponseEntity<?> saveGroups(@RequestBody GroupsData groupsData) {
		try {
			boolean isSaved = userDetailsServices.addGroups(groupsData);
			if (isSaved) {
				return ResponseEntity.status(201).body(Map.of("message", "Group inserted successfully."));
			} else {
				return ResponseEntity.status(409).body(Map.of("message", "Group already exists."));
			}
		} catch (Exception e) {
			return ResponseEntity.status(500).body(Map.of("message", "Group not inserted.", "error", e.getMessage()));
		}
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<?> getUsers(@PathVariable("id") int userId) {
		Optional<UserDetails> userOpt = userDetailsServices.getUserByIdMethod(userId);
		if (userOpt.isPresent()) {
			return ResponseEntity.ok(userOpt.get());
		} else {
			return ResponseEntity.status(404).body(Map.of("message", " user not found"));
		}
	}

	@GetMapping("/groups/{id}")
	public ResponseEntity<?> getGroups(@PathVariable("id") int groupId) {
		Optional<GroupsData> groupsOpt = userDetailsServices.getGroupByIdMethod(groupId);
		if (groupsOpt.isPresent()) {
			return ResponseEntity.ok(groupsOpt.get());
		} else {
			return ResponseEntity.status(404).body(Map.of("message", " group not found"));
		}

	}

}
