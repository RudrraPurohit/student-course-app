package com.rudra.studentcourseapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class HelloController {

    @Autowired
    private StudentRepository repo;

    @Autowired
    private CourseRepository courseRepo;

    // CREATE
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repo.save(student);
    }

    // READ ALL
    @GetMapping
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted ✅";
    }

    // 🔥 FIXED METHOD
    @GetMapping("/add-data")
    public String addData() {

        // ❌ ID mat de
        Course c1 = new Course("Java");
        Course c2 = new Course("Spring Boot");

        // ✅ FIRST save course
        courseRepo.save(c1);
        courseRepo.save(c2);

        // ✅ Then create students
        Student s1 = new Student("Rudra", c1);
        Student s2 = new Student("Aman", c2);

        repo.save(s1);
        repo.save(s2);

        return "Data Inserted ✅";
    }
}