package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.dto.NewsRequestDTO;
import uz.school.dto.NewsResponseDTO;
import uz.school.entity.NewsEntity;
import uz.school.entity.School;
import uz.school.exception.AppException;
import uz.school.repository.NewsRepository;
import uz.school.repository.SchoolRepository;
import uz.school.security.SecurityUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository newsRepository;
    private final SchoolRepository schoolRepository;
    private final SecurityUtils securityUtils;

    public NewsResponseDTO createNews(NewsRequestDTO request) {
        School school = getCurrentSchool();

        NewsEntity news = NewsEntity.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .fileId(request.getFileId())
                .school(school)
                .build();

        newsRepository.save(news);
        return toResponse(news);
    }

    public List<NewsResponseDTO> getNewsBySchool(Long schoolId) {
        return newsRepository.findBySchoolIdOrderByCreatedAtDesc(schoolId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public NewsResponseDTO getNewsById(Long id) {
        NewsEntity news = newsRepository.findById(id)
                .orElseThrow(() -> new AppException("News not found"));
        return toResponse(news);
    }

    public NewsResponseDTO updateNews(Long id, NewsRequestDTO request) {
        School school = getCurrentSchool();

        NewsEntity news = newsRepository.findById(id)
                .orElseThrow(() -> new AppException("News not found"));

        if (!news.getSchool().getId().equals(school.getId())) {
            throw new AppException("You can only edit news from your own school");
        }

        news.setTitle(request.getTitle());
        news.setContent(request.getContent());
        news.setFileId(request.getFileId());

        newsRepository.save(news);
        return toResponse(news);
    }

    public void deleteNews(Long id) {
        School school = getCurrentSchool();

        NewsEntity news = newsRepository.findById(id)
                .orElseThrow(() -> new AppException("News not found"));

        if (!news.getSchool().getId().equals(school.getId())) {
            throw new AppException("You can only delete news from your own school");
        }

        newsRepository.delete(news);
    }

    private School getCurrentSchool() {
        if (!securityUtils.isSchool()) {
            throw new AppException("Only schools can manage news");
        }
        return schoolRepository.findByInn(securityUtils.getCurrentUserIdentifier())
                .orElseThrow(() -> new AppException("School not found"));
    }

    private NewsResponseDTO toResponse(NewsEntity news) {
        return NewsResponseDTO.builder()
                .id(news.getId())
                .title(news.getTitle())
                .content(news.getContent())
                .fileId(news.getFileId())
                .schoolId(news.getSchool().getId())
                .schoolName(news.getSchool().getDisplayName())
                .fileUrl(news.getFileId() != null ? "/api/files/view/" + news.getFileId() : null)
                .createdAt(news.getCreatedAt())
                .updatedAt(news.getUpdatedAt())
                .build();
    }
}
