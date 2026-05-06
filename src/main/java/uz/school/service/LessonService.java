package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.dto.LessonRequest;
import uz.school.dto.LessonResponse;
import uz.school.entity.*;
import uz.school.exception.AppException;
import uz.school.repository.ClassRepository;
import uz.school.repository.ClassSubjectRepository;
import uz.school.repository.LessonRepository;
import uz.school.repository.SchoolRepository;
import uz.school.repository.StudentRepository;
import uz.school.repository.SubjectRepository;
import uz.school.security.SecurityUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;
    private final SubjectRepository subjectRepository;
    private final SchoolRepository schoolRepository;
    private final ClassRepository classRepository;
    private final ClassSubjectRepository classSubjectRepository;
    private final StudentRepository studentRepository;
    private final SecurityUtils securityUtils;

    public LessonResponse createLesson(LessonRequest request) {
        School school = getCurrentSchool();

        if (!school.getId().equals(request.getSchoolId())) {
            throw new AppException("You can only create lessons for your own school");
        }

        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new AppException("Subject not found"));

        ClassEntity classEntity = classRepository.findById(request.getClassId())
                .orElseThrow(() -> new AppException("Class not found"));

        Lesson lesson = Lesson.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .videoUrl(request.getVideoUrl())
                .school(school)
                .classEntity(classEntity)
                .subject(subject)
                .build();

        lessonRepository.save(lesson);
        return toResponse(lesson);
    }

    public LessonResponse updateLesson(Long lessonId, LessonRequest request) {
        School school = getCurrentSchool();

        if (!school.getId().equals(request.getSchoolId())) {
            throw new AppException("You can only edit lessons for your own school");
        }

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new AppException("Lesson not found"));

        if (!lesson.getSchool().getId().equals(school.getId())) {
            throw new AppException("You can only edit your own lessons");
        }

        lesson.setTitle(request.getTitle());
        lesson.setDescription(request.getDescription());
        lesson.setVideoUrl(request.getVideoUrl());

        lessonRepository.save(lesson);
        return toResponse(lesson);
    }

    public void deleteLesson(Long lessonId) {
        School school = getCurrentSchool();

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new AppException("Lesson not found"));

        if (!lesson.getSchool().getId().equals(school.getId())) {
            throw new AppException("You can only delete your own lessons");
        }

        lessonRepository.delete(lesson);
    }

    public List<LessonResponse> getLessonsBySubject(Long subjectId) {
        if (securityUtils.isAuthenticated() && securityUtils.isStudent()) {
            Student student = studentRepository.findByUsername(securityUtils.getCurrentUserIdentifier())
                    .orElseThrow(() -> new AppException("Student not found"));

            List<ClassSubject> classSubjects = classSubjectRepository.findByClassEntityId(student.getClassEntity().getId());
            boolean hasAccess = classSubjects.stream()
                    .anyMatch(cs -> cs.getSubject().getId().equals(subjectId));

            if (!hasAccess) {
                throw new AppException("You can only view lessons of your class subjects");
            }
        }

        return lessonRepository.findBySubjectId(subjectId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<LessonResponse> getMyLessons(Long subjectId) {
        School school = getCurrentSchool();
        List<Lesson> lessons;

        if (subjectId != null) {
            lessons = lessonRepository.findBySchoolIdAndSubjectId(school.getId(), subjectId);
        } else {
            lessons = lessonRepository.findBySchoolId(school.getId());
        }

        return lessons.stream().map(this::toResponse).toList();
    }

    public List<LessonResponse> getLessonsByClassAndSubject(Long classId, Long subjectId) {
        List<Lesson> lessons;
        if (subjectId != null) {
            lessons = lessonRepository.findByClassEntityIdAndSubjectId(classId, subjectId);
        } else {
            lessons = lessonRepository.findByClassEntityId(classId);
        }
        return lessons.stream().map(this::toResponse).toList();
    }

    private School getCurrentSchool() {
        if (!securityUtils.isSchool()) {
            throw new AppException("Only schools can manage lessons");
        }
        return schoolRepository.findByInn(securityUtils.getCurrentUserIdentifier())
                .orElseThrow(() -> new AppException("School not found"));
    }

    private LessonResponse toResponse(Lesson lesson) {
        return LessonResponse.builder()
                .id(lesson.getId())
                .title(lesson.getTitle())
                .description(lesson.getDescription())
                .videoUrl(lesson.getVideoUrl())
                .schoolId(lesson.getSchool().getId())
                .schoolNumber(lesson.getSchool().getSchoolNumber())
                .schoolDisplayName(lesson.getSchool().getSchoolNumber() + "-maktab")
                .classId(lesson.getClassEntity().getId())
                .className(lesson.getClassEntity().getClassNumber().toString())
                .subjectId(lesson.getSubject().getId())
                .subjectName(lesson.getSubject().getName())
                .createdAt(lesson.getCreatedAt())
                .updatedAt(lesson.getUpdatedAt())
                .build();
    }
}
