package peaksoft.instagram_project.service.impl;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import peaksoft.instagram_project.config.jwt.JwtService;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.auth.AuthResponse;
import peaksoft.instagram_project.dto.auth.SignInRequest;
import peaksoft.instagram_project.dto.auth.SignUpRequest;
import peaksoft.instagram_project.dto.follower.FollowerUserResponse;
import peaksoft.instagram_project.dto.post.PostResponse;
import peaksoft.instagram_project.dto.user.*;
import peaksoft.instagram_project.entity.*;
import peaksoft.instagram_project.enums.Role;
import peaksoft.instagram_project.exception.AccessIsDeniedException;
import peaksoft.instagram_project.exception.AlreadyExistsException;
import peaksoft.instagram_project.exception.NotFoundException;
import peaksoft.instagram_project.exception.UserMismatchException;
import peaksoft.instagram_project.repository.FollowerRepository;
import peaksoft.instagram_project.repository.UserRepository;
import peaksoft.instagram_project.service.UserService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @PostConstruct
    private void initAdmin() {
        if (!userRepository.existsByEmail("admin@gmail.com")) {
            User admin = User.builder()
                    .userName("admin")
                    .email("admin@gmail.com")
                    .password(passwordEncoder.encode("admin123"))
                    .phoneNumber("+996700000000")
                    .role(Role.ADMIN)
                    .build();

            UserInfo userInfo = new UserInfo();
            userInfo.setUser(admin);
            admin.setUserInfo(userInfo);

            Follower follower = new Follower();
            follower.setUser(admin);
            admin.setFollower(follower);

            userRepository.save(admin);
            System.out.println("Администратор успешно создан!");
        }
    }

    @Override
    public AuthResponse signUp(SignUpRequest signUpRequest) {
        // 1. Проверка на уникальность
        if (userRepository.existsByEmail(signUpRequest.email())) {
            throw new AlreadyExistsException("Email " + signUpRequest.email() + " уже занят!");
        }
        if (userRepository.existsByUserName(signUpRequest.userName())) {
            throw new AlreadyExistsException("Username " + signUpRequest.userName() + " уже занят!");
        }

        // 2. Создание пользователя (Роль всегда USER для безопасности)
        User user = User.builder()
                .userName(signUpRequest.userName())
                .email(signUpRequest.email())
                .password(passwordEncoder.encode(signUpRequest.password()))
                .phoneNumber(signUpRequest.phoneNumber())
                .role(Role.USER)
                .build();

        // 3. Инициализация связей (UserInfo и Follower)
        // Благодаря CascadeType.ALL в Entity User, они сохранятся автоматически
        UserInfo userInfo = new UserInfo();
        userInfo.setUser(user);
        user.setUserInfo(userInfo);

        Follower follower = new Follower();
        follower.setUser(user);
        follower.setSubscribers(new ArrayList<>());
        follower.setSubscriptions(new ArrayList<>());
        user.setFollower(follower);

        // 4. Сохранение в БД
        userRepository.save(user);

        // 5. Генерация токена для мгновенного входа после регистрации
        String token = jwtService.generateToken(user);

        return AuthResponse.builder()
                .id(user.getId())
                .token(token)
                .role(user.getRole())
                .build();
    }

    @Override
    public AuthResponse signIn(SignInRequest signInRequest) {
        // 1. Аутентификация через Spring Security (проверка пароля)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        signInRequest.email(),
                        signInRequest.password()
                )
        );

        // 2. Поиск пользователя в базе
        User user = userRepository.findByEmail(signInRequest.email())
                .orElseThrow(() -> new NotFoundException(
                        "Пользователь с email " + signInRequest.email() + " не найден!"
                ));

        // 3. Генерация токена
        String token = jwtService.generateToken(user);

        return AuthResponse.builder()
                .id(user.getId())
                .token(token)
                .role(user.getRole())
                .build();
    }

    @Override
    public UserProfileResponse userProfile(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with id " + id + " not found"));

        // Собираем посты: акыркы кирген биринчи чыгыш керек (сортировка reversed)
        List<UserPostResponse> posts = user.getPosts().stream()
                .sorted(Comparator.comparing(Post::getCreatedAt).reversed())
                .map(post -> UserPostResponse.builder()
                        .id(post.getId())
                        .title(post.getTitle())
                        .description(post.getDescription())
                        .createdAt(post.getCreatedAt()) // Просто передаем дату из БД
                        .build())
                .collect(Collectors.toList());

        return UserProfileResponse.builder()
                .username(user.getUsername())
                .image(user.getUserInfo().getImage())
                .fullName(user.getUserInfo().getFullName())
                .subscribersCount(user.getFollower().getSubscribers().size())
                .subscriptionCount(user.getFollower().getSubscriptions().size())
                .posts(posts)
                .build();
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername(), u.getEmail(), u.getPhoneNumber()))
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found"));
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getPhoneNumber());
    }

    @Transactional
    @Override
    public SimpleResponse updateUser(Long id, UserRequest request) {
        // 1. Получаем текущего аутентифицированного пользователя
        User currentUser = jwtService.checkToken();

        // 2. Ищем пользователя, которого хотим обновить
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Пользователь с id " + id + " не найден"));

        // 3. ТЗ боюнча: "другой пользователь не мог удалять и обновлять другого а только себя"
        if (!currentUser.getId().equals(id)) {
            throw new UserMismatchException("Вы можете редактировать только свой собственный профиль!");
        }

        // 4. Обновляем данные
        user.setUserName(request.userName());
        user.setPhoneNumber(request.phoneNumber()); // Здесь сработает валидация +996 из Entity

        if (request.email() != null) {
            user.setEmail(request.email());
        }

        userRepository.save(user);

        // 5. Возвращаем ответ через Builder
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("User with id " + id + " successfully updated")
                .build();
    }

    @Override
    public SimpleResponse deleteUserById(Long id) {
        User currentUser = jwtService.checkToken();
        if (!currentUser.getId().equals(id) && !currentUser.getRole().name().equals("ADMIN")) {
            throw new AccessIsDeniedException("You don't have permission to delete this user!");
        }
        userRepository.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("User with id " + id + " successfully deleted")
                .build();
    }

    @Override
    public List<FollowerUserResponse> search(String name) {
        // Если строка поиска пустая, можем вернуть пустой список
        if (name == null || name.isBlank()) {
            return List.of();
        }

        // Вызываем поиск из репозитория
        List<User> foundUsers = userRepository.searchUsers(name);

        // Маппим результат в DTO с помощью Builder
        return foundUsers.stream()
                .map(user -> FollowerUserResponse.builder()
                        .id(user.getId())
                        .userName(user.getUsername())
                        .image(user.getUserInfo().getImage())
                        .build())
                .toList();
    }
}