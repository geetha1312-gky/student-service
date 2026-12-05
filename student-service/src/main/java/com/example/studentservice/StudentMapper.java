package com.example.studentservice;


import com.example.studentservice.Student;
import com.example.studentservice.StudentRequestDTO;
import com.example.studentservice.StudentResponseDTO;

public class StudentMapper {

    // DTO to Entity
    public static Student toEntity(StudentRequestDTO requestDTO) {

        Student student = new Student();

        student.setName(requestDTO.getName());
        student.setDepartment(requestDTO.getDepartment());
        student.setAge(requestDTO.getAge());

        return student;
    }

    // Entity to DTO
    public static StudentResponseDTO toDTO(Student student) {

        StudentResponseDTO responseDTO = new StudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setDepartment(student.getDepartment());
        responseDTO.setAge(student.getAge());

        return responseDTO;
    }
}