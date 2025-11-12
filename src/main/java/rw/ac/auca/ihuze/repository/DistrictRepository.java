package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.District;

import java.util.List;
import java.util.Optional;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    // Required: findBy... methods
    Optional<District> findByDistrictCode(String districtCode);
    Optional<District> findByDistrictName(String districtName);

    // Required: existsBy... methods
    boolean existsByDistrictCode(String districtCode);
    boolean existsByDistrictName(String districtName);

    // Location hierarchy queries
    List<District> findByProvinceProvinceCode(String provinceCode);
    List<District> findByProvinceProvinceName(String provinceName);

    // Required: Sorting and Pagination
    Page<District> findAllByOrderByDistrictNameAsc(Pageable pageable);
    Page<District> findByProvinceIdOrderByDistrictNameAsc(Long provinceId, Pageable pageable);

    // Custom query with pagination
    @Query("SELECT d FROM District d WHERE d.province.provinceCode = :provinceCode")
    Page<District> findByProvinceCodeWithPagination(@Param("provinceCode") String provinceCode, Pageable pageable);
}