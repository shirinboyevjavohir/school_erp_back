package uz.school.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.school.dto.SchoolProfileResponse;
import uz.school.dto.UserResponse;
import uz.school.service.UserService;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<UserResponse> getCurrentUser() {
        return ResponseEntity.ok(userService.getCurrentUser());
    }

    @GetMapping("/school/me")
    public ResponseEntity<SchoolProfileResponse> getSchoolProfile() {
        return ResponseEntity.ok(userService.getSchoolProfile());
    }
}
