package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "mentee_profiles")
public class MenteeProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String careerInterest;
    private String currentLevel;
    private String availability;

    @ElementCollection
    @CollectionTable(name = "mentee_skills", joinColumns = @JoinColumn(name = "mentee_id"))
    @Column(name = "skill")
    private Set<String> skills = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "mentee_learning_goals", joinColumns = @JoinColumn(name = "mentee_id"))
    @Column(name = "goal")
    private Set<String> learningGoals = new HashSet<>();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getCareerInterest() { return careerInterest; }
    public void setCareerInterest(String careerInterest) { this.careerInterest = careerInterest; }

    public String getCurrentLevel() { return currentLevel; }
    public void setCurrentLevel(String currentLevel) { this.currentLevel = currentLevel; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    public Set<String> getSkills() { return skills; }
    public void setSkills(Set<String> skills) { this.skills = skills; }

    public Set<String> getLearningGoals() { return learningGoals; }
    public void setLearningGoals(Set<String> learningGoals) { this.learningGoals = learningGoals; }

    // Add this method to fix the getFullName() error
    public String getFullName() {
        if (user != null) {
            return user.getFirstName() + " " + user.getLastName();
        }
        return "Unknown";
    }
}