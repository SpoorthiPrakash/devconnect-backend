package com.project.devconnect.controller;

import com.project.devconnect.dto.post.CreatePostRequest;
import com.project.devconnect.dto.post.PostResponse;
import com.project.devconnect.dto.post.UpdatePostRequest;
import com.project.devconnect.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            Authentication authentication,
            @Valid @RequestBody CreatePostRequest request) {

        return ResponseEntity.ok(
                postService.createPost(authentication.getName(), request));
    }

    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts() {

        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPost(@PathVariable Long id) {

        return ResponseEntity.ok(postService.getPost(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable Long id,
            Authentication authentication,
            @Valid @RequestBody UpdatePostRequest request) {

        return ResponseEntity.ok(
                postService.updatePost(id, authentication.getName(), request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
            @PathVariable Long id,
            Authentication authentication) {

        postService.deletePost(id, authentication.getName());

        return ResponseEntity.noContent().build();
    }
}