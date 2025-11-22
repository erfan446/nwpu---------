package com.university.consult.model;

import java.time.LocalDate;

public class Student {
    private final String studentId;
    private String name;
    private Gender gender;
    private String college;
    private String phone;
    private LocalDate birthday;

    public Student(String studentId, String name, Gender gender, String college, String phone, LocalDate birthday) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.college = college;
        this.phone = phone;
        this.birthday = birthday;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public Gender getGender() { return gender; }
    public String getCollege() { return college; }
    public String getPhone() { return phone; }
    public LocalDate getBirthday() { return birthday; }

    public void setName(String name) { this.name = name; }
    public void setGender(Gender gender) { this.gender = gender; }
    public void setCollege(String college) { this.college = college; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setBirthday(LocalDate birthday) { this.birthday = birthday; }
}
