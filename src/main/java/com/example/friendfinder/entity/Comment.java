package com.example.friendfinder.entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Comment {

	@Id
	@GeneratedValue
	private long commentId;
	
	private String commentText;
	private LocalDateTime createdOn;
}
