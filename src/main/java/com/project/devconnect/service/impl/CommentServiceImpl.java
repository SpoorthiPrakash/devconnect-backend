package com.project.devconnect.service.impl;

import com.project.devconnect.dto.comment.CommentResponse;
import com.project.devconnect.dto.comment.CreateCommentRequest;
import com.project.devconnect.dto.comment.UpdateCommentRequest;
import com.project.devconnect.entity.Comment;
import com.project.devconnect.entity.Post;
import com.project.devconnect.entity.User;
import com.project.devconnect.repository.CommentRepository;
import com.project.devconnect.repository.PostRepository;
import com.project.devconnect.repository.UserRepository;
import com.project.devconnect.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public CommentServiceImpl(CommentRepository commentRepository,
                              UserRepository userRepository,
                              PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Override
    public CommentResponse createComment(Long postId,
                                         String email,
                                         CreateCommentRequest request) {
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = new Comment();

        comment.setContent(request.getContent());
        comment.setUser(user);
        comment.setPost(post);

        Comment savedComment = commentRepository.save(comment);

        return mapToResponse(savedComment);
    }

    @Override
    public List<CommentResponse> getComments(Long postId) {
        Post post = postRepository.findById(postId)
        .orElseThrow(() -> new RuntimeException("Post not found"));

        return commentRepository.findByPostOrderByCreatedAtAsc(post)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CommentResponse updateComment(Long commentId,
                                         String email,
                                         UpdateCommentRequest request) {
        User loggedInUser = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        if (!comment.getUser().getId().equals(loggedInUser.getId())) {
            throw new RuntimeException("You are not authorized to edit this comment");
        }

        comment.setContent(request.getContent());

        Comment updatedComment = commentRepository.save(comment);

        return mapToResponse(updatedComment);
    }

    @Override
    public void deleteComment(Long commentId,
                              String email) {
        User loggedInUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        if (!comment.getUser().getId().equals(loggedInUser.getId())) {
            throw new RuntimeException("You are not authorized to delete this comment");
        }

        commentRepository.delete(comment);

    }

    private CommentResponse mapToResponse(Comment comment) {

    return CommentResponse.builder()
            .id(comment.getId())
            .content(comment.getContent())
            .userId(comment.getUser().getId())
            .authorName(comment.getUser().getName())
            .postId(comment.getPost().getId())
            .createdAt(comment.getCreatedAt())
            .build();
    }
}