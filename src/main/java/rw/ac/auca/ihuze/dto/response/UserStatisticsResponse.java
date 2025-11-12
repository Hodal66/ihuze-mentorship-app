package rw.ac.auca.ihuze.dto.response;

public class UserStatisticsResponse {
    private long totalUsers;
    private long adminCount;
    private long mentorCount;
    private long menteeCount;

    public long getTotalUsers() { return totalUsers; }
    public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }

    public long getAdminCount() { return adminCount; }
    public void setAdminCount(long adminCount) { this.adminCount = adminCount; }

    public long getMentorCount() { return mentorCount; }
    public void setMentorCount(long mentorCount) { this.mentorCount = mentorCount; }

    public long getMenteeCount() { return menteeCount; }
    public void setMenteeCount(long menteeCount) { this.menteeCount = menteeCount; }
}