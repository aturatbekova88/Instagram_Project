package peaksoft.instagram_project.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import peaksoft.instagram_project.config.jwt.JwtService;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.entity.Comment;
import peaksoft.instagram_project.entity.Like;
import peaksoft.instagram_project.entity.Post;
import peaksoft.instagram_project.entity.User;
import peaksoft.instagram_project.exception.NotFoundException;
import peaksoft.instagram_project.repository.CommentRepository;
import peaksoft.instagram_project.repository.LikeRepository;
import peaksoft.instagram_project.repository.PostRepository;
import peaksoft.instagram_project.service.LikeService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;


@Service
@Transactional
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService {

    private final LikeRepository likeRepository;
    private final PostRepository postRepository;
    private final JwtService jwtService;
    private final CommentRepository commentRepository;

    @Override
    public SimpleResponse likeForPost(Long postId) {
        User currentUser = jwtService.checkToken();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Пост не найден"));

        Optional<Like> existingLike = likeRepository.findByUserIdAndPostId(currentUser.getId(), postId);

        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.OK)
                    .message("Лайк успешно удален с поста")
                    .build();
        }

        Like like = new Like();
        like.setUser(currentUser);
        like.setPost(post);
        like.setLike(true);

        likeRepository.save(like);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Лайк успешно поставлен на пост")
                .build();
    }

    @Override
    public SimpleResponse likeForComment(Long commentId) {
        User currentUser = jwtService.checkToken();
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NotFoundException("Комментарий не найден"));

        Optional<Like> existingLike = likeRepository.findByUserIdAndCommentId(currentUser.getId(), commentId);

        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            return SimpleResponse.builder()
                    .httpStatus(HttpStatus.OK)
                    .message("Лайк успешно удален с комментария")
                    .build();
        }

        Like like = new Like();
        like.setUser(currentUser);
        like.setComment(comment);
        like.setLike(true);

        likeRepository.save(like);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Лайк успешно поставлен на комментарий")
                .build();
    }
}