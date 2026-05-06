package uz.school.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherResponseDTO {

    private Long id;
    private String fullName;
    private String phoneNumber;
    private String bio;
    private Long subjectId;
    private String subjectName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
