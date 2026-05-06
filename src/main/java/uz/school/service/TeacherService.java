package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.dto.TeacherRequestDTO;
import uz.school.dto.TeacherResponseDTO;
import uz.school.entity.School;
import uz.school.entity.Subject;
import uz.school.entity.Teacher;
import uz.school.exception.AppException;
import uz.school.repository.SchoolRepository;
import uz.school.repository.SubjectRepository;
import uz.school.repository.TeacherRepository;
import uz.school.security.SecurityUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final SchoolRepository schoolRepository;
    private final SecurityUtils securityUtils;

    public TeacherResponseDTO createTeacher(TeacherRequestDTO request) {
        School school = getCurrentSchool();

        Subject subject = null;
        if (request.getSubjectId() != null) {
            subject = subjectRepository.findById(request.getSubjectId())
                    .orElseThrow(() -> new AppException("Subject not found"));
        }

        Teacher teacher = Teacher.builder()
                .fullName(request.getFullName())
                .phoneNumber(request.getPhoneNumber())
                .bio(request.getBio())
                .school(school)
                .subject(subject)
                .build();

        teacherRepository.save(teacher);
        return toResponse(teacher);
    }

    public List<TeacherResponseDTO> getTeachersBySchool() {
        School school = getCurrentSchool();
        return teacherRepository.findBySchoolId(school.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TeacherResponseDTO updateTeacher(Long teacherId, TeacherRequestDTO request) {
        School school = getCurrentSchool();

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new AppException("Teacher not found"));

        if (!teacher.getSchool().getId().equals(school.getId())) {
            throw new AppException("You can only edit teachers from your own school");
        }

        teacher.setFullName(request.getFullName());
        teacher.setPhoneNumber(request.getPhoneNumber());
        teacher.setBio(request.getBio());

        if (request.getSubjectId() != null) {
            Subject subject = subjectRepository.findById(request.getSubjectId())
                    .orElseThrow(() -> new AppException("Subject not found"));
            teacher.setSubject(subject);
        } else {
            teacher.setSubject(null);
        }

        teacherRepository.save(teacher);
        return toResponse(teacher);
    }

    public void deleteTeacher(Long teacherId) {
        School school = getCurrentSchool();

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new AppException("Teacher not found"));

        if (!teacher.getSchool().getId().equals(school.getId())) {
            throw new AppException("You can only delete teachers from your own school");
        }

        teacherRepository.delete(teacher);
    }

    private School getCurrentSchool() {
        if (!securityUtils.isSchool()) {
            throw new AppException("Only schools can manage teachers");
        }
        return schoolRepository.findByInn(securityUtils.getCurrentUserIdentifier())
                .orElseThrow(() -> new AppException("School not found"));
    }

    private TeacherResponseDTO toResponse(Teacher teacher) {
        return TeacherResponseDTO.builder()
                .id(teacher.getId())
                .fullName(teacher.getFullName())
                .phoneNumber(teacher.getPhoneNumber())
                .bio(teacher.getBio())
                .subjectId(teacher.getSubject() != null ? teacher.getSubject().getId() : null)
                .subjectName(teacher.getSubject() != null ? teacher.getSubject().getName() : null)
                .createdAt(teacher.getCreatedAt())
                .updatedAt(teacher.getUpdatedAt())
                .build();
    }
}
