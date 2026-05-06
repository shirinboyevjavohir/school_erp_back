package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.dto.SchoolProfileResponse;
import uz.school.dto.UserResponse;
import uz.school.entity.ClassEntity;
import uz.school.entity.School;
import uz.school.entity.Student;
import uz.school.exception.AppException;
import uz.school.repository.ClassRepository;
import uz.school.repository.SchoolRepository;
import uz.school.repository.StudentRepository;
import uz.school.security.SecurityUtils;

@Service
@RequiredArgsConstructor
public class UserService {

    private final SchoolRepository schoolRepository;
    private final StudentRepository studentRepository;
    private final ClassRepository classRepository;
    private final SecurityUtils securityUtils;

    public UserResponse getCurrentUser() {
        if (!securityUtils.isAuthenticated()) {
            throw new AppException("User not authenticated");
        }

        String identifier = securityUtils.getCurrentUserIdentifier();
        String role = securityUtils.getCurrentUserRole();

        if ("ROLE_SCHOOL".equals(role)) {
            School school = schoolRepository.findByInn(identifier)
                    .orElseThrow(() -> new AppException("School not found"));

            return UserResponse.builder()
                    .id(school.getId())
                    .login(school.getInn())
                    .role(school.getRole())
                    .schoolNumber(String.valueOf(school.getSchoolNumber()))
                    .schoolDisplayName(school.getSchoolNumber() + "-maktab")
                    .schoolId(school.getId())
                    .phone(school.getPhone())
                    .inn(school.getInn())
                    .regionId(school.getRegionId())
                    .districtId(school.getDistrictId())
                    .build();
        } else if ("ROLE_STUDENT".equals(role)) {
            Student student = studentRepository.findByUsername(identifier)
                    .orElseThrow(() -> new AppException("Student not found"));

            ClassEntity classEntity = student.getClassEntity();
            String className = classEntity != null ? classEntity.getClassNumber().toString() : null;
            Long classId = classEntity != null ? classEntity.getId() : null;

            return UserResponse.builder()
                    .id(student.getId())
                    .login(student.getUsername())
                    .role(student.getRole())
                    .username(student.getUsername())
                    .fullName(student.getFullName())
                    .schoolId(student.getSchool().getId())
                    .schoolNumber(String.valueOf(student.getSchool().getSchoolNumber()))
                    .schoolDisplayName(student.getSchool().getSchoolNumber() + "-maktab")
                    .classId(classId)
                    .className(className)
                    .build();
        }

        throw new AppException("Unknown user role");
    }

    public SchoolProfileResponse getSchoolProfile() {
        String identifier = securityUtils.getCurrentUserIdentifier();
        String role = securityUtils.getCurrentUserRole();

        if (!"ROLE_SCHOOL".equals(role)) {
            throw new AppException("Only schools can access this endpoint");
        }

        School school = schoolRepository.findByInn(identifier)
                .orElseThrow(() -> new AppException("School not found"));

        String regionName = null;
        String districtName = null;

        if (school.getDistrict() != null) {
            districtName = school.getDistrict().getName();
            if (school.getDistrict().getRegion() != null) {
                regionName = school.getDistrict().getRegion().getName();
            }
        }

        return SchoolProfileResponse.builder()
                .id(school.getId())
                .name(school.getSchoolNumber() + "-sonli umumta'lim maktabi")
                .shortName(school.getDisplayName())
                .inn(school.getInn())
                .phone(school.getPhone())
                .region(regionName)
                .district(districtName)
                .build();
    }
}
