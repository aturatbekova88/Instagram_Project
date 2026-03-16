package peaksoft.instagram_project.service;

import peaksoft.instagram_project.dto.SimpleResponse;

public interface LikeService {

    SimpleResponse likeForPost(Long postId);
    SimpleResponse likeForComment(Long commentId);
}
