package com.example.friendfinder.entity;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;

@Entity
public class Polls {

	@Id
	@GeneratedValue
	private long pollId;
	
	private String question;
	
	@Column
	@ElementCollection
	private List<String> answers;
	
	/*
	@OneToMany(cascade=CascadeType.ALL)
	@JoinColumn(name="polls_options_fk")
	private List<Options> options;
	*/
	private LocalDate createdOn;
}
