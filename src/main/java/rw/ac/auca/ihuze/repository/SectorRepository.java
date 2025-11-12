package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Sector;

import java.util.List;
import java.util.Optional;

@Repository
public interface SectorRepository extends JpaRepository<Sector, Long> {
    // Required: findBy... methods
    Optional<Sector> findBySectorCode(String sectorCode);
    Optional<Sector> findBySectorName(String sectorName);

    // Required: existsBy... methods
    boolean existsBySectorCode(String sectorCode);
    boolean existsBySectorName(String sectorName);

    // Location hierarchy queries
    List<Sector> findByDistrictDistrictCode(String districtCode);
    List<Sector> findByDistrictId(Long districtId);

    // Required: Sorting and Pagination
    Page<Sector> findAllByOrderBySectorNameAsc(Pageable pageable);
    Page<Sector> findByDistrictIdOrderBySectorNameAsc(Long districtId, Pageable pageable);

    // Custom query
    @Query("SELECT s FROM Sector s WHERE s.district.districtCode = :districtCode")
    List<Sector> findSectorsByDistrictCode(@Param("districtCode") String districtCode);
}