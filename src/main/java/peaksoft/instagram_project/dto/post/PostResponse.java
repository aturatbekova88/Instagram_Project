package peaksoft.instagram_project.dto.post;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record PostResponse(
        Long id,
        String title,
        String description,
        String username,
        String imageUrl,
        List<String> collabUsers, //список юзеров, которых отметили
        LocalDateTime createdAt
) {
}
