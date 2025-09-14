package com.example.friendfinder.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class FriendRequest {

	@Id
	@GeneratedValue
	private long friendRequestId;
	
	//User from;
	//User to;
	private LocalDate dateOfRequest;
	private String message;
}
