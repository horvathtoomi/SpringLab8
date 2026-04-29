package hu.bme.aut.springdata.springdata_lab.controller;

import hu.bme.aut.springdata.springdata_lab.controller.dto.CreateEmployeeResponse;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeToCreateEmployeeResponseMapper {
    CreateEmployeeResponse map(Employee employee);
}