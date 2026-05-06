package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import uz.school.entity.School;
import uz.school.entity.Student;
import uz.school.repository.SchoolRepository;
import uz.school.repository.StudentRepository;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final SchoolRepository schoolRepository;
    private final StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
        School school = schoolRepository.findByPhone(identifier).orElse(null);
        if (school != null) {
            return new User(
                    school.getInn(),
                    school.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority(school.getRole()))
            );
        }

        Student student = studentRepository.findByUsername(identifier).orElse(null);
        if (student != null) {
            return new User(
                    student.getUsername(),
                    student.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority(student.getRole()))
            );
        }

        throw new UsernameNotFoundException("User not found: " + identifier);
    }
}
