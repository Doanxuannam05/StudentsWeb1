package com.example.studentmanager.service;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Lấy danh sách sinh viên
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Thêm sinh viên
    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    // Xóa sinh viên theo ID ( Integer)
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    // Tìm kiếm sinh viên theo tên hoặc email
    public List<Student> searchStudents(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return studentRepository.findAll();
        }
        return studentRepository
                .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        keyword, keyword);
    }
    // Lấy sinh viên theo ID (dùng cho sửa)
    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên"));
    }


}