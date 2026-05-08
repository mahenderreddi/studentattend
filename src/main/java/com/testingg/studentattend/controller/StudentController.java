package com.testingg.studentattend.controller;

import com.testingg.studentattend.model.Student;
import com.testingg.studentattend.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }
    @GetMapping
    public Iterable<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }
    @PutMapping
    public Student updateStudent(Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }
//
//    @DeleteMapping
//    public void deleteStudent(@PathVariable Long id) {
//        studentService.deleteStudent(id);
//    }


}
