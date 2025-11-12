package rw.ac.auca.ihuze.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.service.MentorProfileService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mentors")
@CrossOrigin(origins = "*")
public class MentorProfileController {

    @Autowired
    private MentorProfileService mentorProfileService;

    // CREATE mentor profile
    @PostMapping
    public ResponseEntity<?> createMentorProfile(@RequestBody MentorProfile request) {
        try {
            MentorProfile response = mentorProfileService.createMentorProfile(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET mentor profile by ID
    @GetMapping("/{mentorId}")
    public ResponseEntity<MentorProfile> getMentorProfileById(@PathVariable Long mentorId) {
        try {
            Optional<MentorProfile> response = mentorProfileService.getMentorProfileById(mentorId);
            return response.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET mentor profile by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<MentorProfile> getMentorProfileByUserId(@PathVariable Long userId) {
        try {
            Optional<MentorProfile> response = mentorProfileService.getMentorProfileByUserId(userId);
            return response.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET all mentor profiles
    @GetMapping
    public ResponseEntity<List<MentorProfile>> getAllMentorProfiles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MentorProfile> mentorPage = mentorProfileService.getAllMentorProfiles(pageable);
        return ResponseEntity.ok(mentorPage.getContent());
    }

    // GET available mentors
    @GetMapping("/available")
    public ResponseEntity<List<MentorProfile>> getAvailableMentors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MentorProfile> availableMentors = mentorProfileService.getAvailableMentors(pageable);
        return ResponseEntity.ok(availableMentors.getContent());
    }

    // GET mentors by industry
    @GetMapping("/industry/{industry}")
    public ResponseEntity<List<MentorProfile>> getMentorsByIndustry(@PathVariable String industry) {
        List<MentorProfile> responses = mentorProfileService.getMentorsByIndustry(industry);
        return ResponseEntity.ok(responses);
    }

    // GET mentors by skill/expertise
    @GetMapping("/skill/{skill}")
    public ResponseEntity<List<MentorProfile>> getMentorsBySkill(@PathVariable String skill) {
        List<MentorProfile> responses = mentorProfileService.getMentorsBySkill(skill);
        return ResponseEntity.ok(responses);
    }

    // UPDATE mentor profile
    @PutMapping("/{mentorId}")
    public ResponseEntity<?> updateMentorProfile(@PathVariable Long mentorId, @RequestBody MentorProfile request) {
        try {
            MentorProfile response = mentorProfileService.updateMentorProfile(mentorId, request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // TOGGLE availability
    @PutMapping("/{mentorId}/availability")
    public ResponseEntity<?> toggleAvailability(@PathVariable Long mentorId, @RequestParam Boolean isAvailable) {
        try {
            MentorProfile response = mentorProfileService.toggleAvailability(mentorId, isAvailable);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UPDATE mentor skills
    @PutMapping("/{mentorId}/skills")
    public ResponseEntity<?> updateMentorSkills(@PathVariable Long mentorId, @RequestBody MentorProfile request) {
        try {
            MentorProfile response = mentorProfileService.updateMentorSkills(mentorId, request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET mentor statistics
    @GetMapping("/statistics")
    public ResponseEntity<Long> getMentorStatistics() {
        Long statistics = mentorProfileService.getMentorStatistics();
        return ResponseEntity.ok(statistics);
    }

    // DELETE mentor profile
    @DeleteMapping("/{mentorId}")
    public ResponseEntity<?> deleteMentorProfile(@PathVariable Long mentorId) {
        try {
            mentorProfileService.deleteMentorProfile(mentorId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}