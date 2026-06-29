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

    @PutMapping("/update")
    public Student updateStudent(@RequestParam int id,
                         @RequestBody Student student )
    {
        Student student1 = repository.findById(id).get();
        student1.setName(student.getName());
        student1.setTotal(student.getTotal());

        return repository.save(student1);
    }

    @DeleteMapping("/delete")
    public String deleteStudent(@RequestParam int id)
    {
        Student student = null;
        try{
            student = repository.findById(id)
                    .orElseThrow(() -> {
                         throw new RuntimeException("no data found for given id : "+id);
                    });
            repository.delete(student);

            return "deleted...";
        } catch (RuntimeException e)
        {
            System.out.println(e.getMessage());
        }
        return "not found...";
//        repository.deleteById(id);
//        return "deleted...";
    }
}