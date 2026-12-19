package com.its.userservice.service;

import com.its.userservice.dto.*;
import com.its.userservice.entity.User;
import com.its.userservice.exception.*;
import com.its.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business logic for user management: sign up, login, fetching users.
 */
@Service
public class UserServiceImpl implements UserService {

    // Spring injects the repository object for us (Dependency Injection)
    @Autowired
    private UserRepository userRepository;

    /**
     * Sign up: block duplicate email -> convert DTO to entity -> save -> build response.
     */
    @Override
    public SignupResponse signup(SignupRequest request) {

        // 1. Email must be unique
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered: " + request.getEmail());
        }

        // 2. Copy data from request DTO into a new entity
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // plain text (hashing skipped - assumption)
        user.setProfile(request.getProfile());
        user.setRole(request.getRole());

        // 3. Save to DB - MySQL generates the userId
        User saved = userRepository.save(user);

        // 4. Build the response as per requirement: message + login link
        SignupResponse response = new SignupResponse();
        response.setMessage("Your account is created successfully");
        response.setLoginUrl("/api/users/login");
        response.setUser(mapToResponse(saved));
        return response;
    }

    /**
     * Login: find user by email, then compare password.
     * Same error message for wrong email OR wrong password (security best practice).
     */
    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        // Role is included in the response, so a UI could open the right dashboard
        return mapToResponse(user);
    }

    /**
     * Returns all users (without passwords).
     */
    @Override
    public List<LoginResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)   // convert each User -> LoginResponse
                .toList();
    }

    /**
     * Returns one user by ID, or throws 404 if not found.
     */
    @Override
    public LoginResponse getUserById(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        return mapToResponse(user);
    }

    /**
     * Helper: converts entity -> response DTO (leaves out the password).
     * Kept in one place so every method returns users the same way.
     */
    private LoginResponse mapToResponse(User user) {
        LoginResponse response = new LoginResponse();
        response.setUserId(user.getUserId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setProfile(user.getProfile());
        response.setRole(user.getRole());
        return response;
    }
}

@Override
    public List<ProjectDTO> getProjectsByUser(Integer userId) {

        // 1. Check the user exists in our own database
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User not found with id: " + userId);
        }

        // 2. Build the URL using the Eureka name, not localhost:8082
        String url = "http://PROJECT-SERVICE/api/projects/owner/" + userId;

        try {
            // 3. Call Project Service; JSON array is converted into ProjectDTO[]
            ProjectDTO[] projects = restTemplate.getForObject(url, ProjectDTO[].class);

            // 4. Convert the array into a List and return
            return Arrays.asList(projects);

        } catch (RestClientException | IllegalStateException e) {
            // Project Service is down or not registered in Eureka
            throw new ServiceUnavailableException("Project Service is not available. Please try again later.");
        }
    }


@Override
    public List<IssueDTO> getIssuesByUser(Integer userId) {

        // 1. Check the user exists in our own database
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User not found with id: " + userId);
        }

        try {
            // 2. Just call the method - Feign makes the HTTP call to Issue Service
            return issueClient.getIssuesByAssignee(userId);

        } catch (FeignException e) {
            // Issue Service is down, not registered, or returned an error
            throw new ServiceUnavailableException("Issue Service is not available. Please try again later.");
        }
    }