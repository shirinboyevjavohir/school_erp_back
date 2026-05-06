package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.dto.ClassResponseDTO;
import uz.school.entity.ClassEntity;
import uz.school.exception.AppException;
import uz.school.repository.ClassRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassService {

    private final ClassRepository classRepository;

    public List<ClassResponseDTO> getAllClasses() {
        List<ClassEntity> classes = classRepository.findAll();
        return classes.stream().map(this::toResponse).toList();
    }

    public ClassResponseDTO getClassById(Long classId) {
        ClassEntity classEntity = classRepository.findById(classId)
                .orElseThrow(() -> new AppException("Class not found"));
        return toResponse(classEntity);
    }

    private ClassResponseDTO toResponse(ClassEntity classEntity) {
        return ClassResponseDTO.builder()
                .id(classEntity.getId())
                .name(classEntity.getClassNumber().toString()+"-sinf")
                .classNumber(classEntity.getClassNumber())
                .build();
    }
}
