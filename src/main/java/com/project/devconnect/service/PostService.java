package com.project.devconnect.service;

import com.project.devconnect.dto.post.CreatePostRequest;
import com.project.devconnect.dto.post.PostResponse;
import com.project.devconnect.dto.post.UpdatePostRequest;

import java.util.List;
import org.springframework.data.domain.Page;
import com.project.devconnect.entity.User;

public interface PostService {

    PostResponse createPost(String email, CreatePostRequest request);

    Page<PostResponse> getAllPosts(int page, int size, String sortBy, String direction, String email);

    PostResponse getPost(Long id, String email);

    PostResponse updatePost(Long id, String email, UpdatePostRequest request);

    void deletePost(Long id, String email);


    Page<PostResponse> searchPosts(
        String keyword,
        int page,
        int size,
        String sortBy,
        String direction,
        String email
   );
}