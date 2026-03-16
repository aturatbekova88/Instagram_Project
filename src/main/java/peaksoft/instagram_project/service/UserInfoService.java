package peaksoft.instagram_project.service;

import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.userInfo.UserInfoRequest;
import peaksoft.instagram_project.dto.userInfo.UserInfoResponse;

public interface UserInfoService {

    UserInfoResponse saveUserInfo(UserInfoRequest userInfoRequest);
    UserInfoResponse findUserInfoByUserId(Long userId);
    SimpleResponse updateUserInfo(Long userId, UserInfoRequest request);
    SimpleResponse changeImage(Long userId, String newImage);
    SimpleResponse deleteImage(Long userId);
}
