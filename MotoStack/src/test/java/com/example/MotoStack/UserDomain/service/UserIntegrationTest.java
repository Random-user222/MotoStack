package com.example.MotoStack.UserDomain.service;

import com.example.MotoStack.UserDomain.entity.UserEntity;
import com.example.MotoStack.UserDomain.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.catalina.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class UserIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    public void shouldCreateUser() throws Exception {
        UserEntity userEntity = new UserEntity();
        userEntity.setFirstName("Something");
        userEntity.setLastName("Whatever");
        userEntity.setEmail("something@gmail.com");
        userEntity.setPassword("something");
        userEntity.setCountry("Mars");
        userEntity.setCity("Mars");
        userEntity.setAddress(null);

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userEntity)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Something"))
                .andExpect(jsonPath("$.lastName").value("Whatever"));
    }

    @Test
    public void shouldReturnAllUsers() throws Exception {
        UserEntity userEntity = new UserEntity();

        userEntity.setFirstName("Something");
        userEntity.setLastName("Whatever");
        userEntity.setEmail("something@gmail.com");
        userEntity.setPassword("something");
        userEntity.setCountry("Mars");
        userEntity.setCity("Mars");
        userEntity.setAddress(null);

        mockMvc.perform(post("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].firstName").value("Something"));

    }
}
