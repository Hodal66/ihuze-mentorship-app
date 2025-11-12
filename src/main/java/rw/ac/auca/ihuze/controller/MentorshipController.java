package rw.ac.auca.ihuze.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.auca.ihuze.model.entity.Mentorship;
import rw.ac.auca.ihuze.model.enums.MentorshipStatus;
import rw.ac.auca.ihuze.service.MentorshipService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mentorships")
@CrossOrigin(origins = "*")
public class MentorshipController {

    @Autowired
    private MentorshipService mentorshipService;

    // CREATE mentorship
    @PostMapping
    public ResponseEntity<?> createMentorship(@RequestBody CreateMentorshipRequest request) {
        try {
            Mentorship mentorship = mentorshipService.createMentorship(request.getMentorId(), request.getMenteeId());
            return ResponseEntity.ok(mentorship);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET all mentorships
    @GetMapping
    public ResponseEntity<Page<Mentorship>> getAllMentorships(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Mentorship> mentorships = mentorshipService.getAllMentorships(pageable);
        return ResponseEntity.ok(mentorships);
    }

    // GET mentorship by ID
    @GetMapping("/{id}")
    public ResponseEntity<Mentorship> getMentorshipById(@PathVariable Long id) {
        Optional<Mentorship> mentorship = mentorshipService.getMentorshipById(id);
        return mentorship.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET mentorships by mentor ID
    @GetMapping("/mentor/{mentorId}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByMentorId(@PathVariable Long mentorId) {
        List<Mentorship> mentorships = mentorshipService.getMentorshipsByMentorId(mentorId);
        return ResponseEntity.ok(mentorships);
    }

    // GET mentorships by mentee ID
    @GetMapping("/mentee/{menteeId}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByMenteeId(@PathVariable Long menteeId) {
        List<Mentorship> mentorships = mentorshipService.getMentorshipsByMenteeId(menteeId);
        return ResponseEntity.ok(mentorships);
    }

    // GET mentorships by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByStatus(@PathVariable MentorshipStatus status) {
        List<Mentorship> mentorships = mentorshipService.getMentorshipsByStatus(status);
        return ResponseEntity.ok(mentorships);
    }

    // GET active mentorship between mentor and mentee
    @GetMapping("/active")
    public ResponseEntity<Mentorship> getActiveMentorship(
            @RequestParam Long mentorId,
            @RequestParam Long menteeId) {
        Optional<Mentorship> mentorship = mentorshipService.getActiveMentorship(mentorId, menteeId);
        return mentorship.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // END mentorship
    @PutMapping("/{id}/end")
    public ResponseEntity<?> endMentorship(@PathVariable Long id) {
        try {
            Mentorship mentorship = mentorshipService.endMentorship(id);
            return ResponseEntity.ok(mentorship);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // CANCEL mentorship
    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelMentorship(@PathVariable Long id) {
        try {
            Mentorship mentorship = mentorshipService.cancelMentorship(id);
            return ResponseEntity.ok(mentorship);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE mentorship
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMentorship(@PathVariable Long id) {
        try {
            mentorshipService.deleteMentorship(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET mentorship statistics
    @GetMapping("/statistics")
    public ResponseEntity<MentorshipStatistics> getMentorshipStatistics() {
        long totalMentorships = mentorshipService.getTotalMentorships();
        long activeMentorships = mentorshipService.getActiveMentorshipsCount();
        long completedMentorships = mentorshipService.getMentorshipsCountByStatus(MentorshipStatus.COMPLETED);
        long cancelledMentorships = mentorshipService.getMentorshipsCountByStatus(MentorshipStatus.CANCELLED);

        MentorshipStatistics stats = new MentorshipStatistics(
                totalMentorships, activeMentorships, completedMentorships, cancelledMentorships
        );
        return ResponseEntity.ok(stats);
    }

    // DTOs
    public static class CreateMentorshipRequest {
        private Long mentorId;
        private Long menteeId;

        // Getters and setters
        public Long getMentorId() { return mentorId; }
        public void setMentorId(Long mentorId) { this.mentorId = mentorId; }
        public Long getMenteeId() { return menteeId; }
        public void setMenteeId(Long menteeId) { this.menteeId = menteeId; }
    }

    public static class MentorshipStatistics {
        private long totalMentorships;
        private long activeMentorships;
        private long completedMentorships;
        private long cancelledMentorships;

        public MentorshipStatistics(long totalMentorships, long activeMentorships, long completedMentorships, long cancelledMentorships) {
            this.totalMentorships = totalMentorships;
            this.activeMentorships = activeMentorships;
            this.completedMentorships = completedMentorships;
            this.cancelledMentorships = cancelledMentorships;
        }

        // Getters and setters
        public long getTotalMentorships() { return totalMentorships; }
        public void setTotalMentorships(long totalMentorships) { this.totalMentorships = totalMentorships; }
        public long getActiveMentorships() { return activeMentorships; }
        public void setActiveMentorships(long activeMentorships) { this.activeMentorships = activeMentorships; }
        public long getCompletedMentorships() { return completedMentorships; }
        public void setCompletedMentorships(long completedMentorships) { this.completedMentorships = completedMentorships; }
        public long getCancelledMentorships() { return cancelledMentorships; }
        public void setCancelledMentorships(long cancelledMentorships) { this.cancelledMentorships = cancelledMentorships; }
    }
}