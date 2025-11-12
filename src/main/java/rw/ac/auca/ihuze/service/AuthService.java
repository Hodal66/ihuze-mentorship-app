package rw.ac.auca.ihuze.service;

import rw.ac.auca.ihuze.model.entity.User;

import java.util.Optional;

public interface AuthService {
    User registerUser(User user);
    Optional<User> loginUser(String email, String password);
    void verifyEmail(String email);
    boolean resetPassword(String email, String newPassword);
    boolean changePassword(Long userId, String currentPassword, String newPassword);
}