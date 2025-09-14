package com.example.friendfinder.entity;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;
import javax.persistence.Table;

@Entity
@Table(name = "user_polls")
public class SelectedOption {

	   @EmbeddedId
	   SelectedOptionKey id;

	    @ManyToOne
	    @MapsId("userId")
	    @JoinColumn(name = "user_id")
	    User user;

	    @ManyToOne
	    @MapsId("pollId")
	    @JoinColumn(name = "poll_id")
	    Polls poll;

	    String selected_option;
}
