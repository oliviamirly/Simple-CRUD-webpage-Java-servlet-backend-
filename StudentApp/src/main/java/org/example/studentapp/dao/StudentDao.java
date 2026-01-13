package org.example.studentapp.dao;

import org.example.studentapp.model.Student;
import org.example.studentapp.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    //creating sql statements as string vars to make DAO functions easier to use and more readable
    private static final String INSERT_QUERY = "insert into student(name, email, course, country) values(?, ?, ?, ?)";
    private static final String GET_ALL_QUERY = "select id, name, email, course, country from student";
    private static final String GET_STUDENT_BY_ID_QUERY = "select id, name, email, course, country from student where id = ?";
    private static final String UPDATE_STUDENT = "update student set name=?, email=?, course=?, country=? where id=?";
    private static final String DELETE_STUDENT = "delete from student where id=?";

    //add a student record into studentdb
    public void insertStudent(Student student) throws Exception {
        //start talking to db
        Connection conn = DBUtil.getConnection();
        //create prepared statement using query string var
        PreparedStatement ps = conn.prepareStatement(INSERT_QUERY);
        //filling parameters into the prepared statement
        ps.setString(1,  student.getName());
        ps.setString(2,  student.getEmail());
        ps.setString(3,  student.getCourse());
        ps.setString(4,  student.getCountry());
        //execute the query in the db
        ps.executeUpdate();
    }

    //helper method to get all student records from studentdb
    public List<Student> getAllStudents() throws Exception {
        //start talking to studentdb
        Connection conn = DBUtil.getConnection();
        //prepare sql statement
        PreparedStatement ps = conn.prepareStatement(GET_ALL_QUERY);
        //save results from query
        ResultSet rs = ps.executeQuery();
        List<Student> students = new ArrayList<Student>();

        //parse the result set into Student objects, append each to students list
        while (rs.next()) {
            int id = Integer.parseInt(rs.getString("id"));
            String name = rs.getString("name");
            String email = rs.getString("email");
            String course = rs.getString("course");
            String country = rs.getString("country");

            Student student = new Student(id, name, email, course, country);
            students.add(student);
        }
        return students;
    }

    public Student getStudentById(Integer id) throws Exception {
        //start talking to studentdb
        Connection conn = DBUtil.getConnection();
        //prepare sql query
        PreparedStatement ps = conn.prepareStatement(GET_STUDENT_BY_ID_QUERY);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Student student = null;
        //parsing student record from result set to return
        if (rs.next()) {
            String name = rs.getString("name");
            String email = rs.getString("email");
            String course = rs.getString("course");
            String country = rs.getString("country");
            student = new Student(id, name, email, course, country);
        }

        return student;
    }

    public void updateStudent(Student student) throws Exception {
        //start talking to student db
        Connection conn = DBUtil.getConnection();
        //prepare sql statement
        PreparedStatement ps = conn.prepareStatement(UPDATE_STUDENT);
        //filling parameters in query
        ps.setString(1, student.getName());
        ps.setString(2, student.getEmail());
        ps.setString(3, student.getCourse());
        ps.setString(4, student.getCountry());
        ps.setInt(5, student.getId());
        //updating db
        ps.executeUpdate();
    }

    public void deleteStudent(Integer id) throws Exception {
        //start talking to db
        Connection conn = DBUtil.getConnection();
        //prepare sql statement
        PreparedStatement ps = conn.prepareStatement(DELETE_STUDENT);
        ps.setInt(1, id);
        //execute to db
        ps.executeUpdate();
    }
}