package peaksoft.instagram_project.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "posts")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Post {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "post_gen"
    )
    @SequenceGenerator(
            name = "post_gen",
            sequenceName = "post_seq",
            allocationSize = 1
    )
    Long id;
    String title;
    String description;
    LocalDateTime createdAt;
    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    User user;
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Image> images;
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
    List<Comment> comments;
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
    List<Like> likes;
    @ManyToMany
    @JoinTable(
            name = "post_collabs",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    List<User> collabs;//отметка

    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
    }
}
