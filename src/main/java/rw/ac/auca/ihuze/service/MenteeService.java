package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import rw.ac.auca.ihuze.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface MenteeService {
    // CRUD Operations
    MenteeProfile createMenteeProfile(User user, MenteeProfile menteeProfile);
    Optional<MenteeProfile> getMenteeProfileById(Long id);
    Optional<MenteeProfile> getMenteeProfileByUserId(Long userId);
    List<MenteeProfile> getAllMenteeProfiles();
    Page<MenteeProfile> getAllMenteeProfiles(Pageable pageable);
    MenteeProfile updateMenteeProfile(Long id, MenteeProfile menteeDetails);
    void deleteMenteeProfile(Long id);

    // Business Logic Methods
    List<MenteeProfile> getMenteesByCareerInterest(String interest);
    List<MenteeProfile> getMenteesByCurrentPosition(String position);
    List<MenteeProfile> searchMentees(String keyword);

    // Statistics
    long getTotalMentees();
    List<String> getPopularCareerInterests();
}
