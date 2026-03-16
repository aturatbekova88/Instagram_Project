package peaksoft.instagram_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.instagram_project.entity.Post;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query("SELECT p FROM Post p WHERE p.user.id = :userId " +
            "OR p.user.id IN (SELECT sub.id FROM Follower f JOIN f.subscriptions sub WHERE f.user.id = :userId) " +
            "ORDER BY p.createdAt DESC")
    List<Post> getFeed(@Param("userId") Long userId);
}
