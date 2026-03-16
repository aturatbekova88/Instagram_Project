package peaksoft.instagram_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.instagram_project.entity.Like;

import java.util.List;
import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {

    // Проверка лайка на пост
    Optional<Like> findByUserIdAndPostId(Long userId, Long postId);

    // Проверка лайка на комментарий
    Optional<Like> findByUserIdAndCommentId(Long userId, Long commentId);
}
