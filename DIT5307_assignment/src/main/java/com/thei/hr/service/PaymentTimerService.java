/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.service;

import com.thei.hr.entity.PaymentWarning;
import com.thei.hr.entity.TrainingEnrollment;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.Timeout;
import javax.ejb.Timer;
import javax.ejb.TimerConfig;
import javax.ejb.TimerService;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author lauti
 */
@Stateless
public class PaymentTimerService {

    @Resource
    private TimerService timerService;

    @PersistenceContext(unitName = "DIT5307PU")
    private EntityManager em;

    public void createReminderTimer(Long enrollmentId, LocalDate trainingStartDate) {
        for (Timer existingTimer : timerService.getTimers()) {
            Object info = existingTimer.getInfo();

            if (info instanceof Long && info.equals(enrollmentId)) {
                existingTimer.cancel();
            }
        }

        LocalDate reminderDate = trainingStartDate.minusDays(30);

        Date timerDate = Date.from(
                reminderDate.atStartOfDay(ZoneId.systemDefault()).toInstant()
        );

        Date now = new Date();

        if (timerDate.before(now)) {
            timerDate = new Date(System.currentTimeMillis() + 10000);
        }

        TimerConfig config = new TimerConfig();
        config.setInfo(enrollmentId);
        config.setPersistent(true);

        timerService.createSingleActionTimer(timerDate, config);
    }

    public void cancelReminderTimer(Long enrollmentId) {
        for (Timer existingTimer : timerService.getTimers()) {
            Object info = existingTimer.getInfo();

            if (info instanceof Long && info.equals(enrollmentId)) {
                existingTimer.cancel();
            }
        }
    }

    @Timeout
    public void handleTimerTimeout(Timer timer) {
        Long enrollmentId = (Long) timer.getInfo();

        TrainingEnrollment enrollment = em.find(TrainingEnrollment.class, enrollmentId);

        if (enrollment == null) {
            return;
        }

        if (enrollment.isFullyPaid()) {
            return;
        }

        List<PaymentWarning> existingWarnings = em.createQuery(
                "SELECT w FROM PaymentWarning w " +
                "WHERE w.trainingEnrollment.id = :id AND w.active = true",
                PaymentWarning.class)
                .setParameter("id", enrollmentId)
                .getResultList();

        if (!existingWarnings.isEmpty()) {
            enrollment.setPaymentOverdue(true);
            return;
        }

        PaymentWarning warning = new PaymentWarning();
        warning.setTrainingEnrollment(enrollment);

        enrollment.setPaymentOverdue(true);
        enrollment.getWarnings().add(warning);

        em.persist(warning);
        em.merge(enrollment);
    }
}
