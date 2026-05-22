package com.naitik.studentportal.dto;

import jakarta.validation.constraints.*;
import lombok.*;

public class SubjectMarkDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {

        @NotBlank(message = "Subject name is required")
        @Size(max = 100, message = "Subject name too long")
        private String subjectName;

        @NotNull(message = "Marks obtained is required")
        @Min(value = 0, message = "Marks cannot be negative")
        @Max(value = 100, message = "Marks cannot exceed 100")
        private Integer marksObtained;

        @NotNull(message = "Total marks is required")
        @Min(value = 1)
        @Max(value = 100)
        private Integer totalMarks;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String subjectName;
        private Integer marksObtained;
        private Integer totalMarks;
        private Long studentId;
    }
}
