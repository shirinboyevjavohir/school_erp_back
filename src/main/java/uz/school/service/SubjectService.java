package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.dto.ClassSubjectResponse;
import uz.school.repository.ClassSubjectRepository;
import uz.school.repository.SubjectRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final ClassSubjectRepository classSubjectRepository;
    private final SubjectRepository subjectRepository;

    public List<ClassSubjectResponse> getSubjectsByClass(Long classId) {
        return classSubjectRepository.findByClassEntityId(classId).stream()
                .map(cs -> ClassSubjectResponse.builder()
                        .subjectId(cs.getSubject().getId())
                        .subjectName(cs.getSubject().getName())
                        .build())
                .toList();
    }

    public List<ClassSubjectResponse> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(s -> ClassSubjectResponse.builder()
                        .subjectId(s.getId())
                        .subjectName(s.getName())
                        .build())
                .toList();
    }
}
