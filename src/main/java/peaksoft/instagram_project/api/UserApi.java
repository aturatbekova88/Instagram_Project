package peaksoft.instagram_project.api;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.follower.FollowerUserResponse;
import peaksoft.instagram_project.dto.user.*;
import peaksoft.instagram_project.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserApi {

    private final UserService userService;

    @GetMapping("/search")
    public List<FollowerUserResponse> search(@RequestParam String name) {
        return userService.search(name);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/all-users")
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}/user-profile")
    public UserProfileResponse getProfile(@PathVariable Long id) {
        return userService.userProfile(id);
    }

    @PutMapping("/{id}/update")
    public SimpleResponse updateUser(@PathVariable Long id, @RequestBody UserRequest userRequest) {
        return userService.updateUser(id, userRequest);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse deleteUser(@PathVariable Long id) {
        return userService.deleteUserById(id);
    }
}
