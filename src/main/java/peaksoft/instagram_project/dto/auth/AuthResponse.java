package peaksoft.instagram_project.dto.auth;

import lombok.Builder;
import peaksoft.instagram_project.enums.Role;

@Builder
public record AuthResponse(
        Long id,
        String token,
        Role role
) {
}
