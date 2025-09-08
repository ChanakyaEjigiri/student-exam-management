package com.examsystem.dao;

import java.sql.SQLException;
import java.util.List;

import com.examsystem.entities.Exam;

public interface ExamDao {
	
    boolean saveExam(Exam exam) throws SQLException;
    Exam findExamById(String examId) throws SQLException;
    List<Exam> findAllExams() throws SQLException;
    boolean deleteExam(String examId) throws SQLException;
}
