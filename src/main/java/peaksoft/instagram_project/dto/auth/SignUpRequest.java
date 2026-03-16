package peaksoft.instagram_project.dto.auth;

import jakarta.validation.constraints.NotNull;
import peaksoft.instagram_project.enums.Role;
import peaksoft.instagram_project.validation.validator.EmailAnnValid;
import peaksoft.instagram_project.validation.validator.PasswordAnnValid;
import peaksoft.instagram_project.validation.validator.PhoneNumberAnnValid;
import peaksoft.instagram_project.validation.validator.UserNameAnnValid;

public record SignUpRequest(
        @NotNull
        @UserNameAnnValid
        String userName,
        @NotNull
        @PasswordAnnValid
        String password,
        @NotNull
        @EmailAnnValid
        String email,
        @NotNull
        @PhoneNumberAnnValid
        String phoneNumber
) {
}
