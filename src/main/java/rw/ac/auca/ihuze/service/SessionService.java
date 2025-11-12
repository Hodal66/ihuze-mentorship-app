package rw.ac.auca.ihuze.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.auca.ihuze.dto.request.SessionRequest;
import rw.ac.auca.ihuze.model.entity.MenteeProfile;
import rw.ac.auca.ihuze.model.entity.MentorProfile;
import rw.ac.auca.ihuze.model.entity.Session;
import rw.ac.auca.ihuze.model.enums.SessionStatus;
import rw.ac.auca.ihuze.repository.*;
import rw.ac.auca.ihuze.dto.response.SessionResponse;

@Service
@Transactional
public class SessionService {

    private final SessionRepository sessionRepository;
    private final MentorProfileRepository mentorProfileRepository;
    private final MenteeProfileRepository menteeProfileRepository;

    public SessionService(SessionRepository sessionRepository,
                          MentorProfileRepository mentorProfileRepository,
                          MenteeProfileRepository menteeProfileRepository) {
        this.sessionRepository = sessionRepository;
        this.mentorProfileRepository = mentorProfileRepository;
        this.menteeProfileRepository = menteeProfileRepository;
    }

    public SessionResponse createSession(SessionRequest request) {
        // Validate mentor and mentee exist
        MentorProfile mentor = mentorProfileRepository.findById(request.getMentorId())
                .orElseThrow(() -> new RuntimeException("Mentor not found with id: " + request.getMentorId()));

        MenteeProfile mentee = menteeProfileRepository.findById(request.getMenteeId())
                .orElseThrow(() -> new RuntimeException("Mentee not found with id: " + request.getMenteeId()));

        // Check for scheduling conflicts
        if (sessionRepository.existsByMentorIdAndScheduledStartBetween(
                request.getMentorId(), request.getScheduledStart(), request.getScheduledEnd())) {
            throw new RuntimeException("Mentor has a conflicting session at this time");
        }

        if (sessionRepository.existsByMenteeIdAndScheduledStartBetween(
                request.getMenteeId(), request.getScheduledStart(), request.getScheduledEnd())) {
            throw new RuntimeException("Mentee has a conflicting session at this time");
        }

        // Create session
        Session session = new Session();
        session.setMentor(mentor);
        session.setMentee(mentee);
        session.setTitle(request.getTitle());
        session.setAgenda(request.getAgenda());
        session.setScheduledStart(request.getScheduledStart());
        session.setScheduledEnd(request.getScheduledEnd());
        session.setLocation(request.getLocation());
        session.setMeetingLink(request.getMeetingLink());
        session.setStatus(SessionStatus.SCHEDULED);

        Session savedSession = sessionRepository.save(session);
        return convertToResponse(savedSession);
    }

    // ... (keep all other methods as they were)

    private SessionResponse convertToResponse(Session session) {
        SessionResponse response = new SessionResponse();
        response.setId(session.getId());
        response.setTitle(session.getTitle());
        response.setAgenda(session.getAgenda());
        response.setScheduledStart(session.getScheduledStart());
        response.setScheduledEnd(session.getScheduledEnd());
        response.setLocation(session.getLocation());
        response.setMeetingLink(session.getMeetingLink());
        response.setStatus(session.getStatus());
        response.setCreatedAt(session.getCreatedAt());
        response.setUpdatedAt(session.getUpdatedAt());

        if (session.getMentor() != null) {
            response.setMentorId(session.getMentor().getId());
            if (session.getMentor().getUser() != null) {
                response.setMentorName(session.getMentor().getUser().getFirstName() + " " + session.getMentor().getUser().getLastName());
            }
        }

        if (session.getMentee() != null) {
            response.setMenteeId(session.getMentee().getId());
            if (session.getMentee().getUser() != null) {
                response.setMenteeName(session.getMentee().getUser().getFirstName() + " " + session.getMentee().getUser().getLastName());
            }
        }

        return response;
    }
}