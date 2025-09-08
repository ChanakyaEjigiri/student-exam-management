package com.examsystem.service.impl;

import java.sql.SQLException;
import java.util.List;

import com.examsystem.dao.StudentDao;
import com.examsystem.dao.impl.StudentDaoImpl;
import com.examsystem.entities.Student;
import com.examsystem.service.StudentService;

public class StudentServiceImpl implements StudentService{
	
	StudentDao stu =new StudentDaoImpl();
	@Override
	public void registerStudent(Student student) throws SQLException {
		if(student==null) {
			return ;
		}
		try {
			if(stu.existsByEmail(student.getEmail())) {
				student.getError().put("user","Student already registered with this Email");
				throw new Exception();
			}
			else {
				if(true) {     //later replace with checkValid input information.
					student.setPassword(student.getPassword());// later add encryption to this password.
					stu.addStudent(student);
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteStudent(Student student) throws SQLException {
		// TODO Auto-generated method stub
		if(student==null) {
			return;
		}
		try {
			if(stu.existsById(student.getStudentId())) {
				stu.deleteById(student.getStudentId());
			}
			else {
				student.getError().put("user", "user with id does not exist");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public boolean login(String email, String password) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Student getStudentById(int id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Student getStudentByEmail(String email) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean updateStudent(Student student) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Student> getAllStudents() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean existsByEmail(String email) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}
	

}
