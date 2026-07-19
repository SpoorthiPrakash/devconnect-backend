package com.project.devconnect.service;

public interface LikeService {

    void likePost(Long postId, String email);

    void unlikePost(Long postId, String email);
}