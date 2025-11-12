package rw.ac.auca.ihuze.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

public class GoalRequest {

    @NotNull(message = "Mentee ID is required")
    private Long menteeId;

    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 200)
    private String title;

    private String description;
    private LocalDate targetDate;
    private List<String> milestones;

    // ✅ No-args constructor
    public GoalRequest() {
    }

    // ✅ All-args constructor
    public GoalRequest(Long menteeId, String title, String description, LocalDate targetDate, List<String> milestones) {
        this.menteeId = menteeId;
        this.title = title;
        this.description = description;
        this.targetDate = targetDate;
        this.milestones = milestones;
    }

    // ✅ Getters and Setters
    public Long getMenteeId() {
        return menteeId;
    }

    public void setMenteeId(Long menteeId) {
        this.menteeId = menteeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }

    public List<String> getMilestones() {
        return milestones;
    }

    public void setMilestones(List<String> milestones) {
        this.milestones = milestones;
    }

    @Override
    public String toString() {
        return "GoalRequest{" +
                "menteeId=" + menteeId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", targetDate=" + targetDate +
                ", milestones='" + milestones + '\'' +
                '}';
    }
}
