package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Province;

import java.util.Optional;

@Repository
public interface ProvinceRepository extends JpaRepository<Province, Long> {
    // Required: findBy... methods
    Optional<Province> findByProvinceCode(String provinceCode);
    Optional<Province> findByProvinceName(String provinceName);

    // Required: existsBy... methods
    boolean existsByProvinceCode(String provinceCode);
    boolean existsByProvinceName(String provinceName);

    // Required: Sorting and Pagination
    Page<Province> findAllByOrderByProvinceNameAsc(Pageable pageable);
    Page<Province> findAllByOrderByProvinceCodeAsc(Pageable pageable);
}
