package peaksoft.instagram_project.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.instagram_project.config.jwt.JwtService;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.post.PostRequest;
import peaksoft.instagram_project.dto.post.PostResponse;
import peaksoft.instagram_project.entity.Image;
import peaksoft.instagram_project.entity.Like;
import peaksoft.instagram_project.entity.Post;
import peaksoft.instagram_project.entity.User;
import peaksoft.instagram_project.enums.Role;
import peaksoft.instagram_project.exception.AccessIsDeniedException;
import peaksoft.instagram_project.exception.BadRequestException;
import peaksoft.instagram_project.exception.NotFoundException;
import peaksoft.instagram_project.repository.LikeRepository;
import peaksoft.instagram_project.repository.PostRepository;
import peaksoft.instagram_project.repository.UserRepository;
import peaksoft.instagram_project.service.PostService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Override
    public PostResponse createPost(PostRequest request) {
        User user = jwtService.checkToken();
        if (request.images() == null || request.images().isEmpty()) {
            throw new BadRequestException("Пост должен содержать хотя бы одну фотографию!");
        }

        Post post = new Post();
        post.setTitle(request.title());
        post.setDescription(request.description());
        post.setUser(user);
        post.setCreatedAt(LocalDateTime.now());

        post.setLikes(new ArrayList<>());

        List<Image> images = request.images().stream().map(url -> {
            Image img = new Image();
            img.setImageURL(url);
            img.setPost(post);
            return img;
        }).collect(Collectors.toList());

        post.setImages(images);
        if (request.collabUsernames() != null && !request.collabUsernames().isEmpty()) {
            List<User> collabs = userRepository.findAllByUsernameIn(request.collabUsernames());

            if (collabs.size() != request.collabUsernames().size()) {
                System.out.println("Некоторые пользователи для отметки не найдены");
            }

            post.setCollabs(collabs);
        } else {
            post.setCollabs(new ArrayList<>());
        }
        postRepository.save(post);

        return mapToResponse(post);
    }

    @Override
    @Transactional
    public PostResponse getPostById(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Пост с id " + postId + " не найден"));
        return mapToResponse(post);
    }

    @Override
    @Transactional
    public List<PostResponse> getAllPosts() {
        return postRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<PostResponse> instFeed() {
        User currentUser = jwtService.checkToken();
        return postRepository.getFeed(currentUser.getId()).stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    public SimpleResponse deletePost(Long postId) {
        User currentUser = jwtService.checkToken();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Пост не найден"));

        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new AccessIsDeniedException("Вы не можете удалить чужой пост!");
        }

        postRepository.delete(post);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Пост успешно удален")
                .build();
    }

    @Override
    public PostResponse updatePost(Long postId, PostRequest request) {
        User currentUser = jwtService.checkToken();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Пост не найден"));

        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new AccessIsDeniedException("Вы не можете редактировать чужой пост!");
        }

        post.setTitle(request.title());
        post.setDescription(request.description());

        postRepository.save(post);
        return mapToResponse(post);
    }

    private PostResponse mapToResponse(Post post) {
        List<String> collabs = (post.getCollabs() != null) ?
                post.getCollabs().stream()
                        .map(User::getUsername)
                        .toList() : new ArrayList<>();

        String mainImage = (post.getImages() != null && !post.getImages().isEmpty()) ?
                post.getImages().get(0).getImageURL() : null;

        return PostResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .description(post.getDescription())
                .username(post.getUser().getUsername())
                .imageUrl(mainImage)
                .collabUsers(collabs)
                .createdAt(post.getCreatedAt())
                .build();
    }
}
