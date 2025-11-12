package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import rw.ac.auca.ihuze.model.audit.BaseEntity;
import rw.ac.auca.ihuze.model.enums.GoalStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "goals")
public class Goal extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mentee_id", nullable = false)
    private MenteeProfile mentee;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDate targetDate;

    @ElementCollection
    @CollectionTable(name = "goal_milestones", joinColumns = @JoinColumn(name = "goal_id"))
    @Column(name = "milestone")
    private List<String> milestones = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoalStatus status = GoalStatus.PENDING;

    private Integer progressPercentage = 0;

    private LocalDateTime completedAt;

    private LocalDateTime cancelledAt;

    private String cancellationReason;

    // ---------------- Constructors ----------------
    public Goal() {}

    public Goal(MenteeProfile mentee, String title, String description, LocalDate targetDate) {
        this.mentee = mentee;
        this.title = title;
        this.description = description;
        this.targetDate = targetDate;
        this.status = GoalStatus.PENDING;
        this.progressPercentage = 0;
    }

    // ---------------- Helper Methods ----------------
    public boolean isCompleted() {
        return status == GoalStatus.COMPLETED;
    }

    public boolean isCancelled() {
        return status == GoalStatus.CANCELLED;
    }

    public boolean isInProgress() {
        return status == GoalStatus.IN_PROGRESS;
    }

    public boolean isPending() {
        return status == GoalStatus.PENDING;
    }

    public void markAsCompleted() {
        this.status = GoalStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();
        this.progressPercentage = 100;
    }

    public void markAsInProgress() {
        if (this.status == GoalStatus.PENDING) {
            this.status = GoalStatus.IN_PROGRESS;
            this.progressPercentage = Math.max(1, this.progressPercentage);
        }
    }

    public void cancel(String reason) {
        this.status = GoalStatus.CANCELLED;
        this.cancellationReason = reason;
        this.cancelledAt = LocalDateTime.now();
    }

    public void updateProgress(Integer progress) {
        if (progress < 0 || progress > 100) {
            throw new IllegalArgumentException("Progress must be between 0 and 100");
        }
        this.progressPercentage = progress;

        if (progress == 100) {
            this.status = GoalStatus.COMPLETED;
            this.completedAt = LocalDateTime.now();
        } else if (progress > 0) {
            this.status = GoalStatus.IN_PROGRESS;
        } else {
            this.status = GoalStatus.PENDING;
        }
    }

    public void addMilestone(String milestone) {
        if (this.milestones == null) {
            this.milestones = new ArrayList<>();
        }
        this.milestones.add(milestone);
    }

    public void removeMilestone(String milestone) {
        if (this.milestones != null) {
            this.milestones.remove(milestone);
        }
    }

    public boolean isOverdue() {
        return targetDate != null &&
                targetDate.isBefore(LocalDate.now()) &&
                !isCompleted() &&
                !isCancelled();
    }

    // ---------------- Getters & Setters ----------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public MenteeProfile getMentee() { return mentee; }
    public void setMentee(MenteeProfile mentee) { this.mentee = mentee; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }

    // FIXED: Return type changed from String to List<String>
    public List<String> getMilestones() { return milestones; }
    public void setMilestones(List<String> milestones) { this.milestones = milestones; }

    public GoalStatus getStatus() { return status; }
    public void setStatus(GoalStatus status) { this.status = status; }

    public Integer getProgressPercentage() { return progressPercentage; }
    public void setProgressPercentage(Integer progressPercentage) { this.progressPercentage = progressPercentage; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public LocalDateTime getCancelledAt() { return cancelledAt; }
    public void setCancelledAt(LocalDateTime cancelledAt) { this.cancelledAt = cancelledAt; }

    public String getCancellationReason() { return cancellationReason; }
    public void setCancellationReason(String cancellationReason) { this.cancellationReason = cancellationReason; }

    // ---------------- Equals & HashCode ----------------
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Goal)) return false;
        Goal goal = (Goal) o;
        return Objects.equals(id, goal.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // ---------------- toString ----------------
    @Override
    public String toString() {
        return "Goal{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", status=" + status +
                ", progressPercentage=" + progressPercentage +
                ", targetDate=" + targetDate +
                '}';
    }
}