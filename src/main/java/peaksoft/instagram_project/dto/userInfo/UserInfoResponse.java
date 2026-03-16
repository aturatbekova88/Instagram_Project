package peaksoft.instagram_project.dto.userInfo;

import lombok.Builder;
import peaksoft.instagram_project.enums.Gender;

@Builder
public record UserInfoResponse(
        Long id,
        String fullName,
        String biography,
        String image,
        Gender gender
) {
}
