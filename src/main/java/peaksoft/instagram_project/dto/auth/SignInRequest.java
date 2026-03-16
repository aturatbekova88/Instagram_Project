package peaksoft.instagram_project.dto.auth;

import jakarta.validation.constraints.NotNull;
import peaksoft.instagram_project.validation.validator.EmailAnnValid;

public record SignInRequest(
        @NotNull
        @EmailAnnValid
        String email,
        @NotNull
        String password
) {
}
