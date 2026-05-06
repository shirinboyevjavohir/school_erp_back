package uz.school.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "regions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Region {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_uz", nullable = false, unique = true)
    private String name;

    @Column(name = "name_oz", nullable = false)
    private String name_oz;

    @Column(name = "name_ru", nullable = false)
    private String name_ru;
}
