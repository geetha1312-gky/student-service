package com.example.studentservice;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StudentRequestDTO {
	@NotBlank(message = "Student name is required")
	 @Size(min = 3, max = 30, message = "Name must contain 3 to 30 characters")
    private String name;
	@NotBlank(message = "Department is required")
    private String department;
    @NotNull(message = "Age is required")
    private Integer age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}