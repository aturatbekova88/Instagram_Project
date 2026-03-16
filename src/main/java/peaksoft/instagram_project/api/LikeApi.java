package peaksoft.instagram_project.api;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.service.LikeService;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeApi {

    private final LikeService likeService;

    @PostMapping("/post/{postId}")
    public SimpleResponse likePost(@PathVariable Long postId) {
        return likeService.likeForPost(postId);
    }

    @PostMapping("/comment/{commentId}")
    public SimpleResponse likeComment(@PathVariable Long commentId) {
        return likeService.likeForComment(commentId);
    }
}
