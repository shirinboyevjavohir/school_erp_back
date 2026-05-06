package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.NewsEntity;

import java.util.List;

public interface NewsRepository extends JpaRepository<NewsEntity, Long> {
    List<NewsEntity> findBySchoolIdOrderByCreatedAtDesc(Long schoolId);
}
