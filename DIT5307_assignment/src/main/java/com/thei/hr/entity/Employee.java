/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 *
 * @author lauti
 */
@Entity
@Table(name = "EMPLOYEE")
public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "LAST_NAME", nullable = false, length = 50)
    private String lastName;

    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "FIRST_NAME", nullable = false, length = 50)
    private String firstName;

    @NotNull
    @Pattern(regexp = "MR|MS|MRS|DR")
    @Column(name = "TITLE", nullable = false, length = 5)
    private String title;

    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "EMPLOYEE_NO", nullable = false, unique = true, length = 20)
    private String employeeNo;

    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "DEPARTMENT", nullable = false, length = 100)
    private String department;

    @NotNull
    @Pattern(regexp = "^[0-9]{8}$")
    @Column(name = "MOBILE_PHONE", nullable = false, length = 8)
    private String mobilePhone;

    @NotNull
    @Email
    @Column(name = "EMAIL", nullable = false, length = 100)
    private String email;

    @NotNull
    @Size(min = 8, max = 10)
    @Column(name = "HKID", nullable = false, length = 10)
    private String hkid;

    @ManyToMany(mappedBy = "employees")
    private List<TrainingEnrollment> enrollments = new ArrayList<>();

    public Employee() {
    }

    public Long getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getMobilePhone() {
        return mobilePhone;
    }

    public void setMobilePhone(String mobilePhone) {
        this.mobilePhone = mobilePhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getHkid() {
        return hkid;
    }

    public void setHkid(String hkid) {
        this.hkid = hkid;
    }

    public List<TrainingEnrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<TrainingEnrollment> enrollments) {
        this.enrollments = enrollments;
    }
}