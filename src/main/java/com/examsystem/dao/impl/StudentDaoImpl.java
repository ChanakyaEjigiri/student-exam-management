package com.examsystem.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.examsystem.dao.StudentDao;
import com.examsystem.entities.Student;
import com.examsystem.utils.MySQLConnectionUtils;

public class StudentDaoImpl implements StudentDao {

	@Override
	public boolean existsById(String studentId) throws SQLException {
		String id=studentId;
		String sql= "Select * from student where studentId='"+id+"'";
		ResultSet result=MySQLConnectionUtils.mySQLResult(sql);
		return result.next();
	}

	@Override
	public boolean existsByEmail(String email) throws SQLException {
		// TODO Auto-generated method stub
		String mail=email;
		String sql="select * from student where email='"+mail+"'";
		ResultSet result=MySQLConnectionUtils.mySQLResult(sql);
		return result.next();
	}

	@Override
	public boolean addStudent(Student student) throws SQLException {
		String sql = "INSERT INTO `student` (`studentId`,`name`,`sex`,`age`,`email`, `password`) VALUES (?,?,?,?,?,?)";
		PreparedStatement ps = null;
		Connection con = MySQLConnectionUtils.mySQLConnection();
		ps = con.prepareStatement(sql);
		
		String studentid="stu1"; //for checking only later change to dynamic assign
		String name = student.getName();
		int age=student.getAge();
		String sex=student.getSex();
		String email=student.getEmail();
		String password = student.getPassword();
		//LocalDateTime createdAt=null;
		
		ps.setString(1, studentid);
		ps.setString(2, name);
		ps.setString(3, sex);
		ps.setInt(4, age);
		ps.setString(5, email);
		ps.setString(6, password);
		
		

		int row=ps.executeUpdate();

		ps.close();
		con.close();
		
		return row>0;
	}//

	@Override
	public Optional<Student> loginStudent(String email, String password) throws SQLException {
		// TODO Auto-generated method stub
		String mail=email;
		String pass=password;
		String sql="select * from student where email='"+mail+"' and password='"+pass+"'";
		ResultSet rs=MySQLConnectionUtils.mySQLResult(sql);
		return Optional.empty();
	}

	@Override
	public boolean updateStudent(Student student) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean deleteById(String studentId) throws SQLException {
		String sql="Delete * from `studentId` where (`studentId`='"+studentId+"')";
		Connection con=MySQLConnectionUtils.mySQLConnection();
		
		Statement statement = con.createStatement();
		statement.execute(sql);

		statement.close();
		con.close();
		return false;
	}

	@Override
	public Optional<Student> getById(String studentId) throws SQLException {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Student> getAll() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
	
}
