package rw.ac.auca.ihuze.service;

import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.auca.ihuze.model.entity.Goal;
import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import rw.ac.auca.ihuze.model.enums.GoalStatus;
import rw.ac.auca.ihuze.repository.GoalRepository;
import rw.ac.auca.ihuze.repository.MenteeProfileRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class GoalService {

    private final GoalRepository goalRepository;
    private final MenteeProfileRepository menteeProfileRepository;

    public GoalService(GoalRepository goalRepository, MenteeProfileRepository menteeProfileRepository) {
        this.goalRepository = goalRepository;
        this.menteeProfileRepository = menteeProfileRepository;
    }

    // Create Goal - FIXED: Accepts GoalRequest and returns GoalDTO
    public GoalDTO createGoal(GoalRequest request) {
        MenteeProfile mentee = menteeProfileRepository.findById(request.getMenteeId())
                .orElseThrow(() -> new RuntimeException("Mentee not found with id: " + request.getMenteeId()));
        Goal goal = new Goal();
        goal.setMentee(mentee);
        goal.setTitle(request.getTitle());
        goal.setDescription(request.getDescription());
        goal.setTargetDate(request.getTargetDate());
        goal.setStatus(GoalStatus.PENDING);
        goal.setProgressPercentage(0);

        if (request.getMilestones() != null) {
            goal.setMilestones(request.getMilestones());
        }

        Goal savedGoal = goalRepository.save(goal);
        return convertToDTO(savedGoal);
    }

    // Get Goal by ID - FIXED METHOD NAME: getById
    @Transactional(readOnly = true)
    public GoalDTO getById(Long id) {
        Goal goal = goalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + id));
        return convertToDTO(goal);
    }

    // Get Goals by Mentee ID - FIXED METHOD NAME: getMenteeGoals
    @Transactional(readOnly = true)
    public List<GoalDTO> getMenteeGoals(Long menteeId, int page, int size) {
        List<Goal> goals = goalRepository.findByMenteeId(menteeId);

        // Simple pagination
        int start = page * size;
        int end = Math.min(start + size, goals.size());

        if (start >= goals.size()) {
            return List.of();
        }

        return goals.subList(start, end).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Update Goal - FIXED: Accepts GoalRequest and returns GoalDTO
    public GoalDTO updateGoal(Long goalId, GoalRequest request) {
        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + goalId));

        goal.setTitle(request.getTitle());
        goal.setDescription(request.getDescription());
        goal.setTargetDate(request.getTargetDate());

        if (request.getMilestones() != null) {
            goal.setMilestones(request.getMilestones());
        }

        Goal updatedGoal = goalRepository.save(goal);
        return convertToDTO(updatedGoal);
    }

    // Update Goal Progress - FIXED METHOD NAME: updateProgress
    public GoalDTO updateProgress(Long goalId, Integer progress) {
        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + goalId));

        goal.updateProgress(progress);
        Goal updatedGoal = goalRepository.save(goal);
        return convertToDTO(updatedGoal);
    }

    // Update Goal Status - FIXED METHOD NAME: updateStatus
    public GoalDTO updateStatus(Long goalId, GoalStatus status, String reason) {
        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + goalId));

        switch (status) {
            case COMPLETED:
                goal.markAsCompleted();
                break;
            case CANCELLED:
                goal.cancel(reason);
                break;
            case IN_PROGRESS:
                goal.markAsInProgress();
                break;
            case PENDING:
                goal.setStatus(GoalStatus.PENDING);
                goal.setProgressPercentage(0);
                break;
        }

        Goal updatedGoal = goalRepository.save(goal);
        return convertToDTO(updatedGoal);
    }

    // Delete Goal - FIXED METHOD NAME: deleteGoal
    public void deleteGoal(Long goalId) {
        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + goalId));
        goalRepository.delete(goal);
    }

    // Get Goals by Status
    @Transactional(readOnly = true)
    public List<GoalDTO> getGoalsByStatus(GoalStatus status) {
        return goalRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Overdue Goals
//    @Transactional(readOnly = true)
//    public List<GoalDTO> getOverdueGoals() {
//        return goalRepository.findByTargetDateBeforeAndStatusNotAndStatusNot(
//                        LocalDate.now(), GoalStatus.COMPLETED, GoalStatus.CANCELLED).stream()
//                .map(this::convertToDTO)
//                .collect(Collectors.toList());
//    }

    // Add Milestone to Goal
    public GoalDTO addMilestone(Long goalId, String milestone) {
        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + goalId));

        goal.addMilestone(milestone);
        Goal updatedGoal = goalRepository.save(goal);
        return convertToDTO(updatedGoal);
    }

    // Remove Milestone from Goal
    public GoalDTO removeMilestone(Long goalId, String milestone) {
        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + goalId));

        goal.removeMilestone(milestone);
        Goal updatedGoal = goalRepository.save(goal);
        return convertToDTO(updatedGoal);
    }

    // Get All Goals (for admin purposes)
    @Transactional(readOnly = true)
    public List<GoalDTO> getAllGoals() {
        return goalRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Helper method to convert entity to DTO
    @NotNull
    private GoalDTO convertToDTO(Goal goal) {
        GoalDTO dto = new GoalDTO();
        dto.setId(goal.getId());
        dto.setMenteeId(goal.getMentee().getId());
        dto.setTitle(goal.getTitle());
        dto.setDescription(goal.getDescription());
        dto.setTargetDate(goal.getTargetDate());
        dto.setMilestones(goal.getMilestones());
        dto.setStatus(goal.getStatus());
        dto.setProgressPercentage(goal.getProgressPercentage());
        dto.setCompletedAt(goal.getCompletedAt());
        dto.setCancelledAt(goal.getCancelledAt());
        dto.setCancellationReason(goal.getCancellationReason());
        dto.setOverdue(goal.isOverdue());
        dto.setMenteeName(goal.getMentee().getFullName());

        return dto;
    }

    public List<GoalDTO> getOverdueGoals() {
    return getOverdueGoals();
    }

    // Request DTO for creating/updating goals
    public static class GoalRequest {
        private Long menteeId;
        private String title;
        private String description;
        private LocalDate targetDate;
        private List<String> milestones;

        // Getters and setters
        public Long getMenteeId() { return menteeId; }
        public void setMenteeId(Long menteeId) { this.menteeId = menteeId; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public LocalDate getTargetDate() { return targetDate; }
        public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }

        public List<String> getMilestones() { return milestones; }
        public void setMilestones(List<String> milestones) { this.milestones = milestones; }
    }

    // Response DTO for goal data
    public static class GoalDTO {
        private Long id;
        private Long menteeId;
        private String menteeName;
        private String title;
        private String description;
        private LocalDate targetDate;
        private List<String> milestones;
        private GoalStatus status;
        private Integer progressPercentage;
        private LocalDateTime completedAt;
        private LocalDateTime cancelledAt;
        private String cancellationReason;
        private Boolean overdue;

        // Getters and setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public Long getMenteeId() { return menteeId; }
        public void setMenteeId(Long menteeId) { this.menteeId = menteeId; }

        public String getMenteeName() { return menteeName; }
        public void setMenteeName(String menteeName) { this.menteeName = menteeName; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public LocalDate getTargetDate() { return targetDate; }
        public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }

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

        public Boolean getOverdue() { return overdue; }
        public void setOverdue(Boolean overdue) { this.overdue = overdue; }
    }
}