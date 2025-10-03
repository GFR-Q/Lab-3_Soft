package world.globalcargo.lab3.controller;


import world.globalcargo.lab3.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {

    private final List<Student> studentList = new ArrayList<>();
    private Long nextId = 1L;

    @GetMapping("/students")
    public String index(Model model) {
        model.addAttribute("students", studentList);
        return "students/index";
    }

    @GetMapping("/students/add")
    public String showAddStudentForm() {
        return "students/add";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String surname,
                             @RequestParam int exam,
                             Model model) {
        Student newStudent = new Student(name, surname, exam);
        newStudent.setId(nextId++);
        newStudent.setMark(assignMark(exam));
        studentList.add(newStudent);
        model.addAttribute("students", studentList);

        return "students/index";
    }

    private String assignMark(int examScore) {
        if (examScore >= 90) return "A";
        if (examScore >= 75) return "B";
        if (examScore >= 60) return "C";
        if (examScore >= 50) return "D";
        return "F";
    }
}