package rw.ac.auca.ihuze.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.ac.auca.ihuze.model.entity.MentorshipRequest;
import rw.ac.auca.ihuze.model.enums.RequestStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface MentorshipRequestRepository extends JpaRepository<MentorshipRequest, Long> {
    // Required methods
    List<MentorshipRequest> findByMentorId(Long mentorId);
    List<MentorshipRequest> findByMenteeId(Long menteeId);
    List<MentorshipRequest> findByStatus(RequestStatus status);
    Optional<MentorshipRequest> findByMenteeIdAndMentorId(Long menteeId, Long mentorId);

    // Required: existsBy... methods
    boolean existsByMenteeIdAndMentorIdAndStatus(Long menteeId, Long mentorId, RequestStatus status);

    // Required: Sorting and Pagination
    Page<MentorshipRequest> findAllByOrderByCreatedAtDesc(Pageable pageable);

    // Count methods
    long countByMentorIdAndStatus(Long mentorId, RequestStatus status);
}