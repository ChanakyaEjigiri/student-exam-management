package com.examsystem.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import com.examsystem.entities.Student;

public interface StudentDao {

    boolean existsById(String studentId) throws SQLException;

    boolean existsByEmail(String email) throws SQLException; // keep this for registration

    boolean saveStudent(Student student) throws SQLException;   // register or update

    Optional<Student> loginStudent(String email, String password) throws SQLException;

    boolean updateStudent(Student student) throws SQLException;

    boolean deleteById(String studentId) throws SQLException;

    Optional<Student> getById(String studentId) throws SQLException;

    List<Student> getAll() throws SQLException;
}
