package uz.school.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private Long id;
    private String login;
    private String fullName;
    private String username;
    private String role;
    private Long regionId;
    private Long districtId;
    private String schoolNumber;
    private String schoolDisplayName;
    private Long schoolId;
    private Long classId;
    private String className;
    private String inn;
    private String phone;
}
