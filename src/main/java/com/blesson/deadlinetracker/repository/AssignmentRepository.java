package com.blesson.deadlinetracker.repository;

import com.blesson.deadlinetracker.model.Assignment;
import com.blesson.deadlinetracker.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    // Get all assignments sorted by due date (soonest first)
    List<Assignment> findAllByOrderByDueDateAsc();

    // Filter by status
    List<Assignment> findByStatusOrderByDueDateAsc(Status status);

    // Filter by subject
    List<Assignment> findBySubjectIgnoreCaseOrderByDueDateAsc(String subject);

    // Due between two dates (used for "due this week")
    List<Assignment> findByDueDateBetweenOrderByDueDateAsc(LocalDate start, LocalDate end);
}
