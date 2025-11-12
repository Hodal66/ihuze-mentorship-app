package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.repository.MentorProfileRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MentorProfileService {

    private final MentorProfileRepository mentorProfileRepository;

    public MentorProfileService(MentorProfileRepository mentorProfileRepository) {
        this.mentorProfileRepository = mentorProfileRepository;
    }

    // CREATE mentor profile
    public MentorProfile createMentorProfile(MentorProfile mentorProfile) {
        return mentorProfileRepository.save(mentorProfile);
    }

    // GET all mentor profiles
    public List<MentorProfile> getAllMentorProfiles() {
        return mentorProfileRepository.findAll();
    }

    // GET all mentor profiles with pagination
    public Page<MentorProfile> getAllMentorProfiles(Pageable pageable) {
        return mentorProfileRepository.findAll(pageable);
    }

    // GET all mentor profiles with page/size parameters
    public List<MentorProfile> getAllMentorProfiles(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MentorProfile> mentorPage = mentorProfileRepository.findAll(pageable);
        return mentorPage.getContent();
    }

    // GET mentor profile by ID
    public Optional<MentorProfile> getMentorProfileById(Long id) {
        return mentorProfileRepository.findById(id);
    }

    // GET mentor profile by user ID
    public Optional<MentorProfile> getMentorProfileByUserId(Long userId) {
        return mentorProfileRepository.findByUserId(userId);
    }

    // GET mentors by user ID (returns list)
    public List<MentorProfile> getMentorsByUserId(Long userId) {
        return mentorProfileRepository.findByUser_Id(userId);
    }

    // SAVE/UPDATE mentor profile
    public MentorProfile saveMentorProfile(MentorProfile mentorProfile) {
        return mentorProfileRepository.save(mentorProfile);
    }

    // UPDATE mentor profile
    public MentorProfile updateMentorProfile(Long mentorId, MentorProfile request) {
        Optional<MentorProfile> existingMentor = mentorProfileRepository.findById(mentorId);
        if (existingMentor.isPresent()) {
            MentorProfile mentorToUpdate = existingMentor.get();
            // Update fields
            if (request.getIndustry() != null) mentorToUpdate.setIndustry(request.getIndustry());
            if (request.getExpertise() != null) mentorToUpdate.setExpertise(request.getExpertise());
            if (request.getBio() != null) mentorToUpdate.setBio(request.getBio());
            if (request.getHourlyRate() != null) mentorToUpdate.setHourlyRate(request.getHourlyRate());
            if (request.getAvailability() != null) mentorToUpdate.setAvailability(request.getAvailability());
            if (request.getSkills() != null) mentorToUpdate.setSkills(request.getSkills());

            return mentorProfileRepository.save(mentorToUpdate);
        }
        throw new RuntimeException("Mentor not found with id: " + mentorId);
    }

    // UPDATE mentor skills
    public MentorProfile updateMentorSkills(Long mentorId, MentorProfile request) {
        Optional<MentorProfile> existingMentor = mentorProfileRepository.findById(mentorId);
        if (existingMentor.isPresent()) {
            MentorProfile mentorToUpdate = existingMentor.get();
            if (request.getSkills() != null) {
                mentorToUpdate.setSkills(request.getSkills());
            }
            return mentorProfileRepository.save(mentorToUpdate);
        }
        throw new RuntimeException("Mentor not found with id: " + mentorId);
    }

    // DELETE mentor profile
    public void deleteMentorProfile(Long id) {
        mentorProfileRepository.deleteById(id);
    }

    // GET available mentors
    public List<MentorProfile> getAvailableMentors() {
        return mentorProfileRepository.findByIsAvailableTrue();
    }

    // GET available mentors with pagination
    public Page<MentorProfile> getAvailableMentors(Pageable pageable) {
        return mentorProfileRepository.findByIsAvailableTrue(pageable);
    }

    // GET available mentors with page/size parameters
    public List<MentorProfile> getAvailableMentors(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MentorProfile> availableMentors = mentorProfileRepository.findByIsAvailableTrue(pageable);
        return availableMentors.getContent();
    }

    // GET mentors by industry
    public List<MentorProfile> getMentorsByIndustry(String industry) {
        return mentorProfileRepository.findByIndustry(industry);
    }

    // GET mentors by skill
    public List<MentorProfile> getMentorsBySkill(String skill) {
        return mentorProfileRepository.findBySkillsContaining(skill);
    }

    // SEARCH mentors by expertise
    public List<MentorProfile> searchMentorsByExpertise(String expertise) {
        return mentorProfileRepository.findByExpertiseContaining(expertise);
    }

    // TOGGLE availability
    public MentorProfile toggleAvailability(Long id, Boolean availability) {
        MentorProfile mentor = mentorProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mentor not found"));
        mentor.setIsAvailable(availability);
        return mentorProfileRepository.save(mentor);
    }

    // GET mentor statistics
    public Long getMentorStatistics() {
        return mentorProfileRepository.count();
    }

    // CHECK if mentor exists by user ID
    public boolean existsByUserId(Long userId) {
        return mentorProfileRepository.existsByUserId(userId);
    }
}