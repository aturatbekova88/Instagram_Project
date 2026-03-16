package peaksoft.instagram_project.api;


import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.comment.CommentRequest;
import peaksoft.instagram_project.dto.comment.CommentResponse;
import peaksoft.instagram_project.service.CommentService;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentApi {

    private final CommentService commentService;

    @PostMapping("/{postId}")
    public SimpleResponse saveComment(@PathVariable Long postId,
                                      @RequestBody CommentRequest request) {
        return commentService.saveComment(postId, request);
    }

    @GetMapping("/{postId}")
    public List<CommentResponse> findAllComments(@PathVariable Long postId) {
        return commentService.findAllCommentsByPostId(postId);
    }

    @DeleteMapping("/{commentId}")
    public SimpleResponse deleteComment(@PathVariable Long commentId) {
        return commentService.deleteComment(commentId);
    }
}
