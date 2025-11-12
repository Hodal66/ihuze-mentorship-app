package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import rw.ac.auca.ihuze.model.audit.BaseEntity;
import java.util.Objects;

@Entity
@Table(name = "reviews")
public class Review extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private Session session;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mentor_id", nullable = false)
    private MentorProfile mentor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mentee_id", nullable = false)
    private MenteeProfile mentee;

    @Column(nullable = false)
    private Integer rating;

    @Column(columnDefinition = "TEXT")
    private String comment;

    private Boolean isAnonymous = false;

    // ---------------- Constructors ----------------
    public Review() {}

    private Review(Builder builder) {
        this.session = builder.session;
        this.mentor = builder.mentor;
        this.mentee = builder.mentee;
        this.rating = builder.rating;
        this.comment = builder.comment;
        this.isAnonymous = builder.isAnonymous;
    }

    // ---------------- Builder ----------------
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Session session;
        private MentorProfile mentor;
        private MenteeProfile mentee;
        private Integer rating;
        private String comment;
        private Boolean isAnonymous = false;

        public Builder session(Session session) {
            this.session = session;
            return this;
        }

        public Builder mentor(MentorProfile mentor) {
            this.mentor = mentor;
            return this;
        }

        public Builder mentee(MenteeProfile mentee) {
            this.mentee = mentee;
            return this;
        }

        public Builder rating(Integer rating) {
            this.rating = rating;
            return this;
        }

        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        public Builder isAnonymous(Boolean isAnonymous) {
            this.isAnonymous = isAnonymous;
            return this;
        }

        public Review build() {
            return new Review(this);
        }
    }

    // ---------------- Getters & Setters ----------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Session getSession() { return session; }
    public void setSession(Session session) { this.session = session; }

    public MentorProfile getMentor() { return mentor; }
    public void setMentor(MentorProfile mentor) { this.mentor = mentor; }

    public MenteeProfile getMentee() { return mentee; }
    public void setMentee(MenteeProfile mentee) { this.mentee = mentee; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public Boolean getIsAnonymous() { return isAnonymous; }
    public void setIsAnonymous(Boolean isAnonymous) { this.isAnonymous = isAnonymous; }

    // ---------------- Equals & HashCode ----------------
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Review)) return false;
        Review review = (Review) o;
        return Objects.equals(id, review.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
