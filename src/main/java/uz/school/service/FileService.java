package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import uz.school.dto.FileResponseDTO;
import uz.school.entity.File;
import uz.school.exception.AppException;
import uz.school.repository.FileRepository;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileService {

    private static final List<String> ALLOWED_TYPES = List.of("image/jpeg", "image/png", "image/webp");
    private static final String UPLOAD_DIR = "uploads/";

    private final FileRepository fileRepository;

    public FileResponseDTO uploadFile(MultipartFile multipartFile) {
        validateFileType(multipartFile);

        String originalName = multipartFile.getOriginalFilename();
        String extension = getExtension(originalName);
        String storedName = UUID.randomUUID() + extension;

        Path uploadPath = Paths.get(System.getProperty("user.dir"), UPLOAD_DIR).toAbsolutePath().normalize();
        if (!Files.exists(uploadPath)) {
            try {
                Files.createDirectories(uploadPath);
            } catch (IOException e) {
                throw new AppException("Could not create upload directory: " + uploadPath);
            }
        }

        Path filePath = uploadPath.resolve(storedName);
        try (InputStream inputStream = multipartFile.getInputStream()) {
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new AppException("Failed to store file: " + e.getMessage());
        }

        File file = File.builder()
                .originalName(originalName)
                .storedName(storedName)
                .fileType(multipartFile.getContentType())
                .fileSize(multipartFile.getSize())
                .filePath(filePath.toString())
                .build();

        fileRepository.save(file);

        return toResponse(file);
    }

    public Resource getFileById(Long id) {
        File file = fileRepository.findById(id)
                .orElseThrow(() -> new AppException("File not found"));

        Path filePath = Paths.get(file.getFilePath()).normalize();
        try {
            Resource resource = new UrlResource(filePath.toUri());
            if (!resource.exists()) {
                throw new AppException("File not found on disk");
            }
            return resource;
        } catch (IOException e) {
            throw new AppException("Could not read file");
        }
    }

    public FileResponseDTO getFileResponseById(Long id) {
        File file = fileRepository.findById(id)
                .orElseThrow(() -> new AppException("File not found"));
        return toResponse(file);
    }

    private void validateFileType(MultipartFile file) {
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_TYPES.contains(contentType)) {
            throw new AppException("Only .jpg, .png, and .webp images are allowed");
        }
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf("."));
    }

    private FileResponseDTO toResponse(File file) {
        return FileResponseDTO.builder()
                .id(file.getId())
                .originalName(file.getOriginalName())
                .storedName(file.getStoredName())
                .fileType(file.getFileType())
                .fileSize(file.getFileSize())
                .url("/api/files/view/" + file.getId())
                .build();
    }
}
