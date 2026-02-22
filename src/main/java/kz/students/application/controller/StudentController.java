package kz.students.application.controller;

import kz.students.application.db.DbManager;
import kz.students.application.entity.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class StudentController {
    @GetMapping(value = "/")
    public String getMain(Model model) {
        model.addAttribute("stud", DbManager.getStudents());
        return "main";
    }

    @GetMapping(value = "/add-student")
    public String addStudentPage() {
        return "add-student-page";
    }

    @PostMapping(value = "/add-student")
    public String addStudent(Student student) {
        DbManager.addStudent(student);
        return "redirect:/";
    }
}
