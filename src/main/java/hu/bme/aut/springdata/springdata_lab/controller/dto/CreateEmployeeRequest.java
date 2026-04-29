package hu.bme.aut.springdata.springdata_lab.controller.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

public class CreateEmployeeRequest {
    @NotNull
    @NotEmpty
    @NotBlank
    @Length(min = 5)
    private String name;

    @NotNull
    @NotEmpty
    @NotBlank
    private String job;

    @Min(0)
    private int salary;

    @Pattern(regexp = "[0-9]{8}-[0-9]{1}-[0-9]{2}")
    private String taxId;
    private LocalDateTime workStart;


    public CreateEmployeeRequest(String name, String job, int salary, String taxId, LocalDateTime workStart) {
        this.name = name;
        this.job = job;
        this.salary = salary;
        this.taxId = taxId;
        this.workStart = workStart;
    }

    public CreateEmployeeRequest(){}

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

    public LocalDateTime getWorkStart() {
        return workStart;
    }

    public void setWorkStart(LocalDateTime workStart) {
        this.workStart = workStart;
    }


}