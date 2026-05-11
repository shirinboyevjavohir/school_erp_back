package uz.school.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "schools", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"school_number", "region_id", "district_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "school_number", nullable = false)
    private Integer schoolNumber;

    @Column(nullable = false, unique = true)
    private String inn;

    @Column(nullable = false)
    private String phone;

    @Column(name = "region_id", nullable = false)
    private Long regionId;

    @Column(name = "district_id", nullable = false)
    private Long districtId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "district_id", insertable = false, updatable = false)
    private District district;

    @JsonIgnore
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role = "ROLE_SCHOOL";

    public String getDisplayName() {
        return schoolNumber + "-maktab";
    }
}
