/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.entity;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.*;
import javax.validation.constraints.NotNull;

/**
 *
 * @author lauti
 */
@Entity
@Table(name = "PAYMENT_WARNING")
public class PaymentWarning implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "CREATED_DATE", nullable = false)
    private LocalDate createdDate;

    @Column(name = "ACTIVE")
    private boolean active;

    @ManyToOne
    @JoinColumn(name = "ENROLLMENT_ID")
    private TrainingEnrollment trainingEnrollment;

    public PaymentWarning() {
        this.createdDate = LocalDate.now();
        this.active = true;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public TrainingEnrollment getTrainingEnrollment() {
        return trainingEnrollment;
    }

    public void setTrainingEnrollment(TrainingEnrollment trainingEnrollment) {
        this.trainingEnrollment = trainingEnrollment;
    }
}
