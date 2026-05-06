package uz.school.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import uz.school.entity.ClassEntity;
import uz.school.entity.District;
import uz.school.entity.Region;
import uz.school.repository.ClassRepository;
import uz.school.repository.DistrictRepository;
import uz.school.repository.RegionRepository;
import uz.school.entity.Subject;
import uz.school.repository.SubjectRepository;
import uz.school.entity.ClassEntity;
import uz.school.entity.ClassSubject;
import uz.school.repository.ClassSubjectRepository;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RegionRepository regionRepository;
    private final DistrictRepository districtRepository;
    private final ClassRepository classRepository;
    private final SubjectRepository subjectRepository;
    private final ClassSubjectRepository classSubjectRepository;

    @Override
    public void run(String... args) {
        if (regionRepository.count() == 0) {
            loadRegions();
        } else {
            log.info("Regions already exist, skipping");
        }

        if (districtRepository.count() == 0) {
            loadDistricts();
        } else {
            log.info("Districts already exist, skipping");
        }

        if (classRepository.count() == 0) {
            loadClasses();
        } else {
            log.info("Classes already exist, skipping");
        }

        if (subjectRepository.count() == 0) {
            loadSubjects();
        } else {
            log.info("Subjects already exist, skipping");
        }

        if (classSubjectRepository.count() == 0) {
            loadClassSubjects();
        } else {
            log.info("ClassSubjects already exist, skipping");
        }
    }

    private void loadRegions() {
        try {
            Map<Long, Region> regionMap = new HashMap<>();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new ClassPathResource("regions.csv").getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );

            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                Long id = Long.parseLong(parts[0]);
                String nameUz = parts[2];

                Region region = Region.builder()
                        .id(id)
                        .name(parts[2])      // name_uz
                        .name_oz(parts[3])   // name_oz
                        .name_ru(parts[4])   // name_ru
                        .build();

                regionMap.put(id, region);
                regionRepository.save(region);
            }

            reader.close();
            log.info("Loaded {} regions", regionMap.size());
        } catch (Exception e) {
            log.error("Failed to load regions", e);
        }
    }

    private void loadDistricts() {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new ClassPathResource("districts.csv").getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );

            String line = reader.readLine();
            int count = 0;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                Long id = Long.parseLong(parts[0]);
                Long regionId = Long.parseLong(parts[1]);
                String nameUz = parts[3];

                Region region = regionRepository.findById(regionId).orElse(null);
                if (region == null) continue;

                District district = District.builder()
                        .id(id)
                        .name(parts[3])                        // name_uz
                        .region(region)
                        .name_oz(parts[4])                     // name_oz
                        .name_ru(parts[5])                     // name_ru
                        .soato_id(Integer.parseInt(parts[2]))  // soato_id
                        .build();

                districtRepository.save(district);
                count++;
            }

            reader.close();
            log.info("Loaded {} districts", count);
        } catch (Exception e) {
            log.error("Failed to load districts", e);
        }
    }

    private void loadClasses() {
        if (classRepository.count() > 0) {
            log.info("Classes already exist, skipping");
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new ClassPathResource("classes.csv").getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );

            String line = reader.readLine();
            int count = 0;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                Integer classNumber = Integer.parseInt(parts[0].trim()); // class_number
                Long id = Long.parseLong(parts[1].trim());               // id

                classRepository.save(ClassEntity.builder()
                        .id(id)
                        .classNumber(classNumber)
                        .build());
                count++;
            }

            reader.close();
            log.info("Loaded {} classes", count);
        } catch (Exception e) {
            log.error("Failed to load classes", e);
        }
    }

    private void loadSubjects() {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new ClassPathResource("subjects.csv").getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );

            String line = reader.readLine(); // header
            int count = 0;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",", 2); // 2 - name ichida vergul bo'lsa ham
                Long id = Long.parseLong(parts[0].trim());
                String name = parts[1].trim();

                subjectRepository.save(Subject.builder()
                        .id(id)
                        .name(name)
                        .build());
                count++;
            }

            reader.close();
            log.info("Loaded {} subjects", count);
        } catch (Exception e) {
            log.error("Failed to load subjects", e);
        }
    }

    private void loadClassSubjects() {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new ClassPathResource("class_subjects.csv").getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );

            String line = reader.readLine(); // header
            int count = 0;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                Long classId   = Long.parseLong(parts[0].trim()); // class_id
                Long id        = Long.parseLong(parts[1].trim()); // id
                Long subjectId = Long.parseLong(parts[2].trim()); // subject_id

                ClassEntity classEntity = classRepository.findById(classId).orElse(null);
                Subject subject = subjectRepository.findById(subjectId).orElse(null);

                if (classEntity == null || subject == null) continue;

                classSubjectRepository.save(ClassSubject.builder()
                        .id(id)
                        .classEntity(classEntity)
                        .subject(subject)
                        .build());
                count++;
            }

            reader.close();
            log.info("Loaded {} class_subjects", count);
        } catch (Exception e) {
            log.error("Failed to load class_subjects", e);
        }
    }
}
