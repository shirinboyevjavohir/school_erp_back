package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
