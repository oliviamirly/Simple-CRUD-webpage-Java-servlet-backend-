package org.example.studentapp.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.studentapp.dao.StudentDao;
import org.example.studentapp.model.Student;

import java.io.IOException;
import java.util.List;


@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private StudentDao studentDao;

    public void init() throws ServletException {
        studentDao = new StudentDao();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "LIST";
        }
        try {
            switch (action) {
                case "LIST":
                    listStudents(req, resp);
                    break;
                case "NEW":
                    showNewForm(req, resp);
                    break;
                case "EDIT":
                    showEditForm(req, resp);
                    break;
                case "DELETE":
                    deleteStudent(req, resp);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            //Creating an error response
            req.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("error.jsp");
            dispatcher.forward(req, resp);
        }
    }

    //need to override doPost for insert and updates
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "LIST";
        }
        try {
            switch (action) {
                case "INSERT":
                    insertStudent(req, resp);
                    break;
                case "UPDATE":
                    updateStudent(req, resp);
                    break;
                default:
                    listStudents(req, resp);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("error.jsp");
            dispatcher.forward(req, resp);

        }
    }

    //use studentDao to fetch all student records to display every time students-list.jsp is requested
    private void listStudents(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        List<Student> students = studentDao.getAllStudents();
        req.setAttribute("studentList", students);
        RequestDispatcher rd = req.getRequestDispatcher("students-list.jsp");
        rd.forward(req, resp);
    }

    //showNewForm - to display a form if we are trying to insert a new student's information
    private void showNewForm(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        RequestDispatcher rd = req.getRequestDispatcher("student-form.jsp");
        rd.forward(req, resp);
    }

    //showEditForm - to display a form with prepopulated data of existing student so user can update it
    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Integer.parseInt(req.getParameter("id"));
        Student existingStudent = studentDao.getStudentById(id);
        req.setAttribute("student", existingStudent);
        RequestDispatcher rd = req.getRequestDispatcher("student-form.jsp");
        rd.forward(req, resp);
    }

    //insertStudent - to insert a new record into db
    private void insertStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String course = req.getParameter("course");
        String country = req.getParameter("country");
        Student student = new Student(name, email, course, country);
        studentDao.insertStudent(student);
        resp.sendRedirect("students?action=LIST");
    }

    //updateStudent - this method will be called when attempting to update an exisitng student
    private void updateStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String course = req.getParameter("course");
        String country = req.getParameter("country");
        Student student = new Student(id, name, email, course, country);
        studentDao.updateStudent(student);
        //what needs to be done after updating?
        resp.sendRedirect("students?action=LIST");
    }

    //deleteStudent
    private void deleteStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Integer.parseInt(req.getParameter("id"));
        studentDao.deleteStudent(id);
        //what needs to be done after updating?
        resp.sendRedirect("students?action=LIST");
    }
}