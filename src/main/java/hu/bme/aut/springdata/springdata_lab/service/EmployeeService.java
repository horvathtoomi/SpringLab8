package hu.bme.aut.springdata.springdata_lab.service;

import hu.bme.aut.springdata.springdata_lab.controller.*;
import hu.bme.aut.springdata.springdata_lab.controller.dto.*;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import hu.bme.aut.springdata.springdata_lab.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private CreateEmployeeRequestToEmployeeMapper createEmployeeRequestToEmployeeMapper;

    @Autowired
    private EmployeeToCreateEmployeeResponseMapper employeeToCreateEmployeeResponseMapper;

    @Autowired
    private EmployeeToGetEmployeeResponseMapper employeeToGetEmployeeResponseMapper;
    @Autowired

    private UpdateEmployeeRequestToEmployeeMapper updateEmployeeRequestToEmployeeMapper;

    @Autowired
    private EmployeeToUpdateEmployeeResponseMapper employeeToUpdateEmployeeResponseMapper;

    public CreateEmployeeResponse persist(CreateEmployeeRequest req) {
        var entity = createEmployeeRequestToEmployeeMapper.map(req);
        var saved = employeeRepository.save(entity);
        var resp = employeeToCreateEmployeeResponseMapper.map(saved);
        return resp;
    }

    public List<GetEmployeeResponse> findAll() {
        return employeeRepository.findAll().stream()
                .map(employeeToGetEmployeeResponseMapper::map)
                .toList();
    }

    public Optional<GetEmployeeResponse> findById(Long id) {
        return employeeRepository.findById(id)
                .map(employeeToGetEmployeeResponseMapper::map);
    }

    public UpdateEmployeeResponse update(UpdateEmployeeRequest req) {
        var entity = updateEmployeeRequestToEmployeeMapper.map(req);
        if (entity.getId() == null) throw new IllegalStateException("Employee id is missing.");
        var saved = employeeRepository.save(entity);
        return employeeToUpdateEmployeeResponseMapper.map(saved);
    }

    public Optional<Employee> findById(long id) {
        return employeeRepository.findById(id);
    }

    public Employee persist(Employee employee) {
        employee.setId(null);
        return employeeRepository.save(employee);
    }

    public Employee update(Employee employee) {
        if (employee.getId() == null)
            throw new IllegalStateException("Employee id is missing.");
        return employeeRepository.save(employee);
    }

    public void remove(Long id) {
        employeeRepository.deleteById(id);
    }


    @Transactional
    public void promoteById(Long id) {
        employeeRepository.promoteSalaryById(id);
        employeeRepository.promoteJobTitle(id);
    }

}
