package rw.ac.auca.ihuze.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import rw.ac.auca.ihuze.model.entity.User;
import rw.ac.auca.ihuze.model.enums.Role;

import java.util.List;
import java.util.Optional;

public interface UserService {
    // CRUD Operations
    User createUser(User user);
    Optional<User> getUserById(Long id);
    List<User> getAllUsers();
    Page<User> getAllUsers(Pageable pageable);
    User updateUser(Long id, User userDetails);
    void deleteUser(Long id);

    // Business Logic Methods
    Optional<User> getUserByEmail(String email);
    boolean userExistsByEmail(String email);
    List<User> getUsersByRole(Role role);
    List<User> getUsersByProvinceCode(String provinceCode);
    List<User> getUsersByProvinceName(String provinceName);
    List<User> searchUsers(String keyword);

    // Statistics
    long getTotalUsers();
    long getActiveUsersCount();
    long getUsersCountByRole(Role role);
    long getVerifiedUsersCount();

    // User Management
    User deactivateUser(Long id);
    User activateUser(Long id);
    User updateUserRole(Long id, Role role);
}