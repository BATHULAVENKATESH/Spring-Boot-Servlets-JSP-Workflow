package com.example.springbootwiththymeleafapp01.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springbootwiththymeleafapp01.model.User;

public interface UserRepo extends JpaRepository<User,Integer>{

}
