package uz.school.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "classes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassEntity {

    @Id
    private Long id;

    @Column(name = "class_number", nullable = false, unique = true)
    private Integer classNumber;
}
