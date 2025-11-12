package rw.ac.auca.ihuze.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.auca.ihuze.model.entity.MentorshipRequest;
import rw.ac.auca.ihuze.model.enums.RequestStatus;
import rw.ac.auca.ihuze.service.MentorshipRequestService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mentorship-requests")
@CrossOrigin(origins = "*")
public class MentorshipRequestController {

    @Autowired
    private MentorshipRequestService mentorshipRequestService;

    // CREATE mentorship request
    @PostMapping
    public ResponseEntity<?> createMentorshipRequest(@RequestBody CreateRequestRequest request) {
        try {
            MentorshipRequest mentorshipRequest = mentorshipRequestService.createRequest(
                    request.getMenteeId(), request.getMentorId(), request.getMessage()
            );
            return ResponseEntity.ok(mentorshipRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET all mentorship requests
    @GetMapping
    public ResponseEntity<Page<MentorshipRequest>> getAllMentorshipRequests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MentorshipRequest> requests = mentorshipRequestService.getAllRequests(pageable);
        return ResponseEntity.ok(requests);
    }

    // GET mentorship request by ID
    @GetMapping("/{id}")
    public ResponseEntity<MentorshipRequest> getMentorshipRequestById(@PathVariable Long id) {
        Optional<MentorshipRequest> request = mentorshipRequestService.getRequestById(id);
        return request.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET requests by mentor ID
    @GetMapping("/mentor/{mentorId}")
    public ResponseEntity<List<MentorshipRequest>> getRequestsByMentorId(@PathVariable Long mentorId) {
        List<MentorshipRequest> requests = mentorshipRequestService.getRequestsByMentorId(mentorId);
        return ResponseEntity.ok(requests);
    }

    // GET requests by mentee ID
    @GetMapping("/mentee/{menteeId}")
    public ResponseEntity<List<MentorshipRequest>> getRequestsByMenteeId(@PathVariable Long menteeId) {
        List<MentorshipRequest> requests = mentorshipRequestService.getRequestsByMenteeId(menteeId);
        return ResponseEntity.ok(requests);
    }

    // GET requests by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<MentorshipRequest>> getRequestsByStatus(@PathVariable RequestStatus status) {
        List<MentorshipRequest> requests = mentorshipRequestService.getRequestsByStatus(status);
        return ResponseEntity.ok(requests);
    }

    // RESPOND to mentorship request
    @PutMapping("/{id}/respond")
    public ResponseEntity<?> respondToRequest(
            @PathVariable Long id,
            @RequestBody RespondToRequestRequest request) {
        try {
            MentorshipRequest updatedRequest = mentorshipRequestService.respondToRequest(
                    id, request.getStatus(), request.getResponseMessage()
            );
            return ResponseEntity.ok(updatedRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UPDATE mentorship request
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMentorshipRequest(
            @PathVariable Long id,
            @RequestBody MentorshipRequest requestDetails) {
        try {
            MentorshipRequest updatedRequest = mentorshipRequestService.updateRequest(id, requestDetails);
            return ResponseEntity.ok(updatedRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE mentorship request
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMentorshipRequest(@PathVariable Long id) {
        try {
            mentorshipRequestService.deleteRequest(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET request statistics
    @GetMapping("/statistics")
    public ResponseEntity<RequestStatistics> getRequestStatistics(@RequestParam(required = false) Long mentorId) {
        long totalRequests = mentorshipRequestService.getTotalRequests();
        long pendingRequests = mentorId != null ?
                mentorshipRequestService.getPendingRequestsCount(mentorId) :
                mentorshipRequestService.getRequestsCountByStatus(RequestStatus.PENDING);
        long acceptedRequests = mentorshipRequestService.getRequestsCountByStatus(RequestStatus.ACCEPTED);
        long rejectedRequests = mentorshipRequestService.getRequestsCountByStatus(RequestStatus.REJECTED);

        RequestStatistics stats = new RequestStatistics(
                totalRequests, pendingRequests, acceptedRequests, rejectedRequests
        );
        return ResponseEntity.ok(stats);
    }

    // DTOs
    public static class CreateRequestRequest {
        private Long menteeId;
        private Long mentorId;
        private String message;

        // Getters and setters
        public Long getMenteeId() { return menteeId; }
        public void setMenteeId(Long menteeId) { this.menteeId = menteeId; }
        public Long getMentorId() { return mentorId; }
        public void setMentorId(Long mentorId) { this.mentorId = mentorId; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    public static class RespondToRequestRequest {
        private RequestStatus status;
        private String responseMessage;

        // Getters and setters
        public RequestStatus getStatus() { return status; }
        public void setStatus(RequestStatus status) { this.status = status; }
        public String getResponseMessage() { return responseMessage; }
        public void setResponseMessage(String responseMessage) { this.responseMessage = responseMessage; }
    }

    public static class RequestStatistics {
        private long totalRequests;
        private long pendingRequests;
        private long acceptedRequests;
        private long rejectedRequests;

        public RequestStatistics(long totalRequests, long pendingRequests, long acceptedRequests, long rejectedRequests) {
            this.totalRequests = totalRequests;
            this.pendingRequests = pendingRequests;
            this.acceptedRequests = acceptedRequests;
            this.rejectedRequests = rejectedRequests;
        }

        // Getters and setters
        public long getTotalRequests() { return totalRequests; }
        public void setTotalRequests(long totalRequests) { this.totalRequests = totalRequests; }
        public long getPendingRequests() { return pendingRequests; }
        public void setPendingRequests(long pendingRequests) { this.pendingRequests = pendingRequests; }
        public long getAcceptedRequests() { return acceptedRequests; }
        public void setAcceptedRequests(long acceptedRequests) { this.acceptedRequests = acceptedRequests; }
        public long getRejectedRequests() { return rejectedRequests; }
        public void setRejectedRequests(long rejectedRequests) { this.rejectedRequests = rejectedRequests; }
    }
}