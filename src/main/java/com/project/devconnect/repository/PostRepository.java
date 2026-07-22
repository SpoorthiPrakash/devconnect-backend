package com.project.devconnect.repository;

import com.project.devconnect.entity.Post;
import com.project.devconnect.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByUser(User user);

    @Query("""
    SELECT p
    FROM Post p
    WHERE
    LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
    OR
    LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%'))
    OR
    LOWER(p.user.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    Page<Post> searchPosts(
            @Param("keyword") String keyword,
            Pageable pageable
    );

}