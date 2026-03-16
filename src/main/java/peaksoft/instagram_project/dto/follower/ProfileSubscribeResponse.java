package peaksoft.instagram_project.dto.follower;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record ProfileSubscribeResponse(
        String buttonText, // "Подписаться" или "Отменить подписку"
        boolean isSubscribed,
        HttpStatus httpStatus
) {
}
