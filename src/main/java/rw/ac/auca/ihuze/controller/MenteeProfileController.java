package rw.ac.auca.ihuze.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import rw.ac.auca.ihuze.service.MenteeProfileService;
import rw.ac.auca.ihuze.service.MentorProfileService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mentees")
@CrossOrigin(origins = "*")
public class MenteeProfileController {

    @Autowired
    private MenteeProfileService menteeProfileService;

    // CREATE mentee profile
    @PostMapping
    public ResponseEntity<?> createMenteeProfile(@RequestBody MenteeProfile request) {
        try {
            MenteeProfile response = menteeProfileService.saveMenteeProfile(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET mentee profile by ID
    @GetMapping("/{menteeId}")
    public ResponseEntity<MenteeProfile> getMenteeProfileById(@PathVariable Long menteeId) {
        try {
            Optional<MenteeProfile> response = menteeProfileService.getMenteeProfileById(menteeId);
            return response.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET mentee profile by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<MenteeProfile> getMenteeProfileByUserId(@PathVariable Long userId) {
        try {
            Optional<MenteeProfile> response = menteeProfileService.getMenteeProfileByUserId(userId);
            return response.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET all mentee profiles
    @GetMapping
    public ResponseEntity<List<MenteeProfile>> getAllMenteeProfiles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MenteeProfile> menteePage = menteeProfileService.getAllMenteeProfiles(pageable);
        return ResponseEntity.ok(menteePage.getContent());
    }

    // UPDATE mentee profile
    @PutMapping("/{menteeId}")
    public ResponseEntity<?> updateMenteeProfile(@PathVariable Long menteeId, @RequestBody MenteeProfile request) {
        try {
            Optional<MenteeProfile> existingMentee = menteeProfileService.getMenteeProfileById(menteeId);
            if (existingMentee.isPresent()) {
                MenteeProfile menteeToUpdate = existingMentee.get();
                // Update fields
                if (request.getCareerInterest() != null) menteeToUpdate.setCareerInterest(request.getCareerInterest());
                if (request.getCurrentLevel() != null) menteeToUpdate.setCurrentLevel(request.getCurrentLevel());
                if (request.getAvailability() != null) menteeToUpdate.setAvailability(request.getAvailability());
                if (request.getSkills() != null) menteeToUpdate.setSkills(request.getSkills());
                if (request.getLearningGoals() != null) menteeToUpdate.setLearningGoals(request.getLearningGoals());

                MenteeProfile response = menteeProfileService.saveMenteeProfile(menteeToUpdate);
                return ResponseEntity.ok(response);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UPDATE mentee skills
    @PutMapping("/{menteeId}/skills")
    public ResponseEntity<?> updateMenteeSkills(@PathVariable Long menteeId, @RequestBody MenteeProfile request) {
        try {
            Optional<MenteeProfile> existingMentee = menteeProfileService.getMenteeProfileById(menteeId);
            if (existingMentee.isPresent()) {
                MenteeProfile menteeToUpdate = existingMentee.get();
                if (request.getSkills() != null) {
                    menteeToUpdate.setSkills(request.getSkills());
                }
                MenteeProfile response = menteeProfileService.saveMenteeProfile(menteeToUpdate);
                return ResponseEntity.ok(response);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UPDATE mentee learning goals
    @PutMapping("/{menteeId}/goals")
    public ResponseEntity<?> updateMenteeLearningGoals(@PathVariable Long menteeId, @RequestBody MenteeProfile request) {
        try {
            Optional<MenteeProfile> existingMentee = menteeProfileService.getMenteeProfileById(menteeId);
            if (existingMentee.isPresent()) {
                MenteeProfile menteeToUpdate = existingMentee.get();
                if (request.getLearningGoals() != null) {
                    menteeToUpdate.setLearningGoals(request.getLearningGoals());
                }
                MenteeProfile response = menteeProfileService.saveMenteeProfile(menteeToUpdate);
                return ResponseEntity.ok(response);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE mentee profile
    @DeleteMapping("/{menteeId}")
    public ResponseEntity<?> deleteMenteeProfile(@PathVariable Long menteeId) {
        try {
            menteeProfileService.deleteMenteeProfile(menteeId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // CHECK if mentee profile exists for user
    @GetMapping("/user/{userId}/exists")
    public ResponseEntity<Boolean> checkMenteeProfileExists(@PathVariable Long userId) {
        boolean exists = menteeProfileService.existsByUserId(userId);
        return ResponseEntity.ok(exists);
    }
}