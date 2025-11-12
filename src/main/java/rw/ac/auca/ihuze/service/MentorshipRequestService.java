package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import rw.ac.auca.ihuze.model.entity.MentorshipRequest;
import rw.ac.auca.ihuze.model.enums.RequestStatus;

import java.util.List;
import java.util.Optional;

public interface MentorshipRequestService {
    // CRUD Operations
    MentorshipRequest createRequest(Long menteeId, Long mentorId, String message);
    Optional<MentorshipRequest> getRequestById(Long id);
    List<MentorshipRequest> getAllRequests(); // Must be public
    Page<MentorshipRequest> getAllRequests(Pageable pageable);
    MentorshipRequest updateRequest(Long id, MentorshipRequest requestDetails);
    void deleteRequest(Long id);

    // Business Logic Methods
    List<MentorshipRequest> getRequestsByMentorId(Long mentorId);
    List<MentorshipRequest> getRequestsByMenteeId(Long menteeId);
    List<MentorshipRequest> getRequestsByStatus(RequestStatus status);
    MentorshipRequest respondToRequest(Long requestId, RequestStatus status, String responseMessage);

    // Validation
    boolean requestExists(Long menteeId, Long mentorId, RequestStatus status);

    // Statistics
    long getPendingRequestsCount(Long mentorId);
    long getTotalRequests();
    long getRequestsCountByStatus(RequestStatus status);
}