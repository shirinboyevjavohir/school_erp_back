package uz.school.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.school.entity.District;
import uz.school.entity.Region;
import uz.school.entity.School;
import uz.school.service.LocationService;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    @GetMapping("/regions")
    public ResponseEntity<List<Region>> getAllRegions() {
        return ResponseEntity.ok(locationService.getAllRegions());
    }

    @GetMapping("/districts")
    public ResponseEntity<List<District>> getAllDistricts() {
        return ResponseEntity.ok(locationService.getAllDistricts());
    }

    @GetMapping("/regions/{regionId}/districts")
    public ResponseEntity<List<District>> getDistrictsByRegion(@PathVariable Long regionId) {
        return ResponseEntity.ok(locationService.getDistrictsByRegion(regionId));
    }

    @GetMapping("/regions/{regionId}/schools")
    public ResponseEntity<List<School>> getSchoolsByRegion(@PathVariable Long regionId) {
        return ResponseEntity.ok(locationService.getSchoolsByRegion(regionId));
    }

    @GetMapping("/districts/{districtId}/schools")
    public ResponseEntity<List<School>> getSchoolsByDistrict(@PathVariable Long districtId) {
        return ResponseEntity.ok(locationService.getSchoolsByDistrict(districtId));
    }
}
