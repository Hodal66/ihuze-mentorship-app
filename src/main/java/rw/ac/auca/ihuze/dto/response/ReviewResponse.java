package rw.ac.auca.ihuze.dto.response;

import java.time.LocalDateTime;

public class ReviewResponse {
    private Long id;
    private Long sessionId;
    private Long mentorId;
    private Long menteeId;
    private String mentorName;
    private String menteeName;
    private Integer rating;
    private String comment;
    private Boolean isAnonymous;
    private LocalDateTime createdAt;

    // Constructors
    public ReviewResponse() {}

    public ReviewResponse(Long id, Long sessionId, Long mentorId, Long menteeId, Integer rating,
                          String comment, Boolean isAnonymous, LocalDateTime createdAt) {
        this.id = id;
        this.sessionId = sessionId;
        this.mentorId = mentorId;
        this.menteeId = menteeId;
        this.rating = rating;
        this.comment = comment;
        this.isAnonymous = isAnonymous;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }

    public Long getMentorId() { return mentorId; }
    public void setMentorId(Long mentorId) { this.mentorId = mentorId; }

    public Long getMenteeId() { return menteeId; }
    public void setMenteeId(Long menteeId) { this.menteeId = menteeId; }

    public String getMentorName() { return mentorName; }
    public void setMentorName(String mentorName) { this.mentorName = mentorName; }

    public String getMenteeName() { return menteeName; }
    public void setMenteeName(String menteeName) { this.menteeName = menteeName; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public Boolean getIsAnonymous() { return isAnonymous; }
    public void setIsAnonymous(Boolean isAnonymous) { this.isAnonymous = isAnonymous; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}