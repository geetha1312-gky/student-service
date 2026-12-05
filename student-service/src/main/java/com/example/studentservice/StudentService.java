
package com.example.studentservice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students  
    public List<StudentResponseDTO> getAllStudents() {

        List<Student> students = studentRepository.findAll();

        List<StudentResponseDTO> responseList = new ArrayList<>();

        for (Student student : students) {
            responseList.add(StudentMapper.toDTO(student));
        }

        return responseList;
    }

    // Get student by ID
    public StudentResponseDTO getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));

        return StudentMapper.toDTO(student);
    }

    // Add a new student
    public StudentResponseDTO addStudent(StudentRequestDTO requestDTO) {

        Student student = StudentMapper.toEntity(requestDTO);

        Student savedStudent = studentRepository.save(student);

        return StudentMapper.toDTO(savedStudent);
    }

    // Update an existing student
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with ID: " + id));

        existingStudent.setName(requestDTO.getName());
        existingStudent.setDepartment(requestDTO.getDepartment());
        existingStudent.setAge(requestDTO.getAge());

        Student updatedStudent = studentRepository.save(existingStudent);

        return StudentMapper.toDTO(updatedStudent);
    }

    // Delete student by ID
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }

        studentRepository.deleteById(id);
    }
}
