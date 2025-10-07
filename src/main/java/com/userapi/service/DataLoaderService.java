package com.userapi.service;

import com.userapi.dto.DummyJsonResponse;
import com.userapi.dto.DummyJsonUser;
import com.userapi.exception.ExternalApiException;
import com.userapi.model.*;
import com.userapi.repository.UserRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DataLoaderService {
    private static final Logger log = LoggerFactory.getLogger(DataLoaderService.class);
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private UserRepository userRepository;
    @Value("${external.api.dummyjson.base-url}")
    private String baseUrl;
    @Value("${external.api.dummyjson.users-endpoint}")
    private String usersEndpoint;
    @CircuitBreaker(name = "external-api", fallbackMethod = "fallbackLoadUsers")
    public void loadUsersFromExternalApi() {
        try {
            String url = baseUrl + usersEndpoint + "?limit=0";
            DummyJsonResponse response = restTemplate.getForObject(url, DummyJsonResponse.class);
            System.out.println(response);
            if (response == null || response.getUsers() == null) {
                throw new ExternalApiException("Empty response from external API");
            }
            List<DummyJsonUser> dummyUsers = response.getUsers();
            List<User> userEntities = dummyUsers.stream()
                    .map(this::mapDummyJsonUserToUser)
                    .collect(Collectors.toList());
            userRepository.deleteAll();
            userRepository.saveAll(userEntities);
            log.info("Successfully loaded and saved {} users", userEntities.size());
        } catch (RestClientException e) {
            log.error("Error occurred while fetching users from external API", e);
            throw new ExternalApiException("Error occurred while fetching users from external API", e);
        }
    }
    public void fallbackLoadUsers(Exception e) {
        log.warn("Fallback method called due to: {}", e.getMessage());
    }
    private User mapDummyJsonUserToUser(DummyJsonUser dummy) {
        User user = new User();
        user.setId(dummy.getId());
        user.setFirstName(dummy.getFirstName());
        user.setFirstNameSort(dummy.getFirstName() != null ? dummy.getFirstName().toLowerCase() : null);
        user.setLastName(dummy.getLastName());
        user.setLastNameSort(dummy.getLastName() != null ? dummy.getLastName().toLowerCase() : null);
        user.setMaidenName(dummy.getMaidenName());
        user.setAge(dummy.getAge());
        user.setGender(dummy.getGender());
        user.setEmail(dummy.getEmail());
        user.setPhone(dummy.getPhone());
        user.setUsername(dummy.getUsername());
        user.setPassword(dummy.getPassword());
        user.setBirthDate(dummy.getBirthDate());
        user.setImage(dummy.getImage());
        user.setBloodGroup(dummy.getBloodGroup());
        user.setHeight(dummy.getHeight());
        user.setWeight(dummy.getWeight());
        user.setEyeColor(dummy.getEyeColor());
        user.setSsn(dummy.getSsn());
        user.setIp(dummy.getIp());
        user.setMacAddress(dummy.getMacAddress());
        user.setUniversity(dummy.getUniversity());
        user.setEin(dummy.getEin());
        user.setUserAgent(dummy.getUserAgent());
        user.setRole(dummy.getRole());
        user.setAddress(dummy.getAddress());
        user.setHair(dummy.getHair());
        user.setBank(dummy.getBank());
        user.setCompany(dummy.getCompany());
        user.setCrypto(dummy.getCrypto());
        return user;
    }
}
