/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.thei.hr.web;

import com.thei.hr.entity.Employee;
import com.thei.hr.entity.FeePaymentRecord;
import com.thei.hr.entity.TrainingEnrollment;
import com.thei.hr.service.EnrollmentService;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;

/**
 *
 * @author lauti
 */
@Named
@SessionScoped
public class EnrollmentBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private EnrollmentService enrollmentService;

    private TrainingEnrollment enrollment = new TrainingEnrollment();
    private Employee employee = new Employee();
    private FeePaymentRecord paymentRecord = new FeePaymentRecord();

    private Long selectedEnrollmentId;
    private Long selectedEmployeeId;

    private String trainingStartDateText;
    private String paymentDateText;
    private String paymentAmountText;
    
    private TrainingEnrollment editEnrollment;
    private String editTrainingStartDateText;
    
    private Employee editEmployee;
    private FeePaymentRecord editPaymentRecord;
    private String editPaymentAmountText;
    private String editPaymentDateText;

    public String prepareCreateEnrollment() {
        enrollment = new TrainingEnrollment();
        trainingStartDateText = null;
        return "enrollmentForm?faces-redirect=true";
    }

    public String saveEnrollment() {
        LocalDate trainingStartDate = LocalDate.parse(trainingStartDateText);
        enrollment.setTrainingStartDate(trainingStartDate);

        enrollmentService.createEnrollment(enrollment);

        enrollment = new TrainingEnrollment();
        trainingStartDateText = null;

        return "enrollmentList?faces-redirect=true";
    }

    public String viewEnrollment(Long id) {
        selectedEnrollmentId = id;
        return "enrollmentDetail?faces-redirect=true";
    }

    public TrainingEnrollment getSelectedEnrollment() {
        if (selectedEnrollmentId == null) {
            return null;
        }

        return enrollmentService.findEnrollment(selectedEnrollmentId);
    }

    public List<TrainingEnrollment> getAllEnrollments() {
        return enrollmentService.findAllEnrollments();
    }

    public String prepareCreateEmployee() {
        employee = new Employee();
        return "employeeForm?faces-redirect=true";
    }

    public String saveEmployee() {
        enrollmentService.createEmployee(employee);
        employee = new Employee();

        return "employeeList?faces-redirect=true";
    }

    public List<Employee> getAllEmployees() {
        return enrollmentService.findAllEmployees();
    }

    public String addSelectedEmployeeToEnrollment() {
        if (selectedEnrollmentId != null && selectedEmployeeId != null) {
            enrollmentService.addEmployeeToEnrollment(selectedEnrollmentId, selectedEmployeeId);
        }

        selectedEmployeeId = null;

        return "enrollmentDetail?faces-redirect=true";
    }

    public String prepareAddPayment() {
        paymentRecord = new FeePaymentRecord();
        paymentDateText = LocalDate.now().toString();
        paymentAmountText = null;

        return "paymentForm?faces-redirect=true";
    }

    public String savePayment() {
        BigDecimal amount = new BigDecimal(paymentAmountText);
        LocalDate paymentDate = LocalDate.parse(paymentDateText);

        paymentRecord.setAmountPaid(amount);
        paymentRecord.setPaymentDate(paymentDate);

        enrollmentService.addPaymentRecord(selectedEnrollmentId, paymentRecord);

        paymentRecord = new FeePaymentRecord();
        paymentAmountText = null;
        paymentDateText = null;

        return "enrollmentDetail?faces-redirect=true";
    }

    public String markFullyPaid() {
        if (selectedEnrollmentId != null) {
            enrollmentService.markFullyPaid(selectedEnrollmentId);
        }

        return "enrollmentDetail?faces-redirect=true";
    }
    
    public String goToEmployeeList() {
        return "employeeList?faces-redirect=true";
    }

    public String goToWelcome() {
        return "welcome?faces-redirect=true";
    }

    public String goToEnrollmentList() {
        return "enrollmentList?faces-redirect=true";
    }

    public String goToEnrollmentDetail() {
        return "enrollmentDetail?faces-redirect=true";
    }
    
    public String prepareEditEnrollment(Long id) {
    TrainingEnrollment selected = enrollmentService.findEnrollment(id);

    if (selected == null) {
        return "enrollmentList?faces-redirect=true";
    }

    editEnrollment = selected;
    editTrainingStartDateText = selected.getTrainingStartDate().toString();

    return "enrollmentEdit?faces-redirect=true";
    }

    public String updateEnrollment() {
        LocalDate trainingStartDate = LocalDate.parse(editTrainingStartDateText);
        editEnrollment.setTrainingStartDate(trainingStartDate);

        enrollmentService.updateEnrollment(editEnrollment);

        selectedEnrollmentId = editEnrollment.getId();

        return "enrollmentDetail?faces-redirect=true";
    }
    
    public String prepareEditEmployee(Long employeeId) {
        editEmployee = enrollmentService.findEmployee(employeeId);

        if (editEmployee == null) {
            return "enrollmentDetail?faces-redirect=true";
        }

        return "employeeEdit?faces-redirect=true";
    }

    public String updateEmployee() {
        enrollmentService.updateEmployee(editEmployee);
        editEmployee = null;

        return "employeeList?faces-redirect=true";
    }
    
    public String prepareEditPayment(Long paymentId) {
        editPaymentRecord = enrollmentService.findPaymentRecord(paymentId);

        if (editPaymentRecord == null) {
            return "enrollmentDetail?faces-redirect=true";
        }

        editPaymentAmountText = editPaymentRecord.getAmountPaid().toString();
        editPaymentDateText = editPaymentRecord.getPaymentDate().toString();

        return "paymentEdit?faces-redirect=true";
    }

    public String updatePayment() {
        BigDecimal amount = new BigDecimal(editPaymentAmountText);
        LocalDate paymentDate = LocalDate.parse(editPaymentDateText);

        editPaymentRecord.setAmountPaid(amount);
        editPaymentRecord.setPaymentDate(paymentDate);

        enrollmentService.updatePaymentRecord(editPaymentRecord);

        editPaymentRecord = null;
        editPaymentAmountText = null;
        editPaymentDateText = null;

        return "enrollmentDetail?faces-redirect=true";
    }

    public TrainingEnrollment getEnrollment() {
        return enrollment;
    }

    public void setEnrollment(TrainingEnrollment enrollment) {
        this.enrollment = enrollment;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public FeePaymentRecord getPaymentRecord() {
        return paymentRecord;
    }

    public void setPaymentRecord(FeePaymentRecord paymentRecord) {
        this.paymentRecord = paymentRecord;
    }

    public Long getSelectedEnrollmentId() {
        return selectedEnrollmentId;
    }

    public void setSelectedEnrollmentId(Long selectedEnrollmentId) {
        this.selectedEnrollmentId = selectedEnrollmentId;
    }

    public Long getSelectedEmployeeId() {
        return selectedEmployeeId;
    }

    public void setSelectedEmployeeId(Long selectedEmployeeId) {
        this.selectedEmployeeId = selectedEmployeeId;
    }

    public String getTrainingStartDateText() {
        return trainingStartDateText;
    }

    public void setTrainingStartDateText(String trainingStartDateText) {
        this.trainingStartDateText = trainingStartDateText;
    }

    public String getPaymentDateText() {
        return paymentDateText;
    }

    public void setPaymentDateText(String paymentDateText) {
        this.paymentDateText = paymentDateText;
    }

    public String getPaymentAmountText() {
        return paymentAmountText;
    }

    public void setPaymentAmountText(String paymentAmountText) {
        this.paymentAmountText = paymentAmountText;
    }
    
    public TrainingEnrollment getEditEnrollment() {
    return editEnrollment;
    }

    public void setEditEnrollment(TrainingEnrollment editEnrollment) {
        this.editEnrollment = editEnrollment;
    }

    public String getEditTrainingStartDateText() {
        return editTrainingStartDateText;
    }

    public void setEditTrainingStartDateText(String editTrainingStartDateText) {
        this.editTrainingStartDateText = editTrainingStartDateText;
    }
    
    public Employee getEditEmployee() {
        return editEmployee;
    }

    public void setEditEmployee(Employee editEmployee) {
        this.editEmployee = editEmployee;
    }

    public FeePaymentRecord getEditPaymentRecord() {
        return editPaymentRecord;
    }

    public void setEditPaymentRecord(FeePaymentRecord editPaymentRecord) {
        this.editPaymentRecord = editPaymentRecord;
    }

    public String getEditPaymentAmountText() {
        return editPaymentAmountText;
    }

    public void setEditPaymentAmountText(String editPaymentAmountText) {
        this.editPaymentAmountText = editPaymentAmountText;
    }

    public String getEditPaymentDateText() {
        return editPaymentDateText;
    }

    public void setEditPaymentDateText(String editPaymentDateText) {
        this.editPaymentDateText = editPaymentDateText;
    }
}
