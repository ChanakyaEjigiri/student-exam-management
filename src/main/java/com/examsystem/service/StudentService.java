package com.examsystem.service;

import java.sql.SQLException;
import java.util.List;

import com.examsystem.entities.Student;

public interface StudentService {
	public void registerStudent(Student student) throws SQLException;
	
	public void deleteStudent(Student student) throws SQLException;
	
	public boolean login(String email, String password) throws SQLException;
	
    public Student getStudentById(int id) throws SQLException;

    public Student getStudentByEmail(String email) throws SQLException;

    public boolean updateStudent(Student student) throws SQLException;

    public List<Student> getAllStudents() throws SQLException;

    public boolean existsByEmail(String email) throws SQLException;
}
