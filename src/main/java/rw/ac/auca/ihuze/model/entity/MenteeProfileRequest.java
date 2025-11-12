package rw.ac.auca.ihuze.model.entity;

public class MenteeProfileRequest {
    private Long userId;
    private String careerInterest;
    private String currentPosition;
    private String skills;
    private String learningGoals;
    private String bio;

    // Constructors
    public MenteeProfileRequest() {}

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getCareerInterest() { return careerInterest; }
    public void setCareerInterest(String careerInterest) { this.careerInterest = careerInterest; }

    public String getCurrentPosition() { return currentPosition; }
    public void setCurrentPosition(String currentPosition) { this.currentPosition = currentPosition; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getLearningGoals() { return learningGoals; }
    public void setLearningGoals(String learningGoals) { this.learningGoals = learningGoals; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
}