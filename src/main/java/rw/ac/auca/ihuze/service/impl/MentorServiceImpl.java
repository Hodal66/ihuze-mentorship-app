package rw.ac.auca.ihuze.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.model.entity.User;
import rw.ac.auca.ihuze.repository.MentorProfileRepository;
import rw.ac.auca.ihuze.service.MentorService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MentorServiceImpl implements MentorService {

    @Autowired
    private MentorProfileRepository mentorProfileRepository;

    @Override
    public MentorProfile createMentorProfile(User user, MentorProfile mentorProfile) {
        // Check if user already has a mentor profile
        if (mentorProfileRepository.existsByUserId(user.getId())) {
            throw new RuntimeException("User already has a mentor profile");
        }

        // Associate user with mentor profile
        mentorProfile.setUser(user);
        mentorProfile.setIsAvailable(true); // Default to available

        return mentorProfileRepository.save(mentorProfile);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MentorProfile> getMentorProfileById(Long id) {
        return mentorProfileRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MentorProfile> getMentorProfileByUserId(Long userId) {
        return mentorProfileRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorProfile> getAllMentorProfiles() {
        return mentorProfileRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MentorProfile> getAllMentorProfiles(Pageable pageable) {
        return mentorProfileRepository.findAllByOrderByUserFirstName(pageable);
    }

    @Override
    public MentorProfile updateMentorProfile(Long id, MentorProfile mentorDetails) {
        MentorProfile mentorProfile = mentorProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mentor profile not found with id: " + id));

        // Update fields
        if (mentorDetails.getBio() != null) {
            mentorProfile.setBio(mentorDetails.getBio());
        }
        if (mentorDetails.getCompany() != null) {
            mentorProfile.setCompany(mentorDetails.getCompany());
        }
        if (mentorDetails.getIndustry() != null) {
            mentorProfile.setIndustry(mentorDetails.getIndustry());
        }
        if (mentorDetails.getJobTitle() != null) {
            mentorProfile.setJobTitle(mentorDetails.getJobTitle());
        }
        if (mentorDetails.getYearsOfExperience() != null) {
            mentorProfile.setYearsOfExperience(mentorDetails.getYearsOfExperience());
        }
        if (mentorDetails.getLinkedInUrl() != null) {
            mentorProfile.setLinkedInUrl(mentorDetails.getLinkedInUrl());
        }
        if (mentorDetails.getPortfolioUrl() != null) {
            mentorProfile.setPortfolioUrl(mentorDetails.getPortfolioUrl());
        }
        if (mentorDetails.getExpertiseAreas() != null) {
            mentorProfile.setExpertiseAreas(mentorDetails.getExpertiseAreas());
        }
        if (mentorDetails.getAvailability() != null) {
            mentorProfile.setAvailability(mentorDetails.getAvailability());
        }
        if (mentorDetails.getMaxMentees() != null) {
            mentorProfile.setMaxMentees(mentorDetails.getMaxMentees());
        }

        return mentorProfileRepository.save(mentorProfile);
    }

    @Override
    public void deleteMentorProfile(Long id) {
        MentorProfile mentorProfile = mentorProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mentor profile not found with id: " + id));
        mentorProfileRepository.delete(mentorProfile);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorProfile> getAvailableMentors() {
        return mentorProfileRepository.findByIsAvailableTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MentorProfile> getAvailableMentors(Pageable pageable) {
        return mentorProfileRepository.findByIsAvailableTrue(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorProfile> getMentorsByIndustry(String industry) {
        return mentorProfileRepository.findByIndustry(industry);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorProfile> getMentorsByExpertise(String expertise) {
        return mentorProfileRepository.findByExpertiseContaining(expertise);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorProfile> searchMentors(String keyword) {
        return mentorProfileRepository.findByExpertiseContaining(keyword);
    }

    @Override
    public MentorProfile setMentorAvailability(Long mentorId, boolean isAvailable) {
        MentorProfile mentorProfile = mentorProfileRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("Mentor profile not found with id: " + mentorId));
        mentorProfile.setIsAvailable(isAvailable);
        return mentorProfileRepository.save(mentorProfile);
    }

    @Override
    public MentorProfile updateMaxMentees(Long mentorId, Integer maxMentees) {
        MentorProfile mentorProfile = mentorProfileRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("Mentor profile not found with id: " + mentorId));

        if (maxMentees < 1) {
            throw new RuntimeException("Max mentees must be at least 1");
        }

        mentorProfile.setMaxMentees(maxMentees);
        return mentorProfileRepository.save(mentorProfile);
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalMentors() {
        return mentorProfileRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long getAvailableMentorsCount() {
        return mentorProfileRepository.countByIsAvailableTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public long getMentorsCountByIndustry(String industry) {
        return mentorProfileRepository.findByIndustry(industry).size();
    }
}