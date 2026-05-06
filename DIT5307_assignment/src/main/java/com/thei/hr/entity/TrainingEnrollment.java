/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 *
 * @author lauti
 */
@Entity
@Table(name = "TRAINING_ENROLLMENT")
public class TrainingEnrollment implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "PROGRAM_NAME", nullable = false, length = 100)
    private String programName;

    @NotNull
    @Size(min = 1, max = 500)
    @Column(name = "PROGRAM_DESCRIPTION", nullable = false, length = 500)
    private String programDescription;

    @NotNull
    @Column(name = "ENROLLMENT_DATE", nullable = false)
    private LocalDate enrollmentDate;

    @NotNull
    @Column(name = "TRAINING_START_DATE", nullable = false)
    private LocalDate trainingStartDate;

    @NotNull
    @DecimalMin("0.0")
    @Column(name = "TOTAL_TRAINING_FEE", nullable = false)
    private BigDecimal totalTrainingFee;

    @Column(name = "PAYMENT_OVERDUE")
    private boolean paymentOverdue;

    @Column(name = "FULLY_PAID")
    private boolean fullyPaid;

    @ManyToMany
    @JoinTable(
        name = "ENROLLMENT_EMPLOYEE",
        joinColumns = @JoinColumn(name = "ENROLLMENT_ID"),
        inverseJoinColumns = @JoinColumn(name = "EMPLOYEE_ID")
    )
    private List<Employee> employees = new ArrayList<>();

    @OneToMany(mappedBy = "trainingEnrollment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FeePaymentRecord> paymentRecords = new ArrayList<>();

    @OneToMany(mappedBy = "trainingEnrollment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PaymentWarning> warnings = new ArrayList<>();

    public TrainingEnrollment() {
        this.enrollmentDate = LocalDate.now();
        this.paymentOverdue = false;
        this.fullyPaid = false;
    }

    public Long getId() {
        return id;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public String getProgramDescription() {
        return programDescription;
    }

    public void setProgramDescription(String programDescription) {
        this.programDescription = programDescription;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public LocalDate getTrainingStartDate() {
        return trainingStartDate;
    }

    public void setTrainingStartDate(LocalDate trainingStartDate) {
        this.trainingStartDate = trainingStartDate;
    }

    public BigDecimal getTotalTrainingFee() {
        return totalTrainingFee;
    }

    public void setTotalTrainingFee(BigDecimal totalTrainingFee) {
        this.totalTrainingFee = totalTrainingFee;
    }

    public boolean isPaymentOverdue() {
        return paymentOverdue;
    }

    public void setPaymentOverdue(boolean paymentOverdue) {
        this.paymentOverdue = paymentOverdue;
    }

    public boolean isFullyPaid() {
        return fullyPaid;
    }

    public void setFullyPaid(boolean fullyPaid) {
        this.fullyPaid = fullyPaid;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<FeePaymentRecord> getPaymentRecords() {
        return paymentRecords;
    }

    public void setPaymentRecords(List<FeePaymentRecord> paymentRecords) {
        this.paymentRecords = paymentRecords;
    }

    public List<PaymentWarning> getWarnings() {
        return warnings;
    }

    public void setWarnings(List<PaymentWarning> warnings) {
        this.warnings = warnings;
    }
}
