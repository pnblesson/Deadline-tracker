package com.blesson.deadlinetracker.controller;

import com.blesson.deadlinetracker.model.Assignment;
import com.blesson.deadlinetracker.model.Status;
import com.blesson.deadlinetracker.repository.AssignmentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*") // allows the frontend HTML/JS to call this API
public class AssignmentController {

    private final AssignmentRepository repository;

    public AssignmentController(AssignmentRepository repository) {
        this.repository = repository;
    }

    // GET all assignments (optionally filter by status or subject)
    @GetMapping
    public List<Assignment> getAll(
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) String subject) {

        if (status != null) {
            return repository.findByStatusOrderByDueDateAsc(status);
        }
        if (subject != null) {
            return repository.findBySubjectIgnoreCaseOrderByDueDateAsc(subject);
        }
        return repository.findAllByOrderByDueDateAsc();
    }

    // GET assignments due within the next 7 days
    @GetMapping("/due-this-week")
    public List<Assignment> getDueThisWeek() {
        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusDays(7);
        return repository.findByDueDateBetweenOrderByDueDateAsc(today, nextWeek);
    }

    // GET one assignment by id
    @GetMapping("/{id}")
    public ResponseEntity<Assignment> getById(@PathVariable Long id) {
        Optional<Assignment> assignment = repository.findById(id);
        return assignment.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST create new assignment
    @PostMapping
    public ResponseEntity<Assignment> create(@Valid @RequestBody Assignment assignment) {
        Assignment saved = repository.save(assignment);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT update existing assignment
    @PutMapping("/{id}")
    public ResponseEntity<Assignment> update(@PathVariable Long id, @Valid @RequestBody Assignment updated) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setSubject(updated.getSubject());
            existing.setDueDate(updated.getDueDate());
            existing.setPriority(updated.getPriority());
            existing.setStatus(updated.getStatus());
            existing.setNotes(updated.getNotes());
            Assignment saved = repository.save(existing);
            return ResponseEntity.ok(saved);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE assignment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
