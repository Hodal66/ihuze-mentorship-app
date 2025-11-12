package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.User;
import rw.ac.auca.ihuze.model.enums.Role;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Required: findBy... methods
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phoneNumber);

    // Required: existsBy... methods
    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);

    // Required: Location-based queries (for getting users by province)
    List<User> findByVillageCellSectorDistrictProvinceProvinceCode(String provinceCode);
    List<User> findByVillageCellSectorDistrictProvinceProvinceName(String provinceName);

    // Required: Sorting and Pagination
    Page<User> findAllByOrderByFirstName(Pageable pageable);
    Page<User> findByRoleOrderByCreatedAtDesc(Role role, Pageable pageable);

    // Custom query methods for search
    @Query("SELECT u FROM User u WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<User> searchUsers(@Param("keyword") String keyword);

    // Count methods for statistics
    long countByRole(Role role);
    long countByIsActiveTrue();
    long countByIsEmailVerifiedTrue();

    // Find users by role
    List<User> findByRole(Role role);

    // Find active users
    List<User> findByIsActiveTrue();
}