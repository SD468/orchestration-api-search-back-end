package com.userapi.service;

import com.userapi.dto.UserDTO;
import com.userapi.model.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    Optional<User> getUserByEmail(String email);
    void saveAll(List<User> users);
    Page<User> searchUsersWithHibernateSearch(String searchTerm, Pageable pageable);
    Page<User> getUsersByRole(String role, Pageable pageable);
    List<String> getAvailableRoles();
    Page<User> searchUsersWithHibernateSearchUser(String searchTerm, Pageable pageable);
    User getUserByIdEntity(Long id);
    Page<User> getUsersByRoleUser(String role, Pageable pageable);
    void loadUsersFromExternalApi();
    List<User> searchUsers(String search);
}
