/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.web;

import com.thei.hr.entity.PaymentWarning;
import com.thei.hr.service.EnrollmentService;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

/**
 *
 * @author lauti
 */
@Named
@RequestScoped
public class WarningBean {

    @EJB
    private EnrollmentService enrollmentService;

    public List<PaymentWarning> getActiveWarnings() {
        return enrollmentService.findActiveWarnings();
    }

    public long getDaysBeforeCancellation(PaymentWarning warning) {
        LocalDate cancellationDate = warning.getTrainingEnrollment()
                .getTrainingStartDate()
                .minusDays(21);

        return ChronoUnit.DAYS.between(LocalDate.now(), cancellationDate);
    }

    public String getWarningMessage(PaymentWarning warning) {
        long days = getDaysBeforeCancellation(warning);

        if (days < 0) {
            return "Payment is overdue. The training enrollment is considered cancelled.";
        }

        return "Outstanding payment reminder. " + days
                + " day(s) remaining before cancellation.";
    }
}
