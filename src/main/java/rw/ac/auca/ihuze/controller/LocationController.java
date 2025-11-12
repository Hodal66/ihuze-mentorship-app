package rw.ac.auca.ihuze.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.auca.ihuze.model.entity.*;
import rw.ac.auca.ihuze.service.LocationService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*")
public class LocationController {

    @Autowired
    private LocationService locationService;

    // GET all provinces with pagination
    @GetMapping("/provinces")
    public ResponseEntity<Page<Province>> getAllProvinces(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Province> provinces = locationService.getAllProvinces(pageable);
        return ResponseEntity.ok(provinces);
    }

    // GET province by code
    @GetMapping("/provinces/{provinceCode}")
    public ResponseEntity<Province> getProvinceByCode(@PathVariable String provinceCode) {
        Optional<Province> province = locationService.getProvinceByCode(provinceCode);
        return province.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET districts by province code
    @GetMapping("/provinces/{provinceCode}/districts")
    public ResponseEntity<List<District>> getDistrictsByProvince(@PathVariable String provinceCode) {
        List<District> districts = locationService.getDistrictsByProvinceCode(provinceCode);
        return ResponseEntity.ok(districts);
    }

    // GET sectors by district code
    @GetMapping("/districts/{districtCode}/sectors")
    public ResponseEntity<List<Sector>> getSectorsByDistrict(@PathVariable String districtCode) {
        List<Sector> sectors = locationService.getSectorsByDistrictCode(districtCode);
        return ResponseEntity.ok(sectors);
    }

    // GET cells by sector code
    @GetMapping("/sectors/{sectorCode}/cells")
    public ResponseEntity<List<Cell>> getCellsBySector(@PathVariable String sectorCode) {
        List<Cell> cells = locationService.getCellsBySectorCode(sectorCode);
        return ResponseEntity.ok(cells);
    }

    // GET villages by cell code
    @GetMapping("/cells/{cellCode}/villages")
    public ResponseEntity<List<Village>> getVillagesByCell(@PathVariable String cellCode) {
        List<Village> villages = locationService.getVillagesByCellCode(cellCode);
        return ResponseEntity.ok(villages);
    }

    // GET location hierarchy by village code
    @GetMapping("/hierarchy/{villageCode}")
    public ResponseEntity<LocationService.LocationHierarchy> getLocationHierarchy(@PathVariable String villageCode) {
        LocationService.LocationHierarchy hierarchy = locationService.getLocationHierarchyByVillageCode(villageCode);
        if (hierarchy != null) {
            return ResponseEntity.ok(hierarchy);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET district by code
    @GetMapping("/districts/{districtCode}")
    public ResponseEntity<District> getDistrictByCode(@PathVariable String districtCode) {
        Optional<District> district = locationService.getDistrictByCode(districtCode);
        return district.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET sector by code
    @GetMapping("/sectors/{sectorCode}")
    public ResponseEntity<Sector> getSectorByCode(@PathVariable String sectorCode) {
        Optional<Sector> sector = locationService.getSectorByCode(sectorCode);
        return sector.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET cell by code
    @GetMapping("/cells/{cellCode}")
    public ResponseEntity<Cell> getCellByCode(@PathVariable String cellCode) {
        Optional<Cell> cell = locationService.getCellByCode(cellCode);
        return cell.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET village by code
    @GetMapping("/villages/{villageCode}")
    public ResponseEntity<Village> getVillageByCode(@PathVariable String villageCode) {
        Optional<Village> village = locationService.getVillageByCode(villageCode);
        return village.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}