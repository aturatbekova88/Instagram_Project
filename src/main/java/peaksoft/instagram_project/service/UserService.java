package peaksoft.instagram_project.service;

import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.auth.AuthResponse;
import peaksoft.instagram_project.dto.auth.SignInRequest;
import peaksoft.instagram_project.dto.auth.SignUpRequest;
import peaksoft.instagram_project.dto.follower.FollowerUserResponse;
import peaksoft.instagram_project.dto.user.*;

import java.util.List;

public interface UserService {

    AuthResponse signUp(SignUpRequest signUpRequest);
    AuthResponse signIn(SignInRequest signInRequest);

    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    SimpleResponse updateUser(Long id, UserRequest userRequest);
    SimpleResponse deleteUserById(Long id);

    UserProfileResponse userProfile(Long id);
    List<FollowerUserResponse> search(String name);
}
