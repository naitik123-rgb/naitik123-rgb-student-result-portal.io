package com.naitik.studentportal.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResultDTO {

    private Long studentId;
    private String studentName;
    private String rollNumber;
    private String branch;
    private Integer semester;

    private List<SubjectResultDTO> subjects;

    private Integer totalMarksObtained;
    private Integer totalMaxMarks;
    private Double percentage;
    private String grade;
    private String status;   // PASS or FAIL

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SubjectResultDTO {
        private String subjectName;
        private Integer marksObtained;
        private Integer totalMarks;
        private String status;  // PASS or FAIL per subject (passing = 40%)
    }
}
