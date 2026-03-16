package peaksoft.instagram_project.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import peaksoft.instagram_project.enums.Gender;

@Entity
@Table(name = "user_info")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserInfo {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "userInfo_gen"
    )
    @SequenceGenerator(
            name = "userInfo_gen",
            sequenceName = "userInfo_seq",
            allocationSize = 1
    )
    Long id;
    String fullName;
    String biography;
    @Enumerated(EnumType.STRING)
    Gender gender;
    String image;
    @OneToOne(cascade = CascadeType.ALL)
    @MapsId
    @JsonBackReference
    User user;
}
