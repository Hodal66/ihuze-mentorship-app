package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import rw.ac.auca.ihuze.model.entity.*;

import java.util.List;
import java.util.Optional;

public interface LocationService {
    // Province CRUD
    List<Province> getAllProvinces();
    Page<Province> getAllProvinces(Pageable pageable);
    Optional<Province> getProvinceByCode(String provinceCode);
    Optional<Province> getProvinceByName(String provinceName);
    boolean provinceExistsByCode(String provinceCode);

    // District CRUD
    List<District> getDistrictsByProvinceCode(String provinceCode);
    List<District> getDistrictsByProvinceName(String provinceName);
    Optional<District> getDistrictByCode(String districtCode);

    // Sector CRUD
    List<Sector> getSectorsByDistrictCode(String districtCode);
    Optional<Sector> getSectorByCode(String sectorCode);

    // Cell CRUD
    List<Cell> getCellsBySectorCode(String sectorCode);
    Optional<Cell> getCellByCode(String cellCode);

    // Village CRUD
    List<Village> getVillagesByCellCode(String cellCode);
    Optional<Village> getVillageByCode(String villageCode);

    // Location Hierarchy
    LocationHierarchy getLocationHierarchyByVillageCode(String villageCode);

    class LocationHierarchy {
        public Village village;
        public Cell cell;
        public Sector sector;
        public District district;
        public Province province;
    }
}