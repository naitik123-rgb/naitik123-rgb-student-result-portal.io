package com.naitik.studentportal.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

// ── Student Request DTO (used for POST and PUT) ──────────────────────────────
public class StudentDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {

        @NotBlank(message = "Student name is required")
        @Size(min = 2, max = 100, message = "Name must be 2–100 characters")
        private String name;

        @NotBlank(message = "Roll number is required")
        private String rollNumber;

        @NotBlank(message = "Branch is required")
        private String branch;

        @NotNull(message = "Semester is required")
        @Min(1) @Max(8)
        private Integer semester;

        @Email(message = "Invalid email address")
        private String email;
    }

    // ── Student Response DTO ─────────────────────────────────────────────────
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String name;
        private String rollNumber;
        private String branch;
        private Integer semester;
        private String email;
    }
}
