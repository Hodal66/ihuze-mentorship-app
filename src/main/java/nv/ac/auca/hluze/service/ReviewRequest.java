// ReviewRequest.java
package nv.ac.auca.hluze.service;

import java.time.LocalDateTime;

public class ReviewRequest {
    private Long sessionId;
    private Long mentorId;
    private Long menteeId;
    private Integer rating;
    private String comment;

    // Constructors
    public ReviewRequest() {}

    public ReviewRequest(Long sessionId, Long mentorId, Long menteeId, Integer rating, String comment) {
        this.sessionId = sessionId;
        this.mentorId = mentorId;
        this.menteeId = menteeId;
        this.rating = rating;
        this.comment = comment;
    }

    // Getters and Setters
    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }

    public Long getMentorId() { return mentorId; }
    public void setMentorId(Long mentorId) { this.mentorId = mentorId; }

    public Long getMenteeId() { return menteeId; }
    public void setMenteeId(Long menteeId) { this.menteeId = menteeId; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}