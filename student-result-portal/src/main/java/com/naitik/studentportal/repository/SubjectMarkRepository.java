package com.naitik.studentportal.repository;

import com.naitik.studentportal.model.SubjectMark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectMarkRepository extends JpaRepository<SubjectMark, Long> {

    List<SubjectMark> findByStudentId(Long studentId);

    void deleteByStudentId(Long studentId);
}
