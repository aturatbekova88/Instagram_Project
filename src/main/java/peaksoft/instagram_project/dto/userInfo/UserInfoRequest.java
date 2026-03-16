package peaksoft.instagram_project.dto.userInfo;

import peaksoft.instagram_project.enums.Gender;

public record UserInfoRequest(
        String fullName,
        String biography,
        Gender gender,
        String image
) {
}
