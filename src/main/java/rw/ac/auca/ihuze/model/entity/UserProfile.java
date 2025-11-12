package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import rw.ac.auca.ihuze.model.audit.BaseEntity;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_profiles")
public class UserProfile extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private String company;
    private String jobTitle;
    private Integer yearsOfExperience;
    private String education;
    private String certifications;

    @Column(name = "date_of_birth")
    private LocalDateTime dateOfBirth;

    private String gender;
    private String nationality;

    // ONE-TO-ONE Relationship (inverse side)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Constructors
    public UserProfile() {}

    public UserProfile(User user) {
        this.user = user;
    }

    // Helper methods
    public String getFullBio() {
        return "Position: " + (jobTitle != null ? jobTitle : "Not specified") +
                "\nCompany: " + (company != null ? company : "Not specified") +
                "\nExperience: " + (yearsOfExperience != null ? yearsOfExperience + " years" : "Not specified") +
                "\nBio: " + (bio != null ? bio : "No bio provided");
    }

    public boolean hasExperience() {
        return yearsOfExperience != null && yearsOfExperience > 0;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public Integer getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getCertifications() { return certifications; }
    public void setCertifications(String certifications) { this.certifications = certifications; }

    public LocalDateTime getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDateTime dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}