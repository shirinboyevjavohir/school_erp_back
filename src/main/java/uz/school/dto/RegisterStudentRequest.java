package uz.school.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterStudentRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotNull(message = "School ID is required")
    private Long schoolId;

    @NotNull(message = "Region ID is required")
    private Long regionId;

    @NotNull(message = "District ID is required")
    private Long districtId;

    @NotBlank(message = "Password is required")
    private String password;

    private Long classId;

    private Integer classNumber;
}
