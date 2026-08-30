package com.project.devconnect.repository;

import com.project.devconnect.entity.Like;
import com.project.devconnect.entity.Post;
import com.project.devconnect.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like,Long> {

    Optional<Like> findByUserAndPost(User user, Post post);

    long countByPost(Post post);

    void deleteByUserAndPost(User user, Post post);
    
    boolean existsByUserAndPost(User user, Post post);
}