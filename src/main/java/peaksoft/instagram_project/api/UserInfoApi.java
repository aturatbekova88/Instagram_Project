package peaksoft.instagram_project.api;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.image.AvatarRequest;
import peaksoft.instagram_project.dto.userInfo.UserInfoRequest;
import peaksoft.instagram_project.dto.userInfo.UserInfoResponse;
import peaksoft.instagram_project.service.UserInfoService;

@RestController
@RequestMapping("/api/userInfos")
@RequiredArgsConstructor
public class UserInfoApi {

    private final UserInfoService userInfoService;

    @PostMapping("/save")
    public UserInfoResponse saveUserInfo(@RequestBody UserInfoRequest request) {
        return userInfoService.saveUserInfo(request);
    }

    @GetMapping("/{userId}")
    public UserInfoResponse findByUserId(@PathVariable Long userId) {
        return userInfoService.findUserInfoByUserId(userId);
    }

    @PutMapping("/update/{userId}")
    public SimpleResponse update(@PathVariable Long userId, @RequestBody UserInfoRequest request) {
        return userInfoService.updateUserInfo(userId, request);
    }

    @PatchMapping("/image/{userId}")
    public SimpleResponse changeImage(@PathVariable Long userId, @RequestParam String newImage) {
        return userInfoService.changeImage(userId, newImage);
    }

    @DeleteMapping("/image/{userId}")
    public SimpleResponse deleteImage(@PathVariable Long userId) {
        return userInfoService.deleteImage(userId);
    }
}
