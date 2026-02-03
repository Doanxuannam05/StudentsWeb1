package com.example.studentmanager.controller;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Danh sách + tìm kiếm
    

    
    @GetMapping
    public String listStudents(
            @RequestParam(required = false) String keyword,
            Model model) {

        model.addAttribute("students",
                studentService.searchStudents(keyword));
        model.addAttribute("keyword", keyword);

        return "students";
    }

    // Form thêm sinh viên
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    // Xử lý thêm sinh viên
    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student) {
        studentService.addStudent(student);
        return "redirect:/students";
    }

    // Xóa sinh viên
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
    // Hiển thị form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        return "edit-student";
    }

    // Xử lý cập nhật
    @PostMapping("/edit")
    public String updateStudent(@ModelAttribute Student student) {
        studentService.addStudent(student); // save = update nếu có ID
        return "redirect:/students";
    }
}