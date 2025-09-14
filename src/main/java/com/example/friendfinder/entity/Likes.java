package com.example.friendfinder.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Likes {

	@Id
	@GeneratedValue
	private long likeId;
	
	private Boolean isLiked;
	//User user;
}
