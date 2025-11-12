package rw.ac.auca.ihuze.dto.response;

public class MentorStatisticsResponse {
    private long totalMentors;
    private long availableMentors;
    private long mentorsWithSkills;

    public MentorStatisticsResponse() {}
    public MentorStatisticsResponse(long totalMentors, long availableMentors, long mentorsWithSkills) {
        this.totalMentors = totalMentors;
        this.availableMentors = availableMentors;
        this.mentorsWithSkills = mentorsWithSkills;
    }

    public long getTotalMentors() { return totalMentors; }
    public void setTotalMentors(long totalMentors) { this.totalMentors = totalMentors; }

    public long getAvailableMentors() { return availableMentors; }
    public void setAvailableMentors(long availableMentors) { this.availableMentors = availableMentors; }

    public long getMentorsWithSkills() { return mentorsWithSkills; }
    public void setMentorsWithSkills(long mentorsWithSkills) { this.mentorsWithSkills = mentorsWithSkills; }
}