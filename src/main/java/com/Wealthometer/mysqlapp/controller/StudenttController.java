package com.Wealthometer.mysqlapp.controller;

import com.Wealthometer.mysqlapp.entity.Student;
import com.Wealthometer.mysqlapp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
public class StudenttController {
    @Autowired
    private StudentService studentService;

    @GetMapping
//    @CrossOrigin(origins = "http://localhost:5173")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
//    @CrossOrigin(origins = "http://localhost:5173")
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

     @PutMapping("{/id}")
//    @CrossOrigin(origins = "http://localhost:5173")
    public Student updateStudents( @PathVariable Long id, @RequestBody Student studentDetails) {
        return studentService.updateStudent(id, studentDetails);
     }

     @DeleteMapping("{/id}")
     //    @CrossOrigin(origins = "http://localhost:5173")
    public Student deleteStudents(@PathVariable Long id) {
        studentService.deleteStudent(id);
         return null;
     }
}
