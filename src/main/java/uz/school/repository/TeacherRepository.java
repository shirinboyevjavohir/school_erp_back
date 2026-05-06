package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.Teacher;

import java.util.List;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    List<Teacher> findBySchoolId(Long schoolId);
}
