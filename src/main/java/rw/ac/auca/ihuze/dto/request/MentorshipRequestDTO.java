package rw.ac.auca.ihuze.dto.request;

public class MentorshipRequestDTO {
    private Long menteeId;
    private Long mentorId;
    private String message;

    // Getters and Setters
    public Long getMenteeId() { return menteeId; }
    public void setMenteeId(Long menteeId) { this.menteeId = menteeId; }

    public Long getMentorId() { return mentorId; }
    public void setMentorId(Long mentorId) { this.mentorId = mentorId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}