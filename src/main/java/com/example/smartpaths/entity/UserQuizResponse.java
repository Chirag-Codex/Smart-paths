package com.example.smartpaths.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user_quiz_responses",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "quiz_version"}))
public class UserQuizResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ElementCollection
    @CollectionTable(name = "user_quiz_domain_scores",
            joinColumns = @JoinColumn(name = "response_id"))
    @MapKeyColumn(name = "domain_name")
    @Column(name = "score")
    private Map<String, Integer> domainScores = new HashMap<>();

    private String recommendedDomain;

    private Integer totalScore;

    @Builder.Default
    private Integer quizVersion = 1;

    @Column(length = 1000)
    private String feedback;

    private LocalDateTime completedAt;

    @PrePersist
    protected void onCreate() {
        completedAt = LocalDateTime.now();
        if (quizVersion == null) quizVersion = 1;
    }
}