package hu.bme.aut.springdata.springdata_lab.controller.dto;

import java.time.LocalDateTime;

public class CreateEmployeeResponse {

    private Long id;
    private String name;
    private String job;
    private int salary;
    private String taxId;
    private LocalDateTime workStart;

    public CreateEmployeeResponse(){}

    public CreateEmployeeResponse(Long id, String name, String job, int salary, String taxId, LocalDateTime workStart) {
        this.id = id;
        this.name = name;
        this.job = job;
        this.salary = salary;
        this.taxId = taxId;
        this.workStart = workStart;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getWorkStart() {
        return workStart;
    }

    public void setWorkStart(LocalDateTime workStart) {
        this.workStart = workStart;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

}