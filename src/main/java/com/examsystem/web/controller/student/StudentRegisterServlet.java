package com.examsystem.web.controller.student;

import com.examsystem.dao.StudentDao;
import com.examsystem.dao.impl.StudentDaoImpl;
import com.examsystem.entities.Student;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class StudentRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final StudentDao studentDao = new StudentDaoImpl();

    public StudentRegisterServlet() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get form parameters
        String name = request.getParameter("name");
        String sex = request.getParameter("sex");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        int age = 0;
        try {
            age = Integer.parseInt(request.getParameter("age"));
        } catch (NumberFormatException e) {
            age = 0; // default if invalid input
        }

        // Create Student object (adjust constructor if needed)
        Student student = new Student(name, sex, age, email, password, null);

        try {
            boolean saved = studentDao.saveStudent(student);

            if (saved) {
                request.getRequestDispatcher("/jsp/registerSuccess.jsp").forward(request, response);
            } else {
                response.getWriter().println("Failed to register student. Please try again.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("⚠️ Exception: " + e.getMessage());
        }
    }
}
