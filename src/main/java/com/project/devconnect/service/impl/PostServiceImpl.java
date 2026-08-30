package com.project.devconnect.service.impl;

import com.project.devconnect.dto.post.CreatePostRequest;
import com.project.devconnect.dto.post.PostResponse;
import com.project.devconnect.dto.post.UpdatePostRequest;
import com.project.devconnect.entity.Post;
import com.project.devconnect.entity.User;
import com.project.devconnect.repository.CommentRepository;
import com.project.devconnect.repository.LikeRepository;
import com.project.devconnect.repository.PostRepository;
import com.project.devconnect.repository.UserRepository;
import com.project.devconnect.service.PostService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;
    private final CommentRepository commentRepository;

    public PostServiceImpl(
            PostRepository postRepository,
            UserRepository userRepository,
            LikeRepository likeRepository,
            CommentRepository commentRepository) {

        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.likeRepository = likeRepository;
        this.commentRepository = commentRepository;
    }

    // --------------------------------------------------
    // CREATE POST
    // --------------------------------------------------

    @Override
    public PostResponse createPost(
            String email,
            CreatePostRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Post post = new Post();

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setImageUrl(request.getImageUrl());
        post.setUser(user);

        Post savedPost = postRepository.save(post);

        return mapToResponse(savedPost, user);
    }

    // --------------------------------------------------
    // GET ALL POSTS
    // --------------------------------------------------

    @Override
    public Page<PostResponse> getAllPosts(
            int page,
            int size,
            String sortBy,
            String direction,
            String email) {

        User currentUser = getUserByEmail(email);

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        Page<Post> posts =
                postRepository.findAll(pageable);

        return posts.map(post ->
                mapToResponse(post, currentUser));
    }

    // --------------------------------------------------
    // GET SINGLE POST
    // --------------------------------------------------

    @Override
    public PostResponse getPost(
            Long id,
            String email) {

        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));

        User currentUser = getUserByEmail(email);

        return mapToResponse(post, currentUser);
    }

    // --------------------------------------------------
    // UPDATE POST
    // --------------------------------------------------

    @Override
    public PostResponse updatePost(
            Long id,
            String email,
            UpdatePostRequest request) {

        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));

        User loggedInUser = getUserByEmail(email);

        // Only owner can update
        if (!post.getUser().getId()
                .equals(loggedInUser.getId())) {

            throw new RuntimeException(
                    "You are not authorized to update this post");
        }

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setImageUrl(request.getImageUrl());

        Post updatedPost =
                postRepository.save(post);

        return mapToResponse(
                updatedPost,
                loggedInUser);
    }

    // --------------------------------------------------
    // DELETE POST
    // --------------------------------------------------

    @Override
    public void deletePost(
            Long id,
            String email) {

        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));

        User loggedInUser = getUserByEmail(email);

        // Only owner can delete
        if (!post.getUser().getId()
                .equals(loggedInUser.getId())) {

            throw new RuntimeException(
                    "You are not authorized to delete this post");
        }

        postRepository.delete(post);
    }

    // --------------------------------------------------
    // SEARCH POSTS
    // --------------------------------------------------

    @Override
    public Page<PostResponse> searchPosts(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction,
            String email) {

        User currentUser = getUserByEmail(email);

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        Page<Post> posts =
                postRepository.searchPosts(
                        keyword,
                        pageable);

        return posts.map(post ->
                mapToResponse(post, currentUser));
    }

    // --------------------------------------------------
    // GET USER
    // --------------------------------------------------

    private User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    // --------------------------------------------------
    // MAP POST TO RESPONSE
    // --------------------------------------------------

    private PostResponse mapToResponse(
            Post post,
            User currentUser) {

        boolean likedByCurrentUser = false;

        if (currentUser != null) {

            likedByCurrentUser =
                    likeRepository.existsByUserAndPost(
                            currentUser,
                            post);
        }

        return PostResponse.builder()

                .id(post.getId())

                .title(post.getTitle())

                .content(post.getContent())

                .imageUrl(post.getImageUrl())

                .createdAt(post.getCreatedAt())

                .updatedAt(post.getUpdatedAt())

                .userId(post.getUser().getId())

                .authorName(post.getUser().getName())

                .likes(
                        likeRepository.countByPost(post)
                )

                .comments(
                        commentRepository.countByPost(post)
                )

                .likedByCurrentUser(
                        likedByCurrentUser
                )

                .build();
    }
}