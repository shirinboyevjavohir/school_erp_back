package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.ClassSubject;

import java.util.List;

public interface ClassSubjectRepository extends JpaRepository<ClassSubject, Long> {
    List<ClassSubject> findByClassEntityId(Long classId);
    boolean existsByClassEntityIdAndSubjectId(Long classId, Long subjectId);
}
