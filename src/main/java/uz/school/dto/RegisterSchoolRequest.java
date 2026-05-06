package uz.school.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterSchoolRequest {

    @NotNull(message = "School number is required")
    @Positive(message = "School number must be positive")
    private Integer schoolNumber;

    @NotBlank(message = "INN is required")
    private String inn;

    @NotBlank(message = "Phone is required")
    private String phone;

    @NotNull(message = "Region ID is required")
    private Long regionId;

    @NotNull(message = "District ID is required")
    private Long districtId;

    @NotBlank(message = "Password is required")
    private String password;
}
