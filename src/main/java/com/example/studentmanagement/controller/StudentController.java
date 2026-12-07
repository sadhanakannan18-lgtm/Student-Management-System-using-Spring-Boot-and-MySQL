
package com.example.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.studentmanagement.dto.StudentRequestDTO;
import com.example.studentmanagement.dto.StudentResponseDTO;

import com.example.studentmanagement.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE - DTO
    @PostMapping
    public StudentResponseDTO addStudent(
            @Valid @RequestBody StudentRequestDTO dto) {
        return studentService.saveStudent(dto);
    }

    // READ ALL
    @GetMapping
public List<StudentResponseDTO> getAllStudents() {
    return studentService.getAllStudents();
}

    // READ BY ID
   @GetMapping("/{id}")
public StudentResponseDTO getStudentById(@PathVariable Long id) {
    return studentService.getStudentById(id);
}

    // UPDATE
   @PutMapping("/{id}")
public StudentResponseDTO updateStudent(
        @PathVariable Long id,
        @Valid @RequestBody StudentRequestDTO dto) {

    return studentService.updateStudent(id, dto);
}

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}
