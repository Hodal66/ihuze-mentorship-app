package rw.ac.auca.ihuze.repository;

import rw.ac.auca.ihuze.model.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByMentorId(Long mentorId);

    List<Review> findByMenteeId(Long menteeId);

    Optional<Review> findBySessionId(Long sessionId);

    List<Review> findByRating(Integer rating);

    Long countByMentorId(Long mentorId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.mentorId = :mentorId")
    Double findAverageRatingByMentorId(@Param("mentorId") Long mentorId);

    @Query("SELECT AVG(r.rating) FROM Review r")
    Double findOverallAverageRating();
}