package uz.school.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.school.dto.LessonRequest;
import uz.school.dto.LessonResponse;
import uz.school.service.LessonService;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    @PostMapping
    public ResponseEntity<LessonResponse> createLesson(@Valid @RequestBody LessonRequest request) {
        LessonResponse created = lessonService.createLesson(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<List<LessonResponse>> getLessonsBySubject(@PathVariable Long subjectId) {
        return ResponseEntity.ok(lessonService.getLessonsBySubject(subjectId));
    }

    @GetMapping("/my-lessons")
    public ResponseEntity<List<LessonResponse>> getMyLessons(
            @RequestParam(required = false) Long classId,
            @RequestParam(required = false) Long subjectId) {
        if (classId != null) {
            return ResponseEntity.ok(lessonService.getLessonsByClassAndSubject(classId, subjectId));
        }
        return ResponseEntity.ok(lessonService.getMyLessons(subjectId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LessonResponse> updateLesson(@PathVariable Long id,
                                                       @Valid @RequestBody LessonRequest request) {
        return ResponseEntity.ok(lessonService.updateLesson(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLesson(@PathVariable Long id) {
        lessonService.deleteLesson(id);
        return ResponseEntity.noContent().build();
    }
}
