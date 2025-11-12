package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.Session;
import rw.ac.auca.ihuze.model.enums.SessionStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {

    // JPA Derived Query Methods
    List<Session> findByMentorId(Long mentorId);
    List<Session> findByMenteeId(Long menteeId);
    List<Session> findByStatus(SessionStatus status);
    List<Session> findByScheduledStartAfter(LocalDateTime dateTime);
    List<Session> findByScheduledStartBetween(LocalDateTime start, LocalDateTime end);

    // Paginated queries
    Page<Session> findByMentorId(Long mentorId, Pageable pageable);
    Page<Session> findByMenteeId(Long menteeId, Pageable pageable);
    Page<Session> findByStatus(SessionStatus status, Pageable pageable);

    // ExistsBy methods
    boolean existsByMentorIdAndScheduledStartBetween(Long mentorId, LocalDateTime start, LocalDateTime end);
    boolean existsByMenteeIdAndScheduledStartBetween(Long menteeId, LocalDateTime start, LocalDateTime end);

    // CountBy methods
    Long countByMentorId(Long mentorId);
    Long countByMenteeId(Long menteeId);
    Long countByStatus(SessionStatus status);

    // Custom queries
    @Query("SELECT s FROM Session s WHERE s.mentor.id = :mentorId AND s.scheduledStart >= :startDate ORDER BY s.scheduledStart ASC")
    List<Session> findUpcomingSessionsByMentorId(@Param("mentorId") Long mentorId, @Param("startDate") LocalDateTime startDate);

    @Query("SELECT s FROM Session s WHERE s.mentee.id = :menteeId AND s.scheduledStart >= :startDate ORDER BY s.scheduledStart ASC")
    List<Session> findUpcomingSessionsByMenteeId(@Param("menteeId") Long menteeId, @Param("startDate") LocalDateTime startDate);

    @Query("SELECT s FROM Session s WHERE s.status = 'COMPLETED' AND s.mentor.id = :mentorId")
    List<Session> findCompletedSessionsByMentorId(@Param("mentorId") Long mentorId);

    @Query("SELECT s FROM Session s WHERE s.status = 'COMPLETED' AND s.mentee.id = :menteeId")
    List<Session> findCompletedSessionsByMenteeId(@Param("menteeId") Long menteeId);

    @Query("SELECT COUNT(s) FROM Session s WHERE s.scheduledStart >= :startDate")
    Long countUpcomingSessions(@Param("startDate") LocalDateTime startDate);

    @Query("SELECT s FROM Session s WHERE LOWER(s.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.agenda) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Session> searchSessions(@Param("keyword") String keyword);
}