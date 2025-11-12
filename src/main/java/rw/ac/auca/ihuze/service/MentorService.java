package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface MentorService {
    // CRUD Operations
    MentorProfile createMentorProfile(User user, MentorProfile mentorProfile);
    Optional<MentorProfile> getMentorProfileById(Long id);
    Optional<MentorProfile> getMentorProfileByUserId(Long userId);
    List<MentorProfile> getAllMentorProfiles();
    Page<MentorProfile> getAllMentorProfiles(Pageable pageable);
    MentorProfile updateMentorProfile(Long id, MentorProfile mentorDetails);
    void deleteMentorProfile(Long id);

    // Business Logic Methods
    List<MentorProfile> getAvailableMentors();
    Page<MentorProfile> getAvailableMentors(Pageable pageable);
    List<MentorProfile> getMentorsByIndustry(String industry);
    List<MentorProfile> getMentorsByExpertise(String expertise);
    List<MentorProfile> searchMentors(String keyword);

    // Availability Management
    MentorProfile setMentorAvailability(Long mentorId, boolean isAvailable);
    MentorProfile updateMaxMentees(Long mentorId, Integer maxMentees);

    // Statistics
    long getTotalMentors();
    long getAvailableMentorsCount();
    long getMentorsCountByIndustry(String industry);
}
