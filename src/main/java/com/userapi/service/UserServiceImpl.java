package com.userapi.service;

import com.userapi.dto.UserDTO;
import com.userapi.exception.UserNotFoundException;
import com.userapi.model.User;
import com.userapi.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.hibernate.search.mapper.orm.Search;
import org.hibernate.search.mapper.orm.session.SearchSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DataLoaderService dataLoaderService;
    @Autowired
    private EntityManager entityManager;

    @Override
    @Transactional
    public void loadUsersFromExternalApi() {
        log.info("Loading users from external API");
        dataLoaderService.loadUsersFromExternalApi();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> searchUsersWithHibernateSearchUser(String searchTerm, Pageable pageable) {
        log.info("Searching users with term: {} using Hibernate Search", searchTerm);
        SearchSession searchSession = Search.session(entityManager);
        List<User> users = searchSession.search(User.class)
                .where(f -> f.bool()
                        .should(f.match().field("firstName").matching(searchTerm).fuzzy())
                        .should(f.match().field("lastName").matching(searchTerm).fuzzy())
                        .should(f.match().field("ssn").matching(searchTerm))
                        .should(f.wildcard().field("firstName").matching("*" + searchTerm.toLowerCase() + "*"))
                        .should(f.wildcard().field("lastName").matching("*" + searchTerm.toLowerCase() + "*"))
                )
                .sort(f -> f.field("firstName_sort").asc().then().field("lastName_sort").asc())
                .fetchHits((int) pageable.getOffset(), pageable.getPageSize());
        long total = searchSession.search(User.class)
                .where(f -> f.bool()
                        .should(f.match().field("firstName").matching(searchTerm).fuzzy())
                        .should(f.match().field("lastName").matching(searchTerm).fuzzy())
                        .should(f.match().field("ssn").matching(searchTerm))
                        .should(f.wildcard().field("firstName").matching("*" + searchTerm.toLowerCase() + "*"))
                        .should(f.wildcard().field("lastName").matching("*" + searchTerm.toLowerCase() + "*"))
                )
                .fetchTotalHitCount();
        return new PageImpl<>(users, pageable, total);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserByIdEntity(Long id) {
        log.info("Getting user by ID: {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserByEmail(String email) {
        log.info("Getting user by email: {}", email);
        return userRepository.findByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        log.info("Getting all users");
        return userRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> getUsersByRoleUser(String role, Pageable pageable) {
        log.info("Getting users by role: {}", role);
        List<User> users = userRepository.findAll().stream()
                .filter(u -> u.getRole() != null && u.getRole().equalsIgnoreCase(role))
                .toList();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), users.size());
        List<User> pageContent = users.subList(start, end);
        return new PageImpl<>(pageContent, pageable, users.size());
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getAvailableRoles() {
        log.info("Getting available roles");
        return userRepository.findDistinctRoles();
    }

	@Override
	public User getUserById(Long id) {
		return null;
	}

	@Override
	public void saveAll(List<User> users) {
		
	}

	@Override
	public Page<User> searchUsersWithHibernateSearch(String searchTerm, Pageable pageable) {
		return null;
	}

	@Override
	public Page<User> getUsersByRole(String role, Pageable pageable) {
		return null;
	}

	@Override
	public List<User> searchUsers(String search) {
		return null;
	}
}
