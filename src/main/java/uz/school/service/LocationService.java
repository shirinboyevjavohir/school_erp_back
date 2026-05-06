package uz.school.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.school.entity.District;
import uz.school.entity.Region;
import uz.school.entity.School;
import uz.school.exception.AppException;
import uz.school.repository.DistrictRepository;
import uz.school.repository.RegionRepository;
import uz.school.repository.SchoolRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final RegionRepository regionRepository;
    private final DistrictRepository districtRepository;
    private final SchoolRepository schoolRepository;

    public List<Region> getAllRegions() {
        return regionRepository.findAll();
    }

    public List<District> getAllDistricts() {
        return districtRepository.findAll();
    }

    public List<District> getDistrictsByRegion(Long regionId) {
        if (!regionRepository.existsById(regionId)) {
            throw new AppException("Region not found");
        }
        return districtRepository.findByRegionId(regionId);
    }

    public List<School> getSchoolsByRegion(Long regionId) {
        if (!regionRepository.existsById(regionId)) {
            throw new AppException("Region not found");
        }
        return schoolRepository.findByRegionId(regionId);
    }

    public List<School> getSchoolsByDistrict(Long districtId) {
        if (!districtRepository.existsById(districtId)) {
            throw new AppException("District not found");
        }
        return schoolRepository.findByDistrictId(districtId);
    }
}
