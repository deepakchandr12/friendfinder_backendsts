package com.example.friendfinder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.friendfinder.entity.User;

public interface IUserRepository extends JpaRepository<User, Long> {

}
