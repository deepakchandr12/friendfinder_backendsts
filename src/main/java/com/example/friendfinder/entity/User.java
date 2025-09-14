package com.example.friendfinder.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User implements Serializable{

	@Id
	@GeneratedValue
	private long userId;
	
	private String firstName;
	private String lastName;
	private LocalDate dob;
	private String email;
	private String mobile;
	private String school;
	private String college;
	private String username;
	private String password;
	//user is active or blocked
	private String status;
	//user or admin 
	private String role;
	
	//Relationships
	
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="user_address_fk")
	private Address address;
	
	@ManyToMany(cascade = {CascadeType.MERGE, CascadeType.PERSIST,CascadeType.REFRESH})
	@JoinTable(
			name = "user_request",
			joinColumns = {@JoinColumn(name="user_Id")},
			inverseJoinColumns = {@JoinColumn(name="request_Id")}
			)
	private List<FriendRequest> request;
	
	@OneToMany(cascade=CascadeType.ALL)
	@JoinColumn(name="user_posts_fk")
	private List<Posts> posts;
	
	@OneToMany(cascade=CascadeType.ALL)
	@JoinColumn(name="user_complaint_fk")
	private List<Complaint> complaint;
	
	@OneToMany(cascade=CascadeType.ALL)
	@JoinColumn(name="user_comments_fk")
	private List<Comment> comments;
	
	@OneToMany(cascade=CascadeType.ALL)
	@JoinColumn(name="user_likes_fk")
	private List<Likes> likes;
	
	@ManyToOne
	private User friendsList;
	
	@OneToMany(mappedBy = "friendsList")
	private List<User> friend;
	
	/*@ManyToMany(cascade = {CascadeType.MERGE, CascadeType.PERSIST,CascadeType.REFRESH})
	@JoinTable(
			name = "user_polls",
			joinColumns = {@JoinColumn(name="user_Id")},
			inverseJoinColumns = {@JoinColumn(name="poll_Id")}
			)
	private List<Polls> polls;
	*/
	
}