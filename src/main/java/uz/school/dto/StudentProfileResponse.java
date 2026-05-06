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
public class StudentProfileResponse {

    private String displayName;
    private String username;
    private String className;
    private String schoolName;
    private String schoolShort;
    private String region;
    private String district;
}
