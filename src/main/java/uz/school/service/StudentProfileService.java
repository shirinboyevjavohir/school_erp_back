package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.dto.StudentProfileResponse;
import uz.school.entity.ClassEntity;
import uz.school.entity.District;
import uz.school.entity.Student;
import uz.school.exception.AppException;
import uz.school.repository.StudentRepository;
import uz.school.security.SecurityUtils;

@Service
@RequiredArgsConstructor
public class StudentProfileService {

    private final StudentRepository studentRepository;
    private final SecurityUtils securityUtils;

    public StudentProfileResponse getStudentProfile() {
        String username = securityUtils.getCurrentUserIdentifier();

        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new AppException("Student not found"));

        ClassEntity classEntity = student.getClassEntity();
        String className = classEntity != null ? classEntity.getClassNumber() + "-sinf" : "Noma'lum";

        String schoolName = student.getSchool().getSchoolNumber() + "-sonli umumta'lim maktabi";
        String schoolShort = student.getSchool().getDisplayName();

        String regionName = null;
        String districtName = null;

        District district = student.getSchool().getDistrict();
        if (district != null) {
            districtName = district.getName();
            if (district.getRegion() != null) {
                regionName = district.getRegion().getName() + " viloyati";
            }
        }

        return StudentProfileResponse.builder()
                .displayName(student.getFullName())
                .username(student.getUsername())
                .className(className)
                .schoolName(schoolName)
                .schoolShort(schoolShort)
                .region(regionName)
                .district(districtName)
                .build();
    }
}
