package peaksoft.instagram_project.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import peaksoft.instagram_project.dto.auth.AuthResponse;
import peaksoft.instagram_project.dto.auth.SignInRequest;
import peaksoft.instagram_project.dto.auth.SignUpRequest;
import peaksoft.instagram_project.service.UserService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationApi {

    private final UserService userService;

    @PostMapping("/signUp")
    public AuthResponse signUp(@Valid @RequestBody SignUpRequest userSignUpRequest){
        return userService.signUp(userSignUpRequest);
    }

    @PostMapping("/signin")
    public AuthResponse signIn(@Valid @RequestBody SignInRequest signInRequest){
        return userService.signIn(signInRequest);
    }
}
