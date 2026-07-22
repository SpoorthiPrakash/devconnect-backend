package com.project.devconnect.service.impl;

import com.project.devconnect.dto.post.CreatePostRequest;
import com.project.devconnect.dto.post.PostResponse;
import com.project.devconnect.dto.post.UpdatePostRequest;
import com.project.devconnect.entity.Post;
import com.project.devconnect.entity.User;
import com.project.devconnect.repository.PostRepository;
import com.project.devconnect.repository.UserRepository;
import com.project.devconnect.repository.LikeRepository;
import com.project.devconnect.service.PostService;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.project.devconnect.repository.CommentRepository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;
    private final CommentRepository commentRepository;

    public PostServiceImpl(PostRepository postRepository,
                           UserRepository userRepository, LikeRepository likeRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.likeRepository = likeRepository;
        this.commentRepository = commentRepository;
    }

    @Override
    public PostResponse createPost(String email, CreatePostRequest request) {
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = new Post();

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setImageUrl(request.getImageUrl());

        post.setUser(user);

        Post savedPost = postRepository.save(post);

        return mapToResponse(savedPost);    
    }

    @Override
    public Page<PostResponse> getAllPosts(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("asc")
        ? Sort.by(sortBy).ascending()
        : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Post> posts = postRepository.findAll(pageable);

        return posts.map(this::mapToResponse);
    }

    @Override
    public PostResponse getPost(Long id) {
        Post post = postRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Post not found"));

        return mapToResponse(post);
    }

    @Override
    public PostResponse updatePost(Long id,
                               String email,
                               UpdatePostRequest request) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        // Logged-in user
        User loggedInUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Ownership check
        if (!post.getUser().getId().equals(loggedInUser.getId())) {
            throw new RuntimeException("You are not authorized to update this post");
        }

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setImageUrl(request.getImageUrl());

        Post updatedPost = postRepository.save(post);

        return mapToResponse(updatedPost);
    }

    @Override
    public void deletePost(Long id,
                       String email) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        User loggedInUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!post.getUser().getId().equals(loggedInUser.getId())) {
            throw new RuntimeException("You are not authorized to delete this post");
        }

        postRepository.delete(post);
    }

    @Override
    public Page<PostResponse> searchPosts(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Post> posts = postRepository.searchPosts(keyword, pageable);

        return posts.map(this::mapToResponse);
}

    private PostResponse mapToResponse(Post post) {

    return PostResponse.builder()
            .id(post.getId())
            .title(post.getTitle())
            .content(post.getContent())
            .imageUrl(post.getImageUrl())
            .createdAt(post.getCreatedAt())
            .updatedAt(post.getUpdatedAt())
            .userId(post.getUser().getId())
            .authorName(post.getUser().getName())
            .likes(likeRepository.countByPost(post))
            .comments(commentRepository.countByPost(post))
            .build();
    }

}