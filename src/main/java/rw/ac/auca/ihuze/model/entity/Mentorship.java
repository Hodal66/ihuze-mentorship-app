package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import rw.ac.auca.ihuze.model.audit.BaseEntity;
import rw.ac.auca.ihuze.model.enums.MentorshipStatus;

import java.time.LocalDateTime;

@Entity
@Table(name = "mentorships")
public class Mentorship extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mentor_id", nullable = false)
    private MentorProfile mentor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mentee_id", nullable = false)
    private MenteeProfile mentee;

    @Column(name = "started_at", nullable = false)
    private LocalDateTime startedAt;

    @Column(name = "ended_at")
    private LocalDateTime endedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MentorshipStatus status = MentorshipStatus.ACTIVE;

    // Constructors
    public Mentorship() {}

    public Mentorship(MentorProfile mentor, MenteeProfile mentee) {
        this.mentor = mentor;
        this.mentee = mentee;
        this.startedAt = LocalDateTime.now();
        this.status = MentorshipStatus.ACTIVE;
    }

    // Helper methods
    public boolean isActive() {
        return status == MentorshipStatus.ACTIVE;
    }

    public void endMentorship() {
        this.endedAt = LocalDateTime.now();
        this.status = MentorshipStatus.COMPLETED;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MentorProfile getMentor() {
        return mentor;
    }

    public void setMentor(MentorProfile mentor) {
        this.mentor = mentor;
    }

    public MenteeProfile getMentee() {
        return mentee;
    }

    public void setMentee(MenteeProfile mentee) {
        this.mentee = mentee;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }

    public MentorshipStatus getStatus() {
        return status;
    }

    public void setStatus(MentorshipStatus status) {
        this.status = status;
    }
}