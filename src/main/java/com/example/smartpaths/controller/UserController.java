package com.example.smartpaths.controller;

import com.example.smartpaths.dto.UpdateDomainRequest;
import com.example.smartpaths.dto.UpdateProgressRequest;
import com.example.smartpaths.dto.UpdateProfileRequest;
import com.example.smartpaths.dto.UserProfileResponse;
import com.example.smartpaths.entity.User;
import com.example.smartpaths.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getProfile(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.getUserByEmail(userDetails.getUsername());
        return ResponseEntity.ok(mapToUserProfileResponse(user));
    }

    @PutMapping("/profile")
    public ResponseEntity<UserProfileResponse> updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UpdateProfileRequest request
    ) {
        User updatedUser = userService.updateProfile(
                userDetails.getUsername(),
                request.firstName(),
                request.lastName()
        );
        return ResponseEntity.ok(mapToUserProfileResponse(updatedUser));
    }

    @PatchMapping("/progress")
    public ResponseEntity<UserProfileResponse> updateProgress(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UpdateProgressRequest request
    ) {
        User updatedUser = userService.updateProgress(
                userDetails.getUsername(),
                request.progressPercentage()
        );
        return ResponseEntity.ok(mapToUserProfileResponse(updatedUser));
    }

    @PatchMapping("/domain")
    public ResponseEntity<UserProfileResponse> updateDomain(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UpdateDomainRequest request
    ) {
        User updatedUser = userService.updateDomain(
                userDetails.getUsername(),
                request.currentDomain()
        );
        return ResponseEntity.ok(mapToUserProfileResponse(updatedUser));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getUserStats(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.getUserByEmail(userDetails.getUsername());

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalProgress", user.getProgressPercentage());
        stats.put("currentDomain", user.getCurrentDomain());
//        stats.put("memberSince", user.getCreatedAt());
//        stats.put("lastActive", user.getUpdatedAt());

        // Calculate domain completion (you can enhance this logic)
        int remainingProgress = 100 - user.getProgressPercentage();
        stats.put("remainingProgress", remainingProgress);

        // Milestone achievements
        stats.put("achievements", calculateAchievements(user.getProgressPercentage()));

        return ResponseEntity.ok(stats);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.getUserByEmail(userDetails.getUsername());

        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("user", mapToUserProfileResponse(user));
        dashboard.put("recommendedNextSteps", getRecommendedNextSteps(user));
        dashboard.put("quickActions", getQuickActions());

        return ResponseEntity.ok(dashboard);
    }

    private UserProfileResponse mapToUserProfileResponse(User user) {
        return new UserProfileResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole().name(),
                user.getCurrentDomain(),
                user.getProgressPercentage(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    private String[] getRecommendedNextSteps(User user) {
        if (user.getProgressPercentage() == null || user.getProgressPercentage() < 20) {
            return new String[]{
                    "Complete your career assessment",
                    "Explore top career paths in " + (user.getCurrentDomain() != null ? user.getCurrentDomain() : "your domain"),
                    "Set your first learning goal"
            };
        } else if (user.getProgressPercentage() < 60) {
            return new String[]{
                    "Take advanced courses in " + (user.getCurrentDomain() != null ? user.getCurrentDomain() : "your field"),
                    "Connect with industry mentors",
                    "Build your portfolio project"
            };
        } else {
            return new String[]{
                    "Prepare for job interviews",
                    "Update your resume",
                    "Apply for internships/entry-level positions"
            };
        }
    }

    private String[] getQuickActions() {
        return new String[]{
                "Take Assessment",
                "Browse Courses",
                "Find Mentor",
                "View Roadmap"
        };
    }

    private String[] calculateAchievements(Integer progress) {
        if (progress == null) return new String[]{};

        java.util.ArrayList<String> achievements = new java.util.ArrayList<>();

        if (progress >= 10) achievements.add("🏅 Getting Started");
        if (progress >= 25) achievements.add("📚 Knowledge Seeker");
        if (progress >= 50) achievements.add("⭐ Dedicated Learner");
        if (progress >= 75) achievements.add("🎯 Almost There!");
        if (progress >= 100) achievements.add("🏆 Domain Master!");

        return achievements.toArray(new String[0]);
    }
}