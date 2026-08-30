package com.project.devconnect.controller;

import com.project.devconnect.dto.comment.CommentResponse;
import com.project.devconnect.dto.comment.CreateCommentRequest;
import com.project.devconnect.dto.comment.UpdateCommentRequest;
import com.project.devconnect.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/api/v1/posts/{postId}/comments")
    public ResponseEntity<CommentResponse> createComment(
            @PathVariable Long postId,
            Authentication authentication,
            @Valid @RequestBody CreateCommentRequest request) {

        return ResponseEntity.ok(
                commentService.createComment(postId,
                        authentication.getName(),
                        request));
    }

    @GetMapping("/api/v1/posts/{postId}/comments")
    public ResponseEntity<List<CommentResponse>> getComments(
            @PathVariable Long postId) {

        return ResponseEntity.ok(
                commentService.getComments(postId));
    }

    @PutMapping("/api/v1/comments/{commentId}")
    public ResponseEntity<CommentResponse> updateComment(
            @PathVariable Long commentId,
            Authentication authentication,
            @Valid @RequestBody UpdateCommentRequest request) {

        return ResponseEntity.ok(
                commentService.updateComment(commentId,
                        authentication.getName(),
                        request));
    }

    @DeleteMapping("/api/v1/comments/{commentId}")
     public ResponseEntity<Void> deleteComment(
                @PathVariable Long commentId,
                Authentication authentication) {

        commentService.deleteComment(
                commentId,
                authentication.getName()
        );

        return ResponseEntity.noContent().build();
    }
}