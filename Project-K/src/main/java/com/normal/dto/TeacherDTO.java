package com.normal.dto;

public class TeacherDTO {

    private Long id;
    private String name;
    private String email;
    private String department;
    private Long collegeId;

    public TeacherDTO() {}

    public TeacherDTO(Long id, String name, String email, String department, Long collegeId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.collegeId = collegeId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Long getCollegeId() { return collegeId; }
    public void setCollegeId(Long collegeId) { this.collegeId = collegeId; }
}