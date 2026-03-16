package peaksoft.instagram_project.dto.post;

import java.util.List;

public record PostRequest(
        String title,
        String description,
        List<String> images,
        List<String> collabUsernames //список никнеймов тех, кого отмечаем
) {
}
