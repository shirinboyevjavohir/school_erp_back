package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.Lesson;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findBySubjectId(Long subjectId);
    List<Lesson> findBySchoolId(Long schoolId);
    List<Lesson> findBySchoolIdAndSubjectId(Long schoolId, Long subjectId);
    List<Lesson> findByClassEntityId(Long classId);
    List<Lesson> findByClassEntityIdAndSubjectId(Long classId, Long subjectId);
}
