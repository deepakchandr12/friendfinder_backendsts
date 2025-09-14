package com.example.friendfinder.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.friendfinder.entity.Complaint;

import lombok.Data;

@Data
public class ComplaintOutputDto {
	private long userId;
	private String username;
	private String firstName;
	private String lastName;
	private String email;
	private String mobile;
	private String school;
	private String college;
	private String status;
	private List<Complaint> complaint;
	
}
