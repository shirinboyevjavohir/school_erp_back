package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.Region;

import java.util.List;

public interface RegionRepository extends JpaRepository<Region, Long> {
}
