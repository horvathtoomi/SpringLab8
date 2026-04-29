package hu.bme.aut.springdata.springdata_lab.controller;

import hu.bme.aut.springdata.springdata_lab.controller.dto.*;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import hu.bme.aut.springdata.springdata_lab.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public List<GetEmployeeResponse> findAll() {
        return employeeService.findAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<GetEmployeeResponse> findById(@PathVariable Long id) {
        return ResponseEntity.of(employeeService.findById(id));
    }

    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return employeeService.persist(employee);
    }

    @PostMapping
    public CreateEmployeeResponse create(@RequestBody @Valid CreateEmployeeRequest req) {
        return employeeService.persist(req);
    }

    @PutMapping
    public ResponseEntity<UpdateEmployeeResponse> update(@RequestBody @Valid UpdateEmployeeRequest req) {
        try {
            var updated = employeeService.update(req);
            return ResponseEntity.ok(updated);
        } catch (IllegalStateException ex) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.remove(id);
        return ResponseEntity.noContent().build();
    }
}