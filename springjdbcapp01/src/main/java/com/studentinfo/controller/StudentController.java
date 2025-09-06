package com.studentinfo.controller;

import com.studentinfo.dao.StudentDAO;
import com.studentinfo.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class StudentController {

    @Autowired
    private StudentDAO studentDAO;

    // Load the JSP page for input
    @RequestMapping(value = "/addStudent", method = RequestMethod.GET)
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "index";
    }

    // Handle form submission and save data
    @RequestMapping(value = "/saveStudent", method = RequestMethod.POST)
    public String saveStudent(@ModelAttribute("student") Student student, Model model) {
        studentDAO.saveStudent(student);
        model.addAttribute("message", "Student details saved successfully!");
        return "success";
    }
}
