package peaksoft.instagram_project.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.instagram_project.config.jwt.JwtService;
import peaksoft.instagram_project.dto.SimpleResponse;
import peaksoft.instagram_project.dto.comment.CommentRequest;
import peaksoft.instagram_project.dto.comment.CommentResponse;
import peaksoft.instagram_project.entity.Comment;
import peaksoft.instagram_project.entity.Like;
import peaksoft.instagram_project.entity.Post;
import peaksoft.instagram_project.entity.User;
import peaksoft.instagram_project.enums.Role;
import peaksoft.instagram_project.exception.AccessIsDeniedException;
import peaksoft.instagram_project.exception.NotFoundException;
import peaksoft.instagram_project.repository.CommentRepository;
import peaksoft.instagram_project.repository.LikeRepository;
import peaksoft.instagram_project.repository.PostRepository;
import peaksoft.instagram_project.service.CommentService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;


@Service
@Transactional
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final JwtService jwtService;

    @Override
    public SimpleResponse saveComment(Long postId, CommentRequest request) {
        User user = jwtService.checkToken();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Пост с id " + postId + " не найден"));

        Comment comment = new Comment();
        comment.setComment(request.comment());
        comment.setUser(user);
        comment.setPost(post);

        commentRepository.save(comment);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Комментарий успешно добавлен")
                .build();
    }

    @Override
    public List<CommentResponse> findAllCommentsByPostId(Long postId) {
        return commentRepository.findAllByPostId(postId).stream()
                .map(comment -> CommentResponse.builder()
                        .comment(comment.getComment())
                        .userName(comment.getUser().getUsername())
                        .postTitle(comment.getPost().getTitle())
                        .likeCount(comment.getLikes() != null ? comment.getLikes().size() : 0)
                        .createdAt(comment.getCreatedAt())
                        .build())
                .toList();
    }

    @Override
    public SimpleResponse deleteComment(Long commentId) {
        User currentUser = jwtService.checkToken();
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NotFoundException("Комментарий не найден"));

        if (!comment.getUser().getId().equals(currentUser.getId()) &&
                !comment.getPost().getUser().getId().equals(currentUser.getId())) {
            throw new AccessIsDeniedException("У вас нет прав на удаление этого комментария");
        }

        commentRepository.delete(comment);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Комментарий успешно удален")
                .build();
    }
}