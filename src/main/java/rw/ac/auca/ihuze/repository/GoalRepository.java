package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Goal;
import rw.ac.auca.ihuze.model.enums.GoalStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface GoalRepository extends JpaRepository<Goal, Long> {
    // Required: findBy... methods
    List<Goal> findByMenteeId(Long menteeId);
    Optional<Goal> findByIdAndMenteeId(Long id, Long menteeId);

    // Required: existsBy... methods
    boolean existsByMenteeIdAndTitle(Long menteeId, String title);

    // Find by status
    List<Goal> findByStatus(GoalStatus status);
    List<Goal> findByMenteeIdAndStatus(Long menteeId, GoalStatus status);

    // Find overdue goals
    @Query("SELECT g FROM Goal g WHERE g.targetDate < :today AND g.status NOT IN ('COMPLETED', 'CANCELLED')")
    List<Goal> findOverdueGoals(@Param("today") LocalDate today);

    // Required: Sorting and Pagination
    Page<Goal> findAllByOrderByCreatedAtDesc(Pageable pageable);
    Page<Goal> findByMenteeIdOrderByCreatedAtDesc(Long menteeId, Pageable pageable);
    Page<Goal> findByMenteeIdAndStatusOrderByTargetDateAsc(Long menteeId, GoalStatus status, Pageable pageable);

    // Count goals by status for mentee
    long countByMenteeIdAndStatus(Long menteeId, GoalStatus status);
}