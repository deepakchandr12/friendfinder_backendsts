package com.example.friendfinder.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.friendfinder.entity.ErrorResponse;

@ControllerAdvice
public class FriendFinderExceptionHandler {
	@ExceptionHandler(ComplaintNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleException(ComplaintNotFoundException exception){
	//Create ErrorResponse Obj
	ErrorResponse error = new ErrorResponse();
	
	//Update error obj with values
	error.setStatus(HttpStatus.NOT_FOUND.value()); //404 not found
	error.setMessage(exception.getMessage()); //get message from exception
	error.setTimeStamp(LocalDateTime.now()); //system time
	
	//return responsiEntity obj
	return new ResponseEntity<>(error, HttpStatus.NOT_FOUND); //404 not found
	}
}
