package com.studentinfo.dao;

import com.studentinfo.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Save student data to the database
    public void saveStudent(Student student) {
        String sql = "INSERT INTO student (sid, firstname, lastname, age, phone) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, student.getSid(), student.getFirstname(), student.getLastname(), student.getAge(), student.getPhone());
    }
}
