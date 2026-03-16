package peaksoft.instagram_project.dto.user;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record UserPostResponse(
        Long id,
        String title,
        String description,
        LocalDateTime createdAt
) {
}
