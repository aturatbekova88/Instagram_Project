package peaksoft.instagram_project.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import peaksoft.instagram_project.config.jwt.JwtService;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.image.AvatarRequest;
import peaksoft.instagram_project.dto.userInfo.UserInfoRequest;
import peaksoft.instagram_project.dto.userInfo.UserInfoResponse;
import peaksoft.instagram_project.entity.User;
import peaksoft.instagram_project.entity.UserInfo;
import peaksoft.instagram_project.exception.AlreadyExistsException;
import peaksoft.instagram_project.exception.NotFoundException;
import peaksoft.instagram_project.exception.UserMismatchException;
import peaksoft.instagram_project.repository.UserInfoRepository;
import peaksoft.instagram_project.repository.UserRepository;
import peaksoft.instagram_project.service.UserInfoService;

@Service
@Transactional
@RequiredArgsConstructor
public class UserInfoServiceImpl implements UserInfoService {

    private final UserInfoRepository userInfoRepository;
    private final JwtService jwtService;

    @Override
    public UserInfoResponse saveUserInfo(UserInfoRequest userInfoRequest) {
        User currentUser = jwtService.checkToken();

        if (currentUser.getUserInfo() != null) {
            throw new AlreadyExistsException("Информация о пользователе уже существует.");
        }

        UserInfo info = new UserInfo();
        info.setFullName(userInfoRequest.fullName());
        info.setBiography(userInfoRequest.biography());
        info.setGender(userInfoRequest.gender());
        info.setImage(userInfoRequest.image());

        info.setUser(currentUser);
        currentUser.setUserInfo(info);

        userInfoRepository.save(info);

        return mapToResponse(info);
    }

    @Override
    public UserInfoResponse findUserInfoByUserId(Long userId) {
        UserInfo info = userInfoRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("Информация для пользователя с id " + userId + " не найдена"));
        return mapToResponse(info);
    }

    @Override
    public SimpleResponse updateUserInfo(Long userId, UserInfoRequest request) {
        User currentUser = jwtService.checkToken();

        if (!currentUser.getId().equals(userId)) {
            throw new UserMismatchException("Вы можете редактировать только свой профиль!");
        }

        UserInfo info = userInfoRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("UserInfo не найден"));

        info.setFullName(request.fullName());
        info.setBiography(request.biography());
        info.setGender(request.gender());

        return new SimpleResponse(HttpStatus.OK, "Данные успешно обновлены");
    }

    @Override
    public SimpleResponse changeImage(Long userId, String newImage) {
        User currentUser = jwtService.checkToken();
        if (!currentUser.getId().equals(userId)) {
            throw new UserMismatchException("Вы можете менять только свое фото!");
        }

        UserInfo info = userInfoRepository.findByUserId(userId).orElseThrow();
        info.setImage(newImage);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Image successfully updated")
                .build();
    }

    @Override
    public SimpleResponse deleteImage(Long userId) {
        User currentUser = jwtService.checkToken();
        if (!currentUser.getId().equals(userId)) {
            throw new UserMismatchException("Вы можете удалить только свое фото!");
        }

        UserInfo info = userInfoRepository.findByUserId(userId).orElseThrow();
        info.setImage(null);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Image successfully deleted")
                .build();
    }

    private UserInfoResponse mapToResponse(UserInfo info) {
        return UserInfoResponse.builder()
                .id(info.getId())
                .fullName(info.getFullName())
                .biography(info.getBiography())
                .image(info.getImage())
                .gender(info.getGender())
                .build();
    }
}
