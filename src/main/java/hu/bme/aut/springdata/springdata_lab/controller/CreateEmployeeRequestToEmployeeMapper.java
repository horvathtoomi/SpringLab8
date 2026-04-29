package hu.bme.aut.springdata.springdata_lab.controller;

import hu.bme.aut.springdata.springdata_lab.controller.dto.CreateEmployeeRequest;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CreateEmployeeRequestToEmployeeMapper {
    Employee map(CreateEmployeeRequest req);
}