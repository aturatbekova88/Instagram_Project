package peaksoft.instagram_project.dto.follower;

import lombok.Builder;

@Builder
public record FollowerUserResponse(//(для списков подписчиков и поиска)
        Long id,
        String userName,
        String image
) {
}
