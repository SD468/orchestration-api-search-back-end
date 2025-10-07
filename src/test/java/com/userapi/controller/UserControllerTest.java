package com.userapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.userapi.dto.UserDTO;
import com.userapi.model.User;
import com.userapi.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private User testUser;
    private List<User> testUsers;
    
    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setFirstName("John");
        testUser.setLastName("Doe");
        testUser.setEmail("john.doe@example.com");
        testUser.setAge(30);
        testUser.setRole("user");
        
        testUsers = Arrays.asList(testUser);
    }
    
    @Test
    void searchUsers_ShouldReturnUsers_WhenValidQuery() throws Exception {
        Page<User> userPage = new PageImpl<>(testUsers);
        when(userService.searchUsersWithHibernateSearch(anyString(), any(Pageable.class)))
                .thenReturn(userPage);
        
        mockMvc.perform(get("/api/v1/users/search")
                .param("query", "John")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].firstName").value("John"))
                .andExpect(jsonPath("$.content[0].lastName").value("Doe"))
                .andExpect(jsonPath("$.totalElements").value(1));
    }
    
    @Test
    void getUserById_ShouldReturnUser_WhenUserExists() throws Exception {
        when(userService.getUserById(1L)).thenReturn(testUser);
        
        mockMvc.perform(get("/api/v1/users/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"))
                .andExpect(jsonPath("$.email").value("john.doe@example.com"));
    }
    
    @Test
    void getAllUsers_ShouldReturnPagedUsers() throws Exception {
        Page<User> userPage = new PageImpl<>(testUsers);
        when(userService.getAllUsers()).thenReturn((List<User>) userPage);
        
        mockMvc.perform(get("/api/v1/users")
                .param("page", "0")
                .param("size", "10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.number").value(0))
                .andExpect(jsonPath("$.size").value(1));
    }
    
    @Test
    void getAvailableRoles_ShouldReturnRolesList() throws Exception {
        List<String> roles = Arrays.asList("admin", "moderator", "user");
        when(userService.getAvailableRoles()).thenReturn(roles);
        
        mockMvc.perform(get("/api/v1/users/roles")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0]").value("admin"))
                .andExpect(jsonPath("$[1]").value("moderator"))
                .andExpect(jsonPath("$[2]").value("user"));
    }
}
