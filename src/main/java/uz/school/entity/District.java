package uz.school.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "districts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class District {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_uz", nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @JoinColumn(name = "region_id", nullable = false)
    private Region region;

    @Column(name = "name_oz", nullable = false)
    private String name_oz;

    @Column(name = "name_ru", nullable = false)
    private String name_ru;

    @Column(name = "soato_id", nullable = false)
    private Integer soato_id;

}
