package rw.ac.auca.ihuze.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.auca.ihuze.model.enums.GoalStatus;
import rw.ac.auca.ihuze.service.GoalService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    private final GoalService goalService;

    public GoalController(GoalService goalService) {
        this.goalService = goalService;
    }

    @PostMapping
    public ResponseEntity<GoalService.GoalDTO> createGoal(@Valid @RequestBody GoalService.GoalRequest request) {
        GoalService.GoalDTO goal = goalService.createGoal(request);
        return ResponseEntity.ok(goal);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GoalService.GoalDTO> getGoal(@PathVariable Long id) {
        GoalService.GoalDTO goal = goalService.getById(id);
        return ResponseEntity.ok(goal);
    }

    @GetMapping("/mentee/{menteeId}")
    public ResponseEntity<List<GoalService.GoalDTO>> getMenteeGoals(
            @PathVariable Long menteeId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<GoalService.GoalDTO> goals = goalService.getMenteeGoals(menteeId, page, size);
        return ResponseEntity.ok(goals);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GoalService.GoalDTO> updateGoal(
            @PathVariable Long id,
            @Valid @RequestBody GoalService.GoalRequest request) {
        GoalService.GoalDTO goal = goalService.updateGoal(id, request);
        return ResponseEntity.ok(goal);
    }

    @PatchMapping("/{id}/progress")
    public ResponseEntity<GoalService.GoalDTO> updateProgress(
            @PathVariable Long id,
            @RequestParam Integer progress) {
        GoalService.GoalDTO goal = goalService.updateProgress(id, progress);
        return ResponseEntity.ok(goal);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<GoalService.GoalDTO> updateStatus(
            @PathVariable Long id,
            @RequestParam GoalStatus status,
            @RequestParam(required = false) String reason) {
        GoalService.GoalDTO goal = goalService.updateStatus(id, status, reason);
        return ResponseEntity.ok(goal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable Long id) {
        goalService.deleteGoal(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<GoalService.GoalDTO>> getGoalsByStatus(@PathVariable GoalStatus status) {
        List<GoalService.GoalDTO> goals = goalService.getGoalsByStatus(status);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<GoalService.GoalDTO>> getOverdueGoals() {
        List<GoalService.GoalDTO> goals = goalService.getOverdueGoals();
        return ResponseEntity.ok(goals);
    }

    @PostMapping("/{id}/milestones")
    public ResponseEntity<GoalService.GoalDTO> addMilestone(
            @PathVariable Long id,
            @RequestParam String milestone) {
        GoalService.GoalDTO goal = goalService.addMilestone(id, milestone);
        return ResponseEntity.ok(goal);
    }

    @DeleteMapping("/{id}/milestones")
    public ResponseEntity<GoalService.GoalDTO> removeMilestone(
            @PathVariable Long id,
            @RequestParam String milestone) {
        GoalService.GoalDTO goal = goalService.removeMilestone(id, milestone);
        return ResponseEntity.ok(goal);
    }
}