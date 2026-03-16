package peaksoft.instagram_project.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "likes")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Like {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "like_gen"
    )
    @SequenceGenerator(
            name = "like_gen",
            sequenceName = "like_seq",
            allocationSize = 1
    )
    Long id;
    boolean isLike;
    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    Comment comment;
    @ManyToOne(cascade =  {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    Post post;
    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    User user;


}
