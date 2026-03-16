package peaksoft.instagram_project.dto.user;

import jakarta.validation.constraints.Email;
import lombok.Builder;

@Builder
public record UserResponse(
        Long id,
        String userName,
        @Email(message = "Email должен содержать символ '@'")
        String email,
        String phoneNumber
) {
}
