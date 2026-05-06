/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.service;

import com.thei.hr.entity.Employee;
import com.thei.hr.entity.FeePaymentRecord;
import com.thei.hr.entity.PaymentWarning;
import com.thei.hr.entity.TrainingEnrollment;
import java.util.List;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author lauti
 */
@Stateless
public class EnrollmentService {

    @PersistenceContext(unitName = "DIT5307PU")
    private EntityManager em;

    @EJB
    private PaymentTimerService paymentTimerService;

    public void createEnrollment(TrainingEnrollment enrollment) {
        em.persist(enrollment);
        em.flush();

        paymentTimerService.createReminderTimer(
                enrollment.getId(),
                enrollment.getTrainingStartDate()
        );
    }

    public TrainingEnrollment updateEnrollment(TrainingEnrollment enrollment) {
        TrainingEnrollment managedEnrollment = em.merge(enrollment);

        paymentTimerService.createReminderTimer(
                managedEnrollment.getId(),
                managedEnrollment.getTrainingStartDate()
        );

        return managedEnrollment;
    }

    public TrainingEnrollment findEnrollment(Long id) {
        TrainingEnrollment enrollment = em.find(TrainingEnrollment.class, id);

        if (enrollment != null) {
            enrollment.getEmployees().size();
            enrollment.getPaymentRecords().size();
            enrollment.getWarnings().size();
        }

        return enrollment;
    }

    public List<TrainingEnrollment> findAllEnrollments() {
        return em.createQuery(
                "SELECT e FROM TrainingEnrollment e " +
                "ORDER BY e.trainingStartDate",
                TrainingEnrollment.class)
                .getResultList();
    }

    public void createEmployee(Employee employee) {
        em.persist(employee);
    }

    public Employee findEmployee(Long id) {
        return em.find(Employee.class, id);
    }

    public List<Employee> findAllEmployees() {
        return em.createQuery(
                "SELECT e FROM Employee e " +
                "ORDER BY e.lastName, e.firstName",
                Employee.class)
                .getResultList();
    }

    public void addEmployeeToEnrollment(Long enrollmentId, Long employeeId) {
        TrainingEnrollment enrollment = em.find(TrainingEnrollment.class, enrollmentId);
        Employee employee = em.find(Employee.class, employeeId);

        if (enrollment == null || employee == null) {
            return;
        }

        boolean alreadyAdded = false;

        for (int i = 0; i < enrollment.getEmployees().size(); i++) {
            Employee existingEmployee = enrollment.getEmployees().get(i);

            if (existingEmployee.getId().equals(employee.getId())) {
                alreadyAdded = true;
                break;
            }
        }

        if (!alreadyAdded) {
            enrollment.getEmployees().add(employee);
            em.merge(enrollment);
        }
    }

    public void addPaymentRecord(Long enrollmentId, FeePaymentRecord paymentRecord) {
        TrainingEnrollment enrollment = em.find(TrainingEnrollment.class, enrollmentId);

        if (enrollment == null) {
            return;
        }

        paymentRecord.setTrainingEnrollment(enrollment);
        enrollment.getPaymentRecords().add(paymentRecord);

        em.persist(paymentRecord);
        em.merge(enrollment);
    }
    
        public void updateEmployee(Employee employee) {
    em.merge(employee);
    }

    public FeePaymentRecord findPaymentRecord(Long id) {
        return em.find(FeePaymentRecord.class, id);
    }

    public void updatePaymentRecord(FeePaymentRecord paymentRecord) {
        em.merge(paymentRecord);
    }

    public List<FeePaymentRecord> findPaymentsByEnrollment(Long enrollmentId) {
        return em.createQuery(
                "SELECT p FROM FeePaymentRecord p " +
                "WHERE p.trainingEnrollment.id = :id " +
                "ORDER BY p.paymentDate",
                FeePaymentRecord.class)
                .setParameter("id", enrollmentId)
                .getResultList();
    }

    public List<PaymentWarning> findActiveWarnings() {
        return em.createQuery(
                "SELECT w FROM PaymentWarning w " +
                "WHERE w.active = true " +
                "ORDER BY w.trainingEnrollment.trainingStartDate ASC",
                PaymentWarning.class)
                .getResultList();
    }

    public void markFullyPaid(Long enrollmentId) {
        TrainingEnrollment enrollment = em.find(TrainingEnrollment.class, enrollmentId);

        if (enrollment == null) {
            return;
        }

        enrollment.setFullyPaid(true);
        enrollment.setPaymentOverdue(false);

        List<PaymentWarning> warnings = em.createQuery(
                "SELECT w FROM PaymentWarning w " +
                "WHERE w.trainingEnrollment.id = :id AND w.active = true",
                PaymentWarning.class)
                .setParameter("id", enrollmentId)
                .getResultList();

        for (int i = 0; i < warnings.size(); i++) {
            PaymentWarning warning = warnings.get(i);
            warning.setActive(false);
            em.merge(warning);
        }

        em.merge(enrollment);
    }
    

}


