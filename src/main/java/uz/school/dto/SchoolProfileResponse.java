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
public class SchoolProfileResponse {

    private Long id;
    private String name;
    private String shortName;
    private String inn;
    private String phone;
    private String region;
    private String district;
}
