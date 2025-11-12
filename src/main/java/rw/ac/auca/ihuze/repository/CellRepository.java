package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Cell;

import java.util.List;
import java.util.Optional;

@Repository
public interface CellRepository extends JpaRepository<Cell, Long> {
    // Required: findBy... methods
    Optional<Cell> findByCellCode(String cellCode);
    Optional<Cell> findByCellName(String cellName);

    // Required: existsBy... methods
    boolean existsByCellCode(String cellCode);
    boolean existsByCellName(String cellName);

    // Location hierarchy queries
    List<Cell> findBySectorSectorCode(String sectorCode);
    List<Cell> findBySectorId(Long sectorId);

    // Required: Sorting and Pagination
    Page<Cell> findAllByOrderByCellNameAsc(Pageable pageable);
    Page<Cell> findBySectorIdOrderByCellNameAsc(Long sectorId, Pageable pageable);

    // Custom query
    @Query("SELECT c FROM Cell c WHERE c.sector.sectorCode = :sectorCode")
    List<Cell> findCellsBySectorCode(@Param("sectorCode") String sectorCode);
}