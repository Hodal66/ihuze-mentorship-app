package rw.ac.auca.ihuze.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.auca.ihuze.service.ReviewService;
import rw.ac.auca.ihuze.dto.request.ReviewRequest;
import rw.ac.auca.ihuze.dto.response.ReviewResponse;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    // FIXED: Add constructor to inject ReviewService
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> createReview(@RequestBody ReviewRequest request) {
        ReviewResponse response = reviewService.createReview(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ReviewResponse>> getAllReviews() {
        List<ReviewResponse> reviews = reviewService.getAllReviews();
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponse> getReviewById(@PathVariable Long id) {
        ReviewResponse review = reviewService.getReviewById(id);
        return ResponseEntity.ok(review);
    }

    // FIXED METHOD NAME: getReviewsByMentorId
    @GetMapping("/mentor/{mentorId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByMentorId(@PathVariable Long mentorId) {
        List<ReviewResponse> reviews = reviewService.getReviewsByMentorId(mentorId);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/mentee/{menteeId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByMenteeId(@PathVariable Long menteeId) {
        List<ReviewResponse> reviews = reviewService.getReviewsByMenteeId(menteeId);
        return ResponseEntity.ok(reviews);
    }

    // FIXED METHOD NAME: getReviewsBySessionId
    @GetMapping("/session/{sessionId}")
    public ResponseEntity<ReviewResponse> getReviewsBySessionId(@PathVariable Long sessionId) {
        ReviewResponse review = reviewService.getReviewsBySessionId(sessionId);
        return ResponseEntity.ok(review);
    }

    // FIXED METHOD NAME: getReviewsByRating
    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByRating(@PathVariable Integer rating) {
        List<ReviewResponse> reviews = reviewService.getReviewsByRating(rating);
        return ResponseEntity.ok(reviews);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponse> updateReview(@PathVariable Long id, @RequestBody ReviewRequest request) {
        ReviewResponse response = reviewService.updateReview(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/mentor/{mentorId}/average-rating")
    public ResponseEntity<Double> getAverageRatingByMentorId(@PathVariable Long mentorId) {
        Double averageRating = reviewService.getAverageRatingByMentorId(mentorId);
        return ResponseEntity.ok(averageRating);
    }

    @GetMapping("/mentor/{mentorId}/count")
    public ResponseEntity<Long> getReviewsCountByMentorId(@PathVariable Long mentorId) {
        Long count = reviewService.getReviewsCountByMentorId(mentorId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/statistics/total")
    public ResponseEntity<Long> getTotalReviews() {
        Long total = reviewService.getTotalReviews();
        return ResponseEntity.ok(total);
    }

    @GetMapping("/statistics/average-rating")
    public ResponseEntity<Double> getOverallAverageRating() {
        Double average = reviewService.getOverallAverageRating();
        return ResponseEntity.ok(average);
    }

    // FIXED: Add the ReviewStatistics inner class with proper implementation
    public static class ReviewStatistics {
        private long totalReviews;
        private double averageRating;

        // Constructor
        public ReviewStatistics(long totalReviews, double averageRating) {
            this.totalReviews = totalReviews;
            this.averageRating = averageRating;
        }

        // Getters and setters
        public long getTotalReviews() {
            return totalReviews;
        }

        public void setTotalReviews(long totalReviews) {
            this.totalReviews = totalReviews;
        }

        public double getAverageRating() {
            return averageRating;
        }

        public void setAverageRating(double averageRating) {
            this.averageRating = averageRating;
        }
    }

    // Optional: Add an endpoint that uses ReviewStatistics
    @GetMapping("/statistics/summary")
    public ResponseEntity<ReviewStatistics> getReviewStatistics() {
        Long totalReviews = reviewService.getTotalReviews();
        Double averageRating = reviewService.getOverallAverageRating();

        ReviewStatistics statistics = new ReviewStatistics(
                totalReviews != null ? totalReviews : 0L,
                averageRating != null ? averageRating : 0.0
        );

        return ResponseEntity.ok(statistics);
    }
}