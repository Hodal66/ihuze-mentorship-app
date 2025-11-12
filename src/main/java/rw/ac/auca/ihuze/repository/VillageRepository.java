package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Village;

import java.util.List;
import java.util.Optional;

@Repository
public interface VillageRepository extends JpaRepository<Village, Long> {
    // Required: findBy... methods
    Optional<Village> findByVillageCode(String villageCode);
    Optional<Village> findByVillageName(String villageName);

    // Required: existsBy... methods
    boolean existsByVillageCode(String villageCode);
    boolean existsByVillageName(String villageName);

    // Location hierarchy queries
    List<Village> findByCellCellCode(String cellCode);
    List<Village> findByCellId(Long cellId);

    // Required: Sorting and Pagination
    Page<Village> findAllByOrderByVillageNameAsc(Pageable pageable);
    Page<Village> findByCellIdOrderByVillageNameAsc(Long cellId, Pageable pageable);

    // Custom query
    @Query("SELECT v FROM Village v WHERE v.cell.cellCode = :cellCode")
    List<Village> findVillagesByCellCode(@Param("cellCode") String cellCode);

    // Find village by code with users
    @Query("SELECT v FROM Village v LEFT JOIN FETCH v.users WHERE v.villageCode = :villageCode")
    Optional<Village> findByVillageCodeWithUsers(@Param("villageCode") String villageCode);
}