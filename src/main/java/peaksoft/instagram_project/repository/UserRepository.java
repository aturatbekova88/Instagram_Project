package peaksoft.instagram_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.instagram_project.dto.user.UserResponse;
import peaksoft.instagram_project.entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByUserName(String userName);
    @Query("select u from User u left join u.userInfo ui " +
            "where u.userName ilike concat('%', :name, '%') " +
            "or ui.fullName ilike concat('%', :name, '%')")
    List<User> searchUsers(@Param("name") String name);
    @Query("SELECT u FROM User u WHERE u.userName IN :usernames")
    List<User> findAllByUsernameIn(@Param("usernames") List<String> usernames);

}
