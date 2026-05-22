package com.naitik.studentportal.service;

import com.naitik.studentportal.dto.ResultDTO;
import com.naitik.studentportal.dto.SubjectMarkDTO;
import com.naitik.studentportal.exception.ResourceNotFoundException;
import com.naitik.studentportal.model.Student;
import com.naitik.studentportal.model.SubjectMark;
import com.naitik.studentportal.repository.SubjectMarkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResultService {

    private final SubjectMarkRepository subjectMarkRepository;
    private final StudentService studentService;

    // ── Add marks for a student ───────────────────────────────────────────────
    public SubjectMarkDTO.Response addMark(Long studentId, SubjectMarkDTO.Request request) {
        Student student = studentService.findStudentOrThrow(studentId);

        SubjectMark mark = SubjectMark.builder()
                .subjectName(request.getSubjectName())
                .marksObtained(request.getMarksObtained())
                .totalMarks(request.getTotalMarks())
                .student(student)
                .build();

        SubjectMark saved = subjectMarkRepository.save(mark);
        return mapMarkToResponse(saved);
    }

    // ── Get all marks for a student ───────────────────────────────────────────
    public List<SubjectMarkDTO.Response> getMarksByStudent(Long studentId) {
        studentService.findStudentOrThrow(studentId); // validates student exists
        return subjectMarkRepository.findByStudentId(studentId)
                .stream()
                .map(this::mapMarkToResponse)
                .collect(Collectors.toList());
    }

    // ── Update a specific mark ────────────────────────────────────────────────
    public SubjectMarkDTO.Response updateMark(Long markId, SubjectMarkDTO.Request request) {
        SubjectMark mark = subjectMarkRepository.findById(markId)
                .orElseThrow(() -> new ResourceNotFoundException("Mark not found with id: " + markId));

        mark.setSubjectName(request.getSubjectName());
        mark.setMarksObtained(request.getMarksObtained());
        mark.setTotalMarks(request.getTotalMarks());

        return mapMarkToResponse(subjectMarkRepository.save(mark));
    }

    // ── Delete a specific mark ────────────────────────────────────────────────
    public void deleteMark(Long markId) {
        if (!subjectMarkRepository.existsById(markId)) {
            throw new ResourceNotFoundException("Mark not found with id: " + markId);
        }
        subjectMarkRepository.deleteById(markId);
    }

    // ── CALCULATE RESULT ─────────────────────────────────────────────────────
    // Grade logic (standard 10-point scale):
    //   90–100 → A+  (Outstanding)
    //   80–89  → A   (Excellent)
    //   70–79  → B   (Very Good)
    //   60–69  → C   (Good)
    //   50–59  → D   (Average)
    //   40–49  → E   (Pass)
    //   < 40   → F   (Fail)
    // A student FAILS overall if ANY subject is below 40%
    public ResultDTO calculateResult(Long studentId) {
        Student student = studentService.findStudentOrThrow(studentId);
        List<SubjectMark> marks = subjectMarkRepository.findByStudentId(studentId);

        if (marks.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No marks found for student id: " + studentId + ". Please add subject marks first.");
        }

        int totalObtained = 0;
        int totalMax = 0;
        boolean anyFail = false;

        List<ResultDTO.SubjectResultDTO> subjectResults = marks.stream().map(m -> {
            double subjectPct = (m.getMarksObtained() * 100.0) / m.getTotalMarks();
            String subjectStatus = subjectPct >= 40.0 ? "PASS" : "FAIL";
            return ResultDTO.SubjectResultDTO.builder()
                    .subjectName(m.getSubjectName())
                    .marksObtained(m.getMarksObtained())
                    .totalMarks(m.getTotalMarks())
                    .status(subjectStatus)
                    .build();
        }).collect(Collectors.toList());

        for (SubjectMark m : marks) {
            totalObtained += m.getMarksObtained();
            totalMax += m.getTotalMarks();
            double pct = (m.getMarksObtained() * 100.0) / m.getTotalMarks();
            if (pct < 40.0) anyFail = true;
        }

        double percentage = (totalObtained * 100.0) / totalMax;
        String grade = calculateGrade(percentage);
        String status = anyFail ? "FAIL" : "PASS";

        return ResultDTO.builder()
                .studentId(student.getId())
                .studentName(student.getName())
                .rollNumber(student.getRollNumber())
                .branch(student.getBranch())
                .semester(student.getSemester())
                .subjects(subjectResults)
                .totalMarksObtained(totalObtained)
                .totalMaxMarks(totalMax)
                .percentage(Math.round(percentage * 100.0) / 100.0)
                .grade(grade)
                .status(status)
                .build();
    }

    // ── Grade calculation helper ──────────────────────────────────────────────
    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "F";
    }

    private SubjectMarkDTO.Response mapMarkToResponse(SubjectMark m) {
        return SubjectMarkDTO.Response.builder()
                .id(m.getId())
                .subjectName(m.getSubjectName())
                .marksObtained(m.getMarksObtained())
                .totalMarks(m.getTotalMarks())
                .studentId(m.getStudent().getId())
                .build();
    }
}
