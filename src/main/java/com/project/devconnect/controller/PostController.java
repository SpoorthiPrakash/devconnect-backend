package com.project.devconnect.controller;

import com.project.devconnect.dto.post.CreatePostRequest;
import com.project.devconnect.dto.post.PostResponse;
import com.project.devconnect.dto.post.UpdatePostRequest;
import com.project.devconnect.service.PostService;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // --------------------------------------------------
    // CREATE
    // --------------------------------------------------

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @RequestBody CreatePostRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        PostResponse response =
                postService.createPost(
                        email,
                        request);

        return ResponseEntity.ok(response);
    }

    // --------------------------------------------------
    // GET ALL
    // --------------------------------------------------

    @GetMapping
    public ResponseEntity<Page<PostResponse>> getAllPosts(
            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            @RequestParam(defaultValue = "desc")
            String direction,

            Authentication authentication) {

        String email = authentication.getName();

        Page<PostResponse> response =
                postService.getAllPosts(
                        page,
                        size,
                        sortBy,
                        direction,
                        email);

        return ResponseEntity.ok(response);
    }

    // --------------------------------------------------
    // GET SINGLE POST
    // --------------------------------------------------

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPost(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        PostResponse response =
                postService.getPost(
                        id,
                        email);

        return ResponseEntity.ok(response);
    }

    // --------------------------------------------------
    // UPDATE
    // --------------------------------------------------

    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable Long id,
            @RequestBody UpdatePostRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        PostResponse response =
                postService.updatePost(
                        id,
                        email,
                        request);

        return ResponseEntity.ok(response);
    }

    // --------------------------------------------------
    // DELETE
    // --------------------------------------------------

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        postService.deletePost(
                id,
                email);

        return ResponseEntity.noContent().build();
    }

    // --------------------------------------------------
    // SEARCH
    // --------------------------------------------------

    @GetMapping("/search")
    public ResponseEntity<Page<PostResponse>> searchPosts(
            @RequestParam String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            @RequestParam(defaultValue = "desc")
            String direction,

            Authentication authentication) {

        String email = authentication.getName();

        Page<PostResponse> response =
                postService.searchPosts(
                        keyword,
                        page,
                        size,
                        sortBy,
                        direction,
                        email);

        return ResponseEntity.ok(response);
    }
}