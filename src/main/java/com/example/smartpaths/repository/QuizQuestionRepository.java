package com.example.smartpaths.repository;

import com.example.smartpaths.entity.QuizQuestion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
public interface QuizQuestionRepository extends JpaRepository<QuizQuestion, Long> {

    // Basic queries
    List<QuizQuestion> findByCategory(String category);

    Page<QuizQuestion> findByCategory(String category, Pageable pageable);

    List<QuizQuestion> findByIsActiveTrue();

    List<QuizQuestion> findByIsActiveTrueAndCategory(String category);

    // Get random questions
    @Query(value = "SELECT * FROM quiz_questions WHERE is_active = true ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<QuizQuestion> findRandomQuestions(@Param("limit") int limit);

    @Query(value = "SELECT * FROM quiz_questions WHERE category = :category AND is_active = true ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<QuizQuestion> findRandomQuestionsByCategory(@Param("category") String category, @Param("limit") int limit);

    // Search questions
    List<QuizQuestion> findByQuestionContainingIgnoreCase(String keyword);

    @Query("SELECT q FROM QuizQuestion q WHERE LOWER(q.question) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(q.explanation) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<QuizQuestion> searchQuestions(@Param("keyword") String keyword);

    // Get questions by domain score presence
    @Query("SELECT q FROM QuizQuestion q WHERE SIZE(q.domainScores) > 0")
    List<QuizQuestion> findQuestionsWithDomainScores();

    // Get questions count by category
    @Query("SELECT q.category, COUNT(q) FROM QuizQuestion q GROUP BY q.category")
    List<Object[]> countQuestionsByCategory();

    // Get active questions count
    @Query("SELECT COUNT(q) FROM QuizQuestion q WHERE q.isActive = true")
    long countActiveQuestions();

    // Get questions with high impact (domain scores sum > threshold)
    @Query("SELECT q FROM QuizQuestion q WHERE q.isActive = true")
    List<QuizQuestion> findAllActiveQuestions();

    // Toggle question active status
    @Modifying
    @Transactional
    @Query("UPDATE QuizQuestion q SET q.isActive = :isActive WHERE q.id = :id")
    int toggleQuestionStatus(@Param("id") Long id, @Param("isActive") Boolean isActive);

    // Bulk update category
    @Modifying
    @Transactional
    @Query("UPDATE QuizQuestion q SET q.category = :newCategory WHERE q.category = :oldCategory")
    int updateCategory(@Param("oldCategory") String oldCategory, @Param("newCategory") String newCategory);

    // Delete inactive questions
    @Modifying
    @Transactional
    void deleteByIsActiveFalse();

    // Get question statistics
    @Query("SELECT AVG(SIZE(q.options)) FROM QuizQuestion q")
    Double getAverageOptionsCount();

    @Query("SELECT MAX(SIZE(q.domainScores)) FROM QuizQuestion q")
    Integer getMaxDomainScoresCount();

    // Get questions by specific domain score presence
    @Query("SELECT q FROM QuizQuestion q WHERE KEY(q.domainScores) = :domainName")
    List<QuizQuestion> findByDomainScoresKey(@Param("domainName") String domainName);
}