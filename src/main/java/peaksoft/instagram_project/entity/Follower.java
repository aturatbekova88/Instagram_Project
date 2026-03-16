package peaksoft.instagram_project.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "followers")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Follower {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "follower_gen"
    )
    @SequenceGenerator(
            name = "follower_gen",
            sequenceName = "follower_seq",
            allocationSize = 1
    )
    Long id;
    @ManyToMany
    @JoinTable(
            name = "followers_subscribers",
            joinColumns = @JoinColumn(name = "follower_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    List<User> subscribers = new ArrayList<>();//подписчик
    @ManyToMany
    @JoinTable(
            name = "followers_subscriptions",
            joinColumns = @JoinColumn(name = "follower_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    List<User> subscriptions = new ArrayList<>();//подписка
    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JsonBackReference //не сериализуется дочерняя сторона(не будет рекурсий)
    User user;



}
