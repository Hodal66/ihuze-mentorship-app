package rw.ac.auca.ihuze.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.auca.ihuze.model.entity.*;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.repository.*;
import rw.ac.auca.ihuze.dto.request.ReviewRequest;
import rw.ac.auca.ihuze.dto.response.ReviewResponse;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final SessionRepository sessionRepository;
    private final MentorProfileRepository mentorProfileRepository;
    private final MenteeProfileRepository menteeProfileRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         SessionRepository sessionRepository,
                         MentorProfileRepository mentorProfileRepository,
                         MenteeProfileRepository menteeProfileRepository) {
        this.reviewRepository = reviewRepository;
        this.sessionRepository = sessionRepository;
        this.mentorProfileRepository = mentorProfileRepository;
        this.menteeProfileRepository = menteeProfileRepository;
    }

    public ReviewResponse createReview(ReviewRequest request) {
        Session session = sessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("Session not found with id: " + request.getSessionId()));
        MentorProfile mentor = mentorProfileRepository.findById(request.getMentorId())
                .orElseThrow();
        MenteeProfile mentee = menteeProfileRepository.findById(request.getMenteeId())
                .orElseThrow(() -> new RuntimeException("Mentee not found with id: " + request.getMenteeId()));

        Review review = Review.builder()
                .session(session)
                .mentor(mentor)
                .mentee(mentee)
                .rating(request.getRating())
                .comment(request.getComment())
                .isAnonymous(request.getIsAnonymous())
                .build();

        Review savedReview = reviewRepository.save(review);
        return convertToResponse(savedReview);
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> getAllReviews() {
        List<Review> reviews = reviewRepository.findAll();
        return reviews.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ReviewResponse getReviewById(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        return convertToResponse(review);
    }

    // FIXED METHOD NAME: getReviewsByMentorId (was getReviewByMentorId)
    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsByMentorId(Long mentorId) {
        List<Review> reviews = reviewRepository.findByMentorId(mentorId);
        return reviews.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // FIXED METHOD NAME: getReviewsByMenteeId (was getReviewByMenteeId)
    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsByMenteeId(Long menteeId) {
        List<Review> reviews = reviewRepository.findByMenteeId(menteeId);
        return reviews.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // FIXED METHOD NAME: getReviewsBySessionId (was getReviewBySessionId)
    @Transactional(readOnly = true)
    public ReviewResponse getReviewsBySessionId(Long sessionId) {
        Review review = reviewRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new RuntimeException("Review not found for session id: " + sessionId));
        return convertToResponse(review);
    }

    // FIXED METHOD NAME: getReviewsByRating (was getReviewByRating)
    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsByRating(Integer rating) {
        List<Review> reviews = reviewRepository.findByRating(rating);
        return reviews.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public ReviewResponse updateReview(Long id, ReviewRequest request) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));

        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setIsAnonymous(request.getIsAnonymous());

        if (request.getSessionId() != null) {
            Session session = sessionRepository.findById(request.getSessionId())
                    .orElseThrow(() -> new RuntimeException("Session not found with id: " + request.getSessionId()));
            review.setSession(session);
        }

        Review updatedReview = reviewRepository.save(review);
        return convertToResponse(updatedReview);
    }

    public void deleteReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        reviewRepository.delete(review);
    }

    @Transactional(readOnly = true)
    public Double getAverageRatingByMentorId(Long mentorId) {
        return reviewRepository.findAverageRatingByMentorId(mentorId);
    }

    @Transactional(readOnly = true)
    public Long getReviewsCountByMentorId(Long mentorId) {
        return reviewRepository.countByMentorId(mentorId);
    }

    @Transactional(readOnly = true)
    public Long getTotalReviews() {
        return reviewRepository.count();
    }

    @Transactional(readOnly = true)
    public Double getOverallAverageRating() {
        return reviewRepository.findOverallAverageRating();
    }

    private ReviewResponse convertToResponse(Review review) {
        ReviewResponse response = new ReviewResponse();
        response.setId(review.getId());
        response.setRating(review.getRating());
        response.setComment(review.getComment());
        response.setIsAnonymous(review.getIsAnonymous());
        response.setCreatedAt(review.getCreatedAt());

        if (review.getSession() != null) {
            response.setSessionId(review.getSession().getId());
        }
        if (review.getMentor() != null && review.getMentor().getUser() != null) {
            response.setMentorId(review.getMentor().getId());
            response.setMentorName(review.getMentor().getUser().getFullName());
        }
        if (review.getMentee() != null && review.getMentee().getUser() != null) {
            response.setMenteeId(review.getMentee().getId());
            response.setMenteeName(review.getMentee().getUser().getFullName());
        }

        return response;
    }
}