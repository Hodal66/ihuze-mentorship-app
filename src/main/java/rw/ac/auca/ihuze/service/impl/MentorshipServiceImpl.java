package rw.ac.auca.ihuze.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.model.entity.Mentorship;
import rw.ac.auca.ihuze.model.enums.MentorshipStatus;
import rw.ac.auca.ihuze.repository.MenteeProfileRepository;
import rw.ac.auca.ihuze.repository.MentorProfileRepository;
import rw.ac.auca.ihuze.repository.MentorshipRepository;
import rw.ac.auca.ihuze.service.MentorshipService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MentorshipServiceImpl implements MentorshipService {

    @Autowired
    private MentorshipRepository mentorshipRepository;

    @Autowired
    private MentorProfileRepository mentorProfileRepository;

    @Autowired
    private MenteeProfileRepository menteeProfileRepository;

    @Override
    public Mentorship createMentorship(Long mentorId, Long menteeId) {
        // Check if mentor exists
        MentorProfile mentor = mentorProfileRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("Mentor not found with id: " + mentorId));

        // Check if mentee exists
        MenteeProfile mentee = menteeProfileRepository.findById(menteeId)
                .orElseThrow(() -> new RuntimeException("Mentee not found with id: " + menteeId));

        // Check if mentorship already exists and is active
        if (mentorshipRepository.existsByMentorIdAndMenteeIdAndStatus(mentorId, menteeId, MentorshipStatus.ACTIVE)) {
            throw new RuntimeException("Active mentorship already exists between this mentor and mentee");
        }

        // Check if mentor is available
        if (!mentor.getIsAvailable()) {
            throw new RuntimeException("Mentor is not available for new mentorships");
        }

        // Check if mentor has reached max mentees
        long activeMentorships = mentorshipRepository.findByMentorIdAndStatus(mentorId, MentorshipStatus.ACTIVE).size();
        if (activeMentorships >= mentor.getMaxMentees()) {
            throw new RuntimeException("Mentor has reached maximum number of mentees");
        }

        // Create new mentorship
        Mentorship mentorship = new Mentorship(mentor, mentee);
        return mentorshipRepository.save(mentorship);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Mentorship> getMentorshipById(Long id) {
        return mentorshipRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Mentorship> getAllMentorships() {
        return mentorshipRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Mentorship> getAllMentorships(Pageable pageable) {
        return mentorshipRepository.findAllByOrderByStartedAtDesc(pageable);
    }

    @Override
    public Mentorship updateMentorship(Long id, Mentorship mentorshipDetails) {
        Mentorship mentorship = mentorshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mentorship not found with id: " + id));

        // Update fields that can be modified
        if (mentorshipDetails.getStatus() != null) {
            mentorship.setStatus(mentorshipDetails.getStatus());
        }
        if (mentorshipDetails.getEndedAt() != null) {
            mentorship.setEndedAt(mentorshipDetails.getEndedAt());
        }

        return mentorshipRepository.save(mentorship);
    }

    @Override
    public void deleteMentorship(Long id) {
        Mentorship mentorship = mentorshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mentorship not found with id: " + id));
        mentorshipRepository.delete(mentorship);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Mentorship> getMentorshipsByMentorId(Long mentorId) {
        return mentorshipRepository.findByMentorId(mentorId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Mentorship> getMentorshipsByMenteeId(Long menteeId) {
        return mentorshipRepository.findByMenteeId(menteeId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Mentorship> getMentorshipsByStatus(MentorshipStatus status) {
        return mentorshipRepository.findByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Mentorship> getActiveMentorship(Long mentorId, Long menteeId) {
        return mentorshipRepository.findByMentorIdAndMenteeId(mentorId, menteeId)
                .stream()
                .filter(mentorship -> mentorship.getStatus() == MentorshipStatus.ACTIVE)
                .findFirst();
    }

    @Override
    public Mentorship endMentorship(Long mentorshipId) {
        Mentorship mentorship = mentorshipRepository.findById(mentorshipId)
                .orElseThrow(() -> new RuntimeException("Mentorship not found with id: " + mentorshipId));

        mentorship.endMentorship();
        return mentorshipRepository.save(mentorship);
    }

    @Override
    public Mentorship cancelMentorship(Long mentorshipId) {
        Mentorship mentorship = mentorshipRepository.findById(mentorshipId)
                .orElseThrow(() -> new RuntimeException("Mentorship not found with id: " + mentorshipId));

        mentorship.setStatus(MentorshipStatus.CANCELLED);
        return mentorshipRepository.save(mentorship);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isMentorshipActive(Long mentorId, Long menteeId) {
        return mentorshipRepository.existsByMentorIdAndMenteeIdAndStatus(mentorId, menteeId, MentorshipStatus.ACTIVE);
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalMentorships() {
        return mentorshipRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long getActiveMentorshipsCount() {
        return mentorshipRepository.countByStatus(MentorshipStatus.ACTIVE);
    }

    @Override
    @Transactional(readOnly = true)
    public long getMentorshipsCountByStatus(MentorshipStatus status) {
        return mentorshipRepository.countByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Mentorship> getActiveMentorshipsByUserId(Long userId) {
        return mentorshipRepository.findActiveMentorshipsByUserId(userId);
    }
}