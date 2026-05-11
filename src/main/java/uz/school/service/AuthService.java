package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.school.dto.AuthResponse;
import uz.school.dto.LoginRequest;
import uz.school.dto.RegisterSchoolRequest;
import uz.school.dto.RegisterStudentRequest;
import uz.school.entity.ClassEntity;
import uz.school.entity.District;
import uz.school.entity.School;
import uz.school.entity.Student;
import uz.school.exception.AppException;
import uz.school.repository.ClassRepository;
import uz.school.repository.DistrictRepository;
import uz.school.repository.RegionRepository;
import uz.school.repository.SchoolRepository;
import uz.school.repository.StudentRepository;
import uz.school.security.JwtTokenProvider;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final SchoolRepository schoolRepository;
    private final StudentRepository studentRepository;
    private final DistrictRepository districtRepository;
    private final RegionRepository regionRepository;
    private final ClassRepository classRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthResponse registerSchool(RegisterSchoolRequest request) {
        if (schoolRepository.existsByInn(request.getInn())) {
            throw new AppException("School with INN " + request.getInn() + " already exists");
        }

        if (schoolRepository.existsBySchoolNumberAndRegionIdAndDistrictId(
                request.getSchoolNumber(), request.getRegionId(), request.getDistrictId())) {
            throw new AppException(request.getSchoolNumber() + "-maktab bu hududda allaqachon ro'yxatdan o'tgan");
        }

        if (!regionRepository.existsById(request.getRegionId())) {
            throw new AppException("Region not found");
        }

        District district = districtRepository.findById(request.getDistrictId())
                .orElseThrow(() -> new AppException("District not found"));

        if (!district.getRegion().getId().equals(request.getRegionId())) {
            throw new AppException("District does not belong to the selected region");
        }

        School school = School.builder()
                .schoolNumber(request.getSchoolNumber())
                .inn(request.getInn())
                .phone(request.getPhone())
                .regionId(request.getRegionId())
                .districtId(request.getDistrictId())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_SCHOOL")
                .build();

        schoolRepository.save(school);

        String token = jwtTokenProvider.generateToken(school.getInn(), school.getRole(), school.getId());

        return AuthResponse.builder()
                .token(token)
                .login(school.getInn())
                .role(school.getRole())
                .userId(school.getId())
                .build();
    }

    public AuthResponse registerStudent(RegisterStudentRequest request) {
        if (studentRepository.existsByUsername(request.getUsername())) {
            throw new AppException("Username '" + request.getUsername() + "' already exists");
        }

        School school = schoolRepository.findById(request.getSchoolId())
                .orElseThrow(() -> new AppException("School not found"));

        if (!school.getRegionId().equals(request.getRegionId())) {
            throw new AppException("School is not in the selected region");
        }

        if (!school.getDistrictId().equals(request.getDistrictId())) {
            throw new AppException("School is not in the selected district");
        }

        if (!regionRepository.existsById(request.getRegionId())) {
            throw new AppException("Region not found");
        }

        if (!districtRepository.existsById(request.getDistrictId())) {
            throw new AppException("District not found");
        }

        ClassEntity classEntity;
        if (request.getClassId() != null) {
            classEntity = classRepository.findById(request.getClassId())
                    .orElseThrow(() -> new AppException("Class not found"));
        } else if (request.getClassNumber() != null) {
            classEntity = classRepository.findByClassNumber(request.getClassNumber())
                    .orElseThrow(() -> new AppException("Class with number " + request.getClassNumber() + " not found"));
        } else {
            throw new AppException("classId or classNumber is required");
        }

        Student student = Student.builder()
                .username(request.getUsername())
                .fullName(request.getFullName())
                .school(school)
                .regionId(request.getRegionId())
                .districtId(request.getDistrictId())
                .classEntity(classEntity)
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_STUDENT")
                .build();

        studentRepository.save(student);

        String token = jwtTokenProvider.generateToken(student.getUsername(), student.getRole(), student.getId());

        return AuthResponse.builder()
                .token(token)
                .login(student.getUsername())
                .role(student.getRole())
                .userId(student.getId())
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        if ("school".equalsIgnoreCase(request.getType())) {
            School school = schoolRepository.findByPhone(request.getIdentifier())
                    .orElseThrow(() -> new AppException("School not found"));

            if (!passwordEncoder.matches(request.getPassword(), school.getPassword())) {
                throw new AppException("Invalid password");
            }

            String token = jwtTokenProvider.generateToken(school.getInn(), school.getRole(), school.getId());
            return AuthResponse.builder()
                    .token(token)
                    .login(school.getInn())
                    .role(school.getRole())
                    .userId(school.getId())
                    .build();
        } else if ("student".equalsIgnoreCase(request.getType())) {
            Student student = studentRepository.findByUsername(request.getIdentifier())
                    .orElseThrow(() -> new AppException("Student not found"));

            if (!passwordEncoder.matches(request.getPassword(), student.getPassword())) {
                throw new AppException("Invalid password");
            }

            String token = jwtTokenProvider.generateToken(student.getUsername(), student.getRole(), student.getId());
            return AuthResponse.builder()
                    .token(token)
                    .login(student.getUsername())
                    .role(student.getRole())
                    .userId(student.getId())
                    .build();
        }

        throw new AppException("Invalid login type. Use 'school' or 'student'");
    }
}
