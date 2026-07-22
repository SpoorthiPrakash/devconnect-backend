package com.project.devconnect.service;

import com.project.devconnect.dto.post.CreatePostRequest;
import com.project.devconnect.dto.post.PostResponse;
import com.project.devconnect.dto.post.UpdatePostRequest;

import java.util.List;
import org.springframework.data.domain.Page;

public interface PostService {

    PostResponse createPost(String email, CreatePostRequest request);

    Page<PostResponse> getAllPosts(int page, int size, String sortBy, String direction);

    PostResponse getPost(Long id);

    PostResponse updatePost(Long id, String email, UpdatePostRequest request);

    void deletePost(Long id, String email);

    Page<PostResponse> searchPosts(
        String keyword,
        int page,
        int size,
        String sortBy,
        String direction
   );
}