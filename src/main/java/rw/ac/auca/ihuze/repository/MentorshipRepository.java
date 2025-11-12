package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Mentorship;
import rw.ac.auca.ihuze.model.enums.MentorshipStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface MentorshipRepository extends JpaRepository<Mentorship, Long> {
    // Required: findBy... methods
    List<Mentorship> findByMentorId(Long mentorId);
    List<Mentorship> findByMenteeId(Long menteeId);
    Optional<Mentorship> findByMentorIdAndMenteeId(Long mentorId, Long menteeId);

    // Required: existsBy... methods
    boolean existsByMentorIdAndMenteeIdAndStatus(Long mentorId, Long menteeId, MentorshipStatus status);

    // Find by status
    List<Mentorship> findByStatus(MentorshipStatus status);
    List<Mentorship> findByMentorIdAndStatus(Long mentorId, MentorshipStatus status);
    List<Mentorship> findByMenteeIdAndStatus(Long menteeId, MentorshipStatus status);

    // Required: Sorting and Pagination
    Page<Mentorship> findAllByOrderByStartedAtDesc(Pageable pageable);
    Page<Mentorship> findByMentorIdOrderByStartedAtDesc(Long mentorId, Pageable pageable);
    Page<Mentorship> findByMenteeIdOrderByStartedAtDesc(Long menteeId, Pageable pageable);

    // Count active mentorships
    long countByStatus(MentorshipStatus status);

    // Custom query for active mentorships
    @Query("SELECT m FROM Mentorship m WHERE m.status = 'ACTIVE' AND (m.mentor.id = :userId OR m.mentee.id = :userId)")
    List<Mentorship> findActiveMentorshipsByUserId(@Param("userId") Long userId);
}