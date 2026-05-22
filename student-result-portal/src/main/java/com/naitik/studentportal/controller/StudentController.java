package com.naitik.studentportal.controller;

import com.naitik.studentportal.dto.StudentDTO;
import com.naitik.studentportal.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Student CRUD REST Controller
 *
 * Base URL: /api/students
 *
 * GET    /api/students          → get all students
 * GET    /api/students/{id}     → get student by ID
 * POST   /api/students          → create a new student
 * PUT    /api/students/{id}     → update student by ID
 * DELETE /api/students/{id}     → delete student by ID
 */
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")   // allow Postman / frontend requests
public class StudentController {

    private final StudentService studentService;

    // ── GET all students ─────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<StudentDTO.Response>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // ── GET student by ID ────────────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO.Response> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // ── POST create student ──────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<StudentDTO.Response> createStudent(
            @Valid @RequestBody StudentDTO.Request request) {
        StudentDTO.Response created = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ── PUT update student ───────────────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO.Response> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO.Request request) {
        return ResponseEntity.ok(studentService.updateStudent(id, request));
    }

    // ── DELETE student ───────────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
