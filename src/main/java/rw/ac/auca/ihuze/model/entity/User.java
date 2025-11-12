package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import rw.ac.auca.ihuze.model.audit.BaseEntity;
import rw.ac.auca.ihuze.model.enums.Role;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "is_email_verified")
    private Boolean isEmailVerified = false;

    @Enumerated(EnumType.STRING)
    private Role role;

    // ONE-TO-ONE Relationship: User ↔ UserProfile
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private UserProfile userProfile;

    // ONE-TO-ONE Relationship: User ↔ MentorProfile
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private MentorProfile mentorProfile;

    // ONE-TO-ONE Relationship: User ↔ MenteeProfile
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private MenteeProfile menteeProfile;

    // MANY-TO-ONE Relationship: User ↔ Village (Location)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "village_id")
    private Village village;

    // MANY-TO-MANY Relationship: User ↔ Skill
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_skills",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skill> skills = new HashSet<>();

    // Constructors
    public User() {
        super();
    }

    public User(String firstName, String lastName, String email, String password, Role role) {
        this();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Helper method to get full name - USED in responses and UI
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Helper methods to check user type - USED in business logic
    public boolean isMentor() {
        return mentorProfile != null || role == Role.MENTOR;
    }

    public boolean isMentee() {
        return menteeProfile != null || role == Role.MENTEE;
    }

    public boolean isAdmin() {
        return role == Role.ADMIN;
    }

    // Helper methods - USED in profile management
    public boolean hasMentorProfile() {
        return mentorProfile != null;
    }

    public boolean hasMenteeProfile() {
        return menteeProfile != null;
    }

    public boolean hasUserProfile() {
        return userProfile != null;
    }

    // Helper method to update last login - USED in authentication
    public void updateLastLogin() {
        this.lastLogin = LocalDateTime.now();
    }

    // Helper method to deactivate user - USED in user management
    public void deactivate() {
        this.isActive = false;
        if (this.mentorProfile != null) {
            this.mentorProfile.setIsAvailable(false);
        }
    }

    // Helper method to activate user - USED in user management
    public void activate() {
        this.isActive = true;
        if (this.mentorProfile != null) {
            this.mentorProfile.setIsAvailable(true);
        }
    }

    // Helper method to verify email - USED in email verification
    public void verifyEmail() {
        this.isEmailVerified = true;
    }

    // Helper method to add skill - USED in skill management
    public void addSkill(Skill skill) {
        this.skills.add(skill);
    }

    // Helper method to remove skill - USED in skill management
    public void removeSkill(Skill skill) {
        this.skills.remove(skill);
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public Boolean getIsEmailVerified() { return isEmailVerified; }
    public void setIsEmailVerified(Boolean isEmailVerified) { this.isEmailVerified = isEmailVerified; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public UserProfile getUserProfile() { return userProfile; }
    public void setUserProfile(UserProfile userProfile) { this.userProfile = userProfile; }

    public MentorProfile getMentorProfile() { return mentorProfile; }
    public void setMentorProfile(MentorProfile mentorProfile) { this.mentorProfile = mentorProfile; }

    public MenteeProfile getMenteeProfile() { return menteeProfile; }
    public void setMenteeProfile(MenteeProfile menteeProfile) { this.menteeProfile = menteeProfile; }

    public Village getVillage() { return village; }
    public void setVillage(Village village) { this.village = village; }

    public Set<Skill> getSkills() { return skills; }
    public void setSkills(Set<Skill> skills) { this.skills = skills; }

    // toString method for debugging - USED in logging
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", isActive=" + isActive +
                '}';
    }
}