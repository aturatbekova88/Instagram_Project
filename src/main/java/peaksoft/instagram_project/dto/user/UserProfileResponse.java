package peaksoft.instagram_project.dto.user;

import lombok.Builder;
import peaksoft.instagram_project.dto.post.PostResponse;

import java.util.List;

@Builder
public record UserProfileResponse(
        Long id,
        String username,
        String image,
        String fullName,
        int subscribersCount,
        int subscriptionCount,
        List<UserPostResponse> posts
) {
}
