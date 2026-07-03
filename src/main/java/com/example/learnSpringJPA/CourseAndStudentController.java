package com.example.learnSpringJPA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseAndStudentController
{
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private CourseRepo courseRepo;

    @PostMapping("/add")
    public Course chooseCourse(@RequestParam int studentId,
                               @RequestParam int courseId )
    {
        Student student = studentRepo.findById(studentId).get();
        Course course = courseRepo.findById(courseId).get();

        List<Course> courses = student.getCourses();
        courses.add(course);
        student.setCourses(courses);


        List<Student> students = course.getStudents();
        students.add(student);
        course.setStudents(students);

        studentRepo.save(student);
        return courseRepo.save(course);
    }
}
