package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.School;

import java.util.List;
import java.util.Optional;

public interface SchoolRepository extends JpaRepository<School, Long> {
    Optional<School> findByInn(String inn);
    Optional<School> findByPhone(String phone);
    boolean existsByInn(String inn);
    boolean existsBySchoolNumberAndRegionIdAndDistrictId(Integer schoolNumber, Long regionId, Long districtId);
    List<School> findByDistrictId(Long districtId);
    List<School> findByRegionId(Long regionId);
}
