package com.Wealthometer.mysqlapp.service;

import com.Wealthometer.mysqlapp.entity.Student;
import com.Wealthometer.mysqlapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    //INJECTING STUDENT REPOSITORY USING FIELD INJECTION
    @Autowired
    private StudentRepository studentRepository;


    //read method
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    //create method
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }

    //Update method
    public Student updateStudent(Long id, Student studentDetails){
        return studentRepository.findById(id).map(student -> {
            student.setStudentName(studentDetails.getStudentName());
            student.setDateOfBirth(studentDetails.getDateOfBirth());
            student.setStudentAddress(studentDetails.getStudentAddress());
            return studentRepository.save(student);

        }).orElseThrow(()-> new RuntimeException("Student not found with id"+ id ));
    }
    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }
}
