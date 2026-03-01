package com.example.Student_Management.service;

import com.example.Student_Management.entity.Student;
import com.example.Student_Management.exceptions.StudentNotFoundException;
import com.example.Student_Management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class StudentService {
    StudentRepository studentRepository;
    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {
        Student student1= studentRepository.save(student);
        return  student1;
    }

    public List<Student> getAllStudents() {
       return studentRepository.findAll();
    }

    @Cacheable(value = "student",key = "#id")
    public Student getStudentById(Integer id) {

        return studentRepository.findById(id).orElseThrow(()->
                new StudentNotFoundException("student not found by this id: "+id));
    }
    @CachePut(value = "student",key = "#id")
    public Student updatateStudent(Student student,Integer id) {
        Student student1 =studentRepository.findById(id).orElseThrow(()->new StudentNotFoundException("student not found by this id: "+id));
        student1.setName(student.getName());
        student1.setAddress(student.getAddress());
        student1.setAge(student.getAge());
       return studentRepository.save(student);
    }

    @CacheEvict(value = "student" ,key = "#id")
    public void deleteStudentById(Integer id) {
        studentRepository.deleteById(id);
    }
}
