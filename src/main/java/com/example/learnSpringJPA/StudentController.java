package com.example.learnSpringJPA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController
{
    @Autowired
    private StudentRepository repository;

    @PostMapping("/save")
    public Student saveStudent(@RequestBody Student student)
    {
        return repository.save(student);
    }

    @GetMapping("/student")
    public Student findStudent(@RequestParam int id)
    {
        return repository.findById(id).get();
    }

    @GetMapping("/students")
    public List<Student> students()
    {
        return repository.findAll();
    }
}