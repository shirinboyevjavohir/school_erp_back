package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.Student;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
    boolean existsByUsername(String username);
}
