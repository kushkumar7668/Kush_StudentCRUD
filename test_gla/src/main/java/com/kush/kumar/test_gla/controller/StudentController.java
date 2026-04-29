package com.kush.kumar.test_gla.controller;

import com.kush.kumar.test_gla.model.Student;
import com.kush.kumar.test_gla.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service){
        this.service = service;
    }

    // POST /students
    @PostMapping
    public String addStudent(
            @RequestBody Student student
    ){
        return service.addStudent(student);
    }

    // GET /students
    @GetMapping
    public List<Student> getAllStudents(){
        return service.getAllStudents();
    }

    // GET /students/{id}
    @GetMapping("/{id}")
    public Student getStudent(
            @PathVariable Integer id
    ){
        return service.getStudentById(id);
    }

    // PUT /students/{id}
    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable Integer id,
            @RequestBody Student student
    ){
        return service.updateStudent(id,student);
    }

    // DELETE /students/{id}
    @DeleteMapping("/{id}")
    public String deleteStudent(
            @PathVariable Integer id
    ){
        return service.deleteStudent(id);
    }
}