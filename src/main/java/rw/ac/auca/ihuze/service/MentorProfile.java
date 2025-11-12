package rw.ac.auca.ihuze.service;

import jakarta.persistence.*;
import rw.ac.auca.ihuze.model.audit.BaseEntity;
import rw.ac.auca.ihuze.model.entity.Mentorship;
import rw.ac.auca.ihuze.model.entity.User;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mentor_profiles")
public class MentorProfile extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private String company;
    private String industry;
    private String jobTitle;
    private Integer yearsOfExperience;

    @Column(name = "is_available")
    private Boolean isAvailable = true;

    @Column(name = "max_mentees")
    private Integer maxMentees = 5;

    private String linkedInUrl;
    private String portfolioUrl;

    // Changed from Set<Skill> to String for expertise areas
    @Column(name = "expertise_areas", columnDefinition = "TEXT")
    private String expertiseAreas;

    private String availability;

    @OneToMany(mappedBy = "mentor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Mentorship> mentorships = new ArrayList<>();

    // Constructors
    public MentorProfile() {}

    public MentorProfile(User user) {
        this.user = user;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public Integer getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }

    public Integer getMaxMentees() { return maxMentees; }
    public void setMaxMentees(Integer maxMentees) { this.maxMentees = maxMentees; }

    public String getLinkedInUrl() { return linkedInUrl; }
    public void setLinkedInUrl(String linkedInUrl) { this.linkedInUrl = linkedInUrl; }

    public String getPortfolioUrl() { return portfolioUrl; }
    public void setPortfolioUrl(String portfolioUrl) { this.portfolioUrl = portfolioUrl; }

    public String getExpertiseAreas() { return expertiseAreas; }
    public void setExpertiseAreas(String expertiseAreas) { this.expertiseAreas = expertiseAreas; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    public List<Mentorship> getMentorships() { return mentorships; }
    public void setMentorships(List<Mentorship> mentorships) { this.mentorships = mentorships; }
}