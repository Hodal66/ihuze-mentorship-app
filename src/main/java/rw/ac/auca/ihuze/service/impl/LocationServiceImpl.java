package rw.ac.auca.ihuze.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.auca.ihuze.model.entity.*;
import rw.ac.auca.ihuze.repository.*;
import rw.ac.auca.ihuze.service.LocationService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LocationServiceImpl implements LocationService {

    @Autowired
    private ProvinceRepository provinceRepository;

    @Autowired
    private DistrictRepository districtRepository;

    @Autowired
    private SectorRepository sectorRepository;

    @Autowired
    private CellRepository cellRepository;

    @Autowired
    private VillageRepository villageRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Province> getAllProvinces(Pageable pageable) {
        return provinceRepository.findAllByOrderByProvinceNameAsc(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Province> getProvinceByCode(String provinceCode) {
        return provinceRepository.findByProvinceCode(provinceCode);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Province> getProvinceByName(String provinceName) {
        return provinceRepository.findByProvinceName(provinceName);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean provinceExistsByCode(String provinceCode) {
        return provinceRepository.existsByProvinceCode(provinceCode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<District> getDistrictsByProvinceCode(String provinceCode) {
        return districtRepository.findByProvinceProvinceCode(provinceCode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<District> getDistrictsByProvinceName(String provinceName) {
        return districtRepository.findByProvinceProvinceName(provinceName);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<District> getDistrictByCode(String districtCode) {
        return districtRepository.findByDistrictCode(districtCode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Sector> getSectorsByDistrictCode(String districtCode) {
        return sectorRepository.findByDistrictDistrictCode(districtCode);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Sector> getSectorByCode(String sectorCode) {
        return sectorRepository.findBySectorCode(sectorCode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cell> getCellsBySectorCode(String sectorCode) {
        return cellRepository.findBySectorSectorCode(sectorCode);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cell> getCellByCode(String cellCode) {
        return cellRepository.findByCellCode(cellCode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Village> getVillagesByCellCode(String cellCode) {
        return villageRepository.findByCellCellCode(cellCode);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Village> getVillageByCode(String villageCode) {
        return villageRepository.findByVillageCode(villageCode);
    }

    @Override
    @Transactional(readOnly = true)
    public LocationHierarchy getLocationHierarchyByVillageCode(String villageCode) {
        Optional<Village> villageOpt = villageRepository.findByVillageCode(villageCode);
        if (villageOpt.isEmpty()) {
            return null;
        }

        Village village = villageOpt.get();
        Cell cell = village.getCell();
        Sector sector = cell.getSector();
        District district = sector.getDistrict();
        Province province = district.getProvince();

        LocationHierarchy hierarchy = new LocationHierarchy();
        hierarchy.village = village;
        hierarchy.cell = cell;
        hierarchy.sector = sector;
        hierarchy.district = district;
        hierarchy.province = province;

        return hierarchy;
    }
}