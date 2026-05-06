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
public class FileResponseDTO {

    private Long id;
    private String originalName;
    private String storedName;
    private String fileType;
    private Long fileSize;
    private String url;
}
