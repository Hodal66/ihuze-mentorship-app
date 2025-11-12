package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import rw.ac.auca.ihuze.repository.MenteeProfileRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MenteeProfileService {

    private final MenteeProfileRepository menteeProfileRepository;

    public MenteeProfileService(MenteeProfileRepository menteeProfileRepository) {
        this.menteeProfileRepository = menteeProfileRepository;
    }

    public List<MenteeProfile> getAllMenteeProfiles() {
        return menteeProfileRepository.findAll();
    }

    public Page<MenteeProfile> getAllMenteeProfiles(Pageable pageable) {
        return menteeProfileRepository.findAll(pageable);
    }

    public Optional<MenteeProfile> getMenteeProfileById(Long id) {
        return menteeProfileRepository.findById(id);
    }

    public Optional<MenteeProfile> getMenteeProfileByUserId(Long userId) {
        return menteeProfileRepository.findByUserId(userId);
    }

    public MenteeProfile saveMenteeProfile(MenteeProfile menteeProfile) {
        return menteeProfileRepository.save(menteeProfile);
    }

    public void deleteMenteeProfile(Long id) {
        menteeProfileRepository.deleteById(id);
    }

    public boolean existsByUserId(Long userId) {
        return menteeProfileRepository.existsByUserId(userId);
    }
}