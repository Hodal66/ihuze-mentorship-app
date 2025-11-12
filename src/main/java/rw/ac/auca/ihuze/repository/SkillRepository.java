package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Skill;

import java.util.List;
import java.util.Optional;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
    // Required: findBy... methods
    Optional<Skill> findByName(String name);
    List<Skill> findByCategory(String category);

    // Required: existsBy... methods
    boolean existsByName(String name);

    // Required: Sorting and Pagination
    Page<Skill> findAllByOrderByNameAsc(Pageable pageable);
    Page<Skill> findByCategoryOrderByNameAsc(String category, Pageable pageable);

    // Search skills
    @Query("SELECT s FROM Skill s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Skill> searchSkills(@Param("keyword") String keyword);

    // Find skills by user
    @Query("SELECT s FROM Skill s JOIN s.users u WHERE u.id = :userId")
    List<Skill> findByUserId(@Param("userId") Long userId);
}