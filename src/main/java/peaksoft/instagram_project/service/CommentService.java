package peaksoft.instagram_project.service;

import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.comment.CommentRequest;
import peaksoft.instagram_project.dto.comment.CommentResponse;

import java.util.List;

public interface CommentService {

    SimpleResponse saveComment(Long postId, CommentRequest request);
    List<CommentResponse> findAllCommentsByPostId(Long postId);
    SimpleResponse deleteComment(Long commentId);
}
