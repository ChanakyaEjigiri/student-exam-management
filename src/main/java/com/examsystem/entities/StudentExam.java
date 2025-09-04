package com.examsystem.entities;

import java.time.LocalDateTime;

public class StudentExam {
	
	private String studentExamId;   // PK
    private String studentId;       // FK → Student.student_id
    private String examId;          // FK → Exam.exam_id
    private Integer score;          // total marks obtained
    private LocalDateTime submittedAt;
    private String status;          // ASSIGNED, IN_PROGRESS, SUBMITTED, GRADED
	
    public String getStudentExamId() {
		return studentExamId;
	}
	public void setStudentExamId(String studentExamId) {
		this.studentExamId = studentExamId;
	}
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	public String getExamId() {
		return examId;
	}
	public void setExamId(String examId) {
		this.examId = examId;
	}
	public Integer getScore() {
		return score;
	}
	public void setScore(Integer score) {
		this.score = score;
	}
	public LocalDateTime getSubmittedAt() {
		return submittedAt;
	}
	public void setSubmittedAt(LocalDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
