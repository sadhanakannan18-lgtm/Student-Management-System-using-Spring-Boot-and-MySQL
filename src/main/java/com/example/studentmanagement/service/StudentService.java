
package com.example.studentmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.dto.StudentRequestDTO;
import com.example.studentmanagement.dto.StudentResponseDTO;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.exception.StudentNotFoundException;


@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // READ ALL
    public List<StudentResponseDTO> getAllStudents() {

    List<Student> students = studentRepository.findAll();

    return students.stream()
            .map(this::convertToDTO)
            .toList();
}

    // READ BY ID
   public StudentResponseDTO getStudentById(Long id) {

    Student student = studentRepository.findById(id)
            .orElseThrow(() ->
                new StudentNotFoundException(
                    "Student not found with id: " + id
                )
            );

    return convertToDTO(student);
}

    // UPDATE
   public StudentResponseDTO updateStudent(
        Long id, StudentRequestDTO dto) {

    Student student = studentRepository.findById(id)
            .orElseThrow(() ->
                new StudentNotFoundException(
                    "Student not found with id: " + id
                )
            );

    student.setName(dto.getName());
    student.setEmail(dto.getEmail());
    student.setAge(dto.getAge());

    Student updatedStudent = studentRepository.save(student);

    return convertToDTO(updatedStudent);
}
    // DELETE
    public void deleteStudent(Long id) {

    Student student = studentRepository.findById(id)
            .orElseThrow(() ->
                new StudentNotFoundException(
                    "Student not found with id: " + id
                )
            );

    studentRepository.delete(student);
}
    private Student convertToEntity(StudentRequestDTO dto) {
    Student student = new Student();

    student.setName(dto.getName());
    student.setEmail(dto.getEmail());
    student.setAge(dto.getAge());

    return student;
}

private StudentResponseDTO convertToDTO(Student student) {
    return new StudentResponseDTO(
        student.getId(),
        student.getName(),
        student.getEmail(),
        student.getAge()
    );
}
public StudentResponseDTO saveStudent(StudentRequestDTO dto) {

    Student student = convertToEntity(dto);

    Student savedStudent = studentRepository.save(student);

    return convertToDTO(savedStudent);
}
}
