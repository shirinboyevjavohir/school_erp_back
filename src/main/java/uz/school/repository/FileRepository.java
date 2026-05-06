package uz.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.school.entity.File;

public interface FileRepository extends JpaRepository<File, Long> {
}
