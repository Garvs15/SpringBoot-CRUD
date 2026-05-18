package com.example.crud.service;

import com.example.crud.model.Student;
import com.example.crud.repository.StudentRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;

    // CREATE 
    public Student addStudent(Student student) {
         return repository.save(student);
    }

    // READ
    public List<Student> getStudents() {
        return repository.findAll();
    }

    // UPDATE
    public Student updateStudent(Long id, Student newStudent) {
        Student student = repository.findById(id).orElse(null);

        if (student != null) {
            student.setName(newStudent.getName());
            student.setEmail(newStudent.getEmail());
            student.setCourse(newStudent.getCourse());

            return repository.save(student);
        }

        return null;
    }

    // DELETE
    public String deleteStudent(Long id) {
        repository.deleteById(id);

        return "Student Deleted";
    }
}
