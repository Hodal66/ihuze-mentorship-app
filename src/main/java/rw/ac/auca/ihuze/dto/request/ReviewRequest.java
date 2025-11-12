package rw.ac.auca.ihuze.dto.request;

public class ReviewRequest {
    private Long sessionId;
    private Long mentorId;
    private Long menteeId;
    private Integer rating;
    private String comment;
    private Boolean isAnonymous = false;

    // Constructors
    public ReviewRequest() {}

    public ReviewRequest(Long sessionId, Long mentorId, Long menteeId, Integer rating, String comment, Boolean isAnonymous) {
        this.sessionId = sessionId;
        this.mentorId = mentorId;
        this.menteeId = menteeId;
        this.rating = rating;
        this.comment = comment;
        this.isAnonymous = isAnonymous;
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

    public Boolean getIsAnonymous() { return isAnonymous; }
    public void setIsAnonymous(Boolean isAnonymous) { this.isAnonymous = isAnonymous; }
}