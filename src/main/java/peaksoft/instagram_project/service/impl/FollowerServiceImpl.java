package peaksoft.instagram_project.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.instagram_project.config.jwt.JwtService;
import peaksoft.instagram_project.dto.follower.FollowerUserResponse;
import peaksoft.instagram_project.dto.follower.ProfileSubscribeResponse;
import peaksoft.instagram_project.entity.Follower;
import peaksoft.instagram_project.entity.User;
import peaksoft.instagram_project.exception.AccessIsDeniedException;
import peaksoft.instagram_project.exception.AlreadyExistsException;
import peaksoft.instagram_project.exception.BadRequestException;
import peaksoft.instagram_project.exception.NotFoundException;
import peaksoft.instagram_project.repository.FollowerRepository;
import peaksoft.instagram_project.repository.UserRepository;
import peaksoft.instagram_project.service.FollowerService;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class FollowerServiceImpl implements FollowerService {

    private final FollowerRepository followerRepository;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Override
    public ProfileSubscribeResponse subscribe(Long targetId) {
        User currentUser = jwtService.checkToken();
        User targetUser = userRepository.findById(targetId)
                .orElseThrow(() -> new NotFoundException("Пользователь не найден!"));

        if (currentUser.getId().equals(targetId)) {
            throw new BadRequestException("Вы не можете подписаться на самого себя!");
        }

        Follower currentFollower = getOrCreateFollower(currentUser);
        Follower targetFollower = getOrCreateFollower(targetUser);

        String message;
        boolean isSubscribed;

        if (currentFollower.getSubscriptions().contains(targetUser)) {
            // ОТПИСКА
            currentFollower.getSubscriptions().remove(targetUser);
            targetFollower.getSubscribers().remove(currentUser);
            message = "Подписаться";
            isSubscribed = false;
        } else {
            // ПОДПИСКА
            currentFollower.getSubscriptions().add(targetUser);
            targetFollower.getSubscribers().add(currentUser);
            message = "Отменить подписку";
            isSubscribed = true;
        }

        return ProfileSubscribeResponse.builder()
                .buttonText(message)
                .isSubscribed(isSubscribed)
                .httpStatus(HttpStatus.OK)
                .build();
    }

    @Override
    public List<FollowerUserResponse> search(String query) {
        return userRepository.searchUsers(query).stream()
                .map(this::mapToFollowerUserResponse)
                .toList();
    }

    @Override
    public List<FollowerUserResponse> getAllSubscribersByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь не найден"));

        Follower follower = getOrCreateFollower(user);
        return follower.getSubscribers().stream()
                .map(this::mapToFollowerUserResponse)
                .toList();
    }

    @Override
    public List<FollowerUserResponse> getAllSubscriptionsByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь не найден"));

        Follower follower = getOrCreateFollower(user);
        return follower.getSubscriptions().stream()
                .map(this::mapToFollowerUserResponse)
                .toList();
    }

    // Вспомогательный метод для маппинга
    private FollowerUserResponse mapToFollowerUserResponse(User user) {
        return FollowerUserResponse.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .image(user.getUserInfo() != null ? user.getUserInfo().getImage() : null)
                .build();
    }

    // Вспомогательный метод для получения или создания сущности Follower
    private Follower getOrCreateFollower(User user) {
        if (user.getFollower() != null) {
            return user.getFollower();
        }
        Follower newFollower = new Follower();
        newFollower.setUser(user);
        return followerRepository.save(newFollower);
    }
}
