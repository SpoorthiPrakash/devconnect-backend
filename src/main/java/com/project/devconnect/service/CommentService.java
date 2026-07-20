package com.project.devconnect.service;

import com.project.devconnect.dto.comment.CreateCommentRequest;
import com.project.devconnect.dto.comment.UpdateCommentRequest;
import com.project.devconnect.dto.comment.CommentResponse;

import java.util.List;

public interface CommentService {

    CommentResponse createComment(Long postId,
                                  String email,
                                  CreateCommentRequest request);

    List<CommentResponse> getComments(Long postId);

    CommentResponse updateComment(Long commentId,
                                  String email,
                                  UpdateCommentRequest request);

    void deleteComment(Long commentId,
                       String email);
}