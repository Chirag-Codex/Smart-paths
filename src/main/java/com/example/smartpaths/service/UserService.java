package com.example.smartpaths.service;

import com.example.smartpaths.entity.User;
import com.example.smartpaths.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User updateProgress(String email, Integer progressPercentage) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (progressPercentage != null && progressPercentage >= 0 && progressPercentage <= 100) {
            user.setProgressPercentage(progressPercentage);
            user.setUpdatedAt(LocalDateTime.now());
        }

        return userRepository.save(user);
    }

    @Transactional
    public User updateDomain(String email, String domain) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (domain != null && !domain.trim().isEmpty()) {
            user.setCurrentDomain(domain);
            user.setUpdatedAt(LocalDateTime.now());
        }
        return userRepository.save(user);
    }

    @Transactional
    public User updateProfile(String email, String firstName, String lastName) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (firstName != null && !firstName.trim().isEmpty()) {
            user.setFirstName(firstName);
        }
        if (lastName != null && !lastName.trim().isEmpty()) {
            user.setLastName(lastName);
        }
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Transactional
    public void deleteUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        userRepository.delete(user);
    }
}