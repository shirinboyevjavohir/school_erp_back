package uz.school.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.school.dto.ClassSubjectResponse;
import uz.school.service.SubjectService;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @GetMapping("/by-class/{classId}")
    public ResponseEntity<List<ClassSubjectResponse>> getSubjectsByClass(@PathVariable Long classId) {
        return ResponseEntity.ok(subjectService.getSubjectsByClass(classId));
    }

    @GetMapping("/all-subjects")
    public ResponseEntity<List<ClassSubjectResponse>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }
}
