package com.naitik.studentportal.controller;

import com.naitik.studentportal.dto.ResultDTO;
import com.naitik.studentportal.dto.SubjectMarkDTO;
import com.naitik.studentportal.service.ResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Result & Marks REST Controller
 *
 * Base URL: /api/students/{studentId}/marks
 *           /api/students/{studentId}/result
 *
 * POST   /api/students/{studentId}/marks          → add a subject mark
 * GET    /api/students/{studentId}/marks          → get all marks for a student
 * PUT    /api/marks/{markId}                      → update a specific mark
 * DELETE /api/marks/{markId}                      → delete a specific mark
 * GET    /api/students/{studentId}/result         → calculate and get full result
 */
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ResultController {

    private final ResultService resultService;

    // ── POST add mark ────────────────────────────────────────────────────────
    @PostMapping("/api/students/{studentId}/marks")
    public ResponseEntity<SubjectMarkDTO.Response> addMark(
            @PathVariable Long studentId,
            @Valid @RequestBody SubjectMarkDTO.Request request) {
        SubjectMarkDTO.Response created = resultService.addMark(studentId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ── GET all marks for a student ──────────────────────────────────────────
    @GetMapping("/api/students/{studentId}/marks")
    public ResponseEntity<List<SubjectMarkDTO.Response>> getMarksByStudent(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(resultService.getMarksByStudent(studentId));
    }

    // ── PUT update a mark ────────────────────────────────────────────────────
    @PutMapping("/api/marks/{markId}")
    public ResponseEntity<SubjectMarkDTO.Response> updateMark(
            @PathVariable Long markId,
            @Valid @RequestBody SubjectMarkDTO.Request request) {
        return ResponseEntity.ok(resultService.updateMark(markId, request));
    }

    // ── DELETE a mark ────────────────────────────────────────────────────────
    @DeleteMapping("/api/marks/{markId}")
    public ResponseEntity<Void> deleteMark(@PathVariable Long markId) {
        resultService.deleteMark(markId);
        return ResponseEntity.noContent().build();
    }

    // ── GET calculate result ─────────────────────────────────────────────────
    @GetMapping("/api/students/{studentId}/result")
    public ResponseEntity<ResultDTO> calculateResult(@PathVariable Long studentId) {
        return ResponseEntity.ok(resultService.calculateResult(studentId));
    }
}
