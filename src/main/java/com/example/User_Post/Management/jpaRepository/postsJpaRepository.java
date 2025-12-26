package com.example.User_Post.Management.jpaRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.User_Post.Management.user.Posts;

public interface postsJpaRepository extends JpaRepository<Posts, Integer> {

}
