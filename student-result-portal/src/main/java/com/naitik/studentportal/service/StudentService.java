package com.naitik.studentportal.service;

import com.naitik.studentportal.dto.StudentDTO;
import com.naitik.studentportal.exception.*;
import com.naitik.studentportal.model.Student;
import com.naitik.studentportal.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    // ── CREATE ───────────────────────────────────────────────────────────────
    public StudentDTO.Response createStudent(StudentDTO.Request request) {
        if (studentRepository.existsByRollNumber(request.getRollNumber())) {
            throw new DuplicateRollNumberException(request.getRollNumber());
        }
        Student student = Student.builder()
                .name(request.getName())
                .rollNumber(request.getRollNumber())
                .branch(request.getBranch())
                .semester(request.getSemester())
                .email(request.getEmail())
                .build();
        Student saved = studentRepository.save(student);
        return mapToResponse(saved);
    }

    // ── READ ALL ─────────────────────────────────────────────────────────────
    public List<StudentDTO.Response> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ── READ BY ID ───────────────────────────────────────────────────────────
    public StudentDTO.Response getStudentById(Long id) {
        Student student = findStudentOrThrow(id);
        return mapToResponse(student);
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────
    public StudentDTO.Response updateStudent(Long id, StudentDTO.Request request) {
        Student student = findStudentOrThrow(id);

        // If roll number is changing, check for conflict
        if (!student.getRollNumber().equals(request.getRollNumber())
                && studentRepository.existsByRollNumber(request.getRollNumber())) {
            throw new DuplicateRollNumberException(request.getRollNumber());
        }

        student.setName(request.getName());
        student.setRollNumber(request.getRollNumber());
        student.setBranch(request.getBranch());
        student.setSemester(request.getSemester());
        student.setEmail(request.getEmail());

        return mapToResponse(studentRepository.save(student));
    }

    // ── DELETE ───────────────────────────────────────────────────────────────
    public void deleteStudent(Long id) {
        Student student = findStudentOrThrow(id);
        studentRepository.delete(student);
    }

    // ── Internal helpers ─────────────────────────────────────────────────────
    public Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private StudentDTO.Response mapToResponse(Student s) {
        return StudentDTO.Response.builder()
                .id(s.getId())
                .name(s.getName())
                .rollNumber(s.getRollNumber())
                .branch(s.getBranch())
                .semester(s.getSemester())
                .email(s.getEmail())
                .build();
    }
}
