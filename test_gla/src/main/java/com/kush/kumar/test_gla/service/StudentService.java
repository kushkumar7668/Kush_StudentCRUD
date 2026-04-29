package com.kush.kumar.test_gla.service;

import com.kush.kumar.test_gla.model.Student;
import com.kush.kumar.test_gla.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository){
        this.repository = repository;
    }

    public String addStudent(Student student){
        repository.save(student);
        return "Student Added";
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    public Student getStudentById(Integer id){
        return repository.findById(id);
    }

    public String updateStudent(Integer id, Student student){
        repository.update(id,student);
        return "Student Updated";
    }

    public String deleteStudent(Integer id){
        repository.delete(id);
        return "Student Deleted";
    }
}