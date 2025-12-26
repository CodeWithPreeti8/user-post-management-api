package com.example.User_Post.Management.jpaRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.User_Post.Management.user.User;

public interface userJpaRepository extends JpaRepository<User, Integer> {
	

}
