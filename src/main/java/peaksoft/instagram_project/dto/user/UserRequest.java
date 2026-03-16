package peaksoft.instagram_project.dto.user;

public record UserRequest(
        String userName,
        String email,
        String phoneNumber
) {
}
