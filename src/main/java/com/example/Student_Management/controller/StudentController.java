package com.example.Student_Management.controller;

import com.example.Student_Management.entity.Student;
import com.example.Student_Management.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("addStudent")
    public ResponseEntity<Student> addStudent(@RequestBody Student student)
    {
        Student student1=studentService.addStudent(student);
        return  ResponseEntity.ok(student1);
    }

    @GetMapping("getAllStudents")
    public ResponseEntity<List<Student>> getAllStudents()
    {
       List<Student> list=studentService.getAllStudents();
//       return ResponseEntity.ok(list);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("getStudentById/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable("id") Integer id)
    {
       Student student= studentService.getStudentById(id);
       return  ResponseEntity.ok(student);
    }

    @PutMapping("updateStudent/{id}")
    public ResponseEntity<Student> updatateStudent(@RequestBody Student student,@PathVariable("id") Integer id)
    {
        Student student1 =studentService.updatateStudent(student,id);
        return   ResponseEntity.ok(student1);
    }
    @DeleteMapping("deleteStudent/{id}")
    public void deleteStudentById(@PathVariable("id") Integer id)
    {
        studentService.deleteStudentById(id);
    }

}
