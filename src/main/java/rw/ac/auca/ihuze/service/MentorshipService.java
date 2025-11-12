package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import rw.ac.auca.ihuze.model.entity.Mentorship;
import rw.ac.auca.ihuze.model.enums.MentorshipStatus;

import java.util.List;
import java.util.Optional;

public interface MentorshipService {
    // CRUD Operations
    Mentorship createMentorship(Long mentorId, Long menteeId);
    Optional<Mentorship> getMentorshipById(Long id);
    List<Mentorship> getAllMentorships();
    Page<Mentorship> getAllMentorships(Pageable pageable);
    Mentorship updateMentorship(Long id, Mentorship mentorshipDetails);
    void deleteMentorship(Long id);

    // Business Logic Methods
    List<Mentorship> getMentorshipsByMentorId(Long mentorId);
    List<Mentorship> getMentorshipsByMenteeId(Long menteeId);
    List<Mentorship> getMentorshipsByStatus(MentorshipStatus status);
    Optional<Mentorship> getActiveMentorship(Long mentorId, Long menteeId);

    // Mentorship Management
    Mentorship endMentorship(Long mentorshipId);
    Mentorship cancelMentorship(Long mentorshipId);
    boolean isMentorshipActive(Long mentorId, Long menteeId);

    // Statistics
    long getTotalMentorships();
    long getActiveMentorshipsCount();
    long getMentorshipsCountByStatus(MentorshipStatus status);
    List<Mentorship> getActiveMentorshipsByUserId(Long userId);
}
