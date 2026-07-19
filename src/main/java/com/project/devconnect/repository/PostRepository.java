package com.project.devconnect.repository;

import com.project.devconnect.entity.Post;
import com.project.devconnect.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByUser(User user);

}