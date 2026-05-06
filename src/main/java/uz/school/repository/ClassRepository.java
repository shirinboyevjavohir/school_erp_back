package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.ClassEntity;

public interface ClassRepository extends JpaRepository<ClassEntity, Long> {
    java.util.Optional<ClassEntity> findByClassNumber(Integer classNumber);
}
