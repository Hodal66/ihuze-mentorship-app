package rw.ac.auca.ihuze.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.model.entity.MentorshipRequest;
import rw.ac.auca.ihuze.model.enums.RequestStatus;
import rw.ac.auca.ihuze.repository.MenteeProfileRepository;
import rw.ac.auca.ihuze.repository.MentorProfileRepository;
import rw.ac.auca.ihuze.repository.MentorshipRequestRepository;
import rw.ac.auca.ihuze.service.MentorshipRequestService;
import rw.ac.auca.ihuze.service.MentorshipService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MentorshipRequestServiceImpl implements MentorshipRequestService {

    @Autowired
    private MentorshipRequestRepository requestRepository;

    @Autowired
    private MentorProfileRepository mentorProfileRepository;

    @Autowired
    private MenteeProfileRepository menteeProfileRepository;

    @Autowired
    private MentorshipService mentorshipService;

    @Override
    public MentorshipRequest createRequest(Long menteeId, Long mentorId, String message) {
        // Check if mentor exists
        MentorProfile mentor = mentorProfileRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("Mentor not found with id: " + mentorId));

        // Check if mentee exists
        MenteeProfile mentee = menteeProfileRepository.findById(menteeId)
                .orElseThrow(() -> new RuntimeException("Mentee not found with id: " + menteeId));

        // Check if pending request already exists
        if (requestRepository.existsByMenteeIdAndMentorIdAndStatus(menteeId, mentorId, RequestStatus.PENDING)) {
            throw new RuntimeException("Pending request already exists");
        }

        // Check if active mentorship already exists
        if (mentorshipService.isMentorshipActive(mentorId, menteeId)) {
            throw new RuntimeException("Active mentorship already exists");
        }

        // Create new request
        MentorshipRequest request = new MentorshipRequest();
        request.setMentee(mentee);
        request.setMentor(mentor);
        request.setMessage(message);
        request.setStatus(RequestStatus.PENDING);
        request.setCreatedAt(LocalDateTime.now());

        return requestRepository.save(request);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MentorshipRequest> getRequestById(Long id) {
        return requestRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorshipRequest> getAllRequests() { // FIXED: Changed from protected to public
        return requestRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MentorshipRequest> getAllRequests(Pageable pageable) {
        return requestRepository.findAllByOrderByCreatedAtDesc(pageable);
    }

    @Override
    public MentorshipRequest updateRequest(Long id, MentorshipRequest requestDetails) {
        MentorshipRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));

        // Update fields
        if (requestDetails.getMessage() != null) {
            request.setMessage(requestDetails.getMessage());
        }
        if (requestDetails.getStatus() != null) {
            request.setStatus(requestDetails.getStatus());
        }

        return requestRepository.save(request);
    }

    @Override
    public void deleteRequest(Long id) {
        MentorshipRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));
        requestRepository.delete(request);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorshipRequest> getRequestsByMentorId(Long mentorId) {
        return requestRepository.findByMentorId(mentorId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorshipRequest> getRequestsByMenteeId(Long menteeId) {
        return requestRepository.findByMenteeId(menteeId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MentorshipRequest> getRequestsByStatus(RequestStatus status) {
        return requestRepository.findByStatus(status);
    }

    @Override
    public MentorshipRequest respondToRequest(Long requestId, RequestStatus status, String responseMessage) {
        MentorshipRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + requestId));

        // Update request status and response
        request.setStatus(status);
        request.setResponseMessage(responseMessage);
        request.setRespondedAt(LocalDateTime.now());

        // If accepted, create mentorship
        if (status == RequestStatus.ACCEPTED) {
            mentorshipService.createMentorship(
                    request.getMentor().getId(),
                    request.getMentee().getId()
            );
        }

        return requestRepository.save(request);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean requestExists(Long menteeId, Long mentorId, RequestStatus status) {
        return requestRepository.existsByMenteeIdAndMentorIdAndStatus(menteeId, mentorId, status);
    }

    @Override
    @Transactional(readOnly = true)
    public long getPendingRequestsCount(Long mentorId) {
        return requestRepository.countByMentorIdAndStatus(mentorId, RequestStatus.PENDING);
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalRequests() {
        return requestRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long getRequestsCountByStatus(RequestStatus status) {
        return requestRepository.findByStatus(status).size();
    }
}