/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 *
 * @author lauti
 */
@Entity
@Table(name = "FEE_PAYMENT_RECORD")
public class FeePaymentRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @DecimalMin("0.01")
    @Column(name = "AMOUNT_PAID", nullable = false)
    private BigDecimal amountPaid;

    @NotNull
    @Column(name = "PAYMENT_DATE", nullable = false)
    private LocalDate paymentDate;

    @ManyToOne
    @JoinColumn(name = "ENROLLMENT_ID")
    private TrainingEnrollment trainingEnrollment;

    public FeePaymentRecord() {
        this.paymentDate = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public TrainingEnrollment getTrainingEnrollment() {
        return trainingEnrollment;
    }

    public void setTrainingEnrollment(TrainingEnrollment trainingEnrollment) {
        this.trainingEnrollment = trainingEnrollment;
    }
}
