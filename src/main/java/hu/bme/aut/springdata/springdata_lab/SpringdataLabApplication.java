package hu.bme.aut.springdata.springdata_lab;

import hu.bme.aut.springdata.springdata_lab.controller.dto.CreateEmployeeRequest;
import hu.bme.aut.springdata.springdata_lab.controller.dto.UpdateEmployeeRequest;
import hu.bme.aut.springdata.springdata_lab.entity.Employee;
import hu.bme.aut.springdata.springdata_lab.repository.EmployeeRepository;
import hu.bme.aut.springdata.springdata_lab.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.stream.Stream;

@SpringBootApplication
public class SpringdataLabApplication implements CommandLineRunner {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeService employeeService;

    @Override
    public void run(String... args) throws Exception {
        Stream.of(
                new Employee(null, "Bármi Áron",
                        "Assistant sales representative", 450_000, "12345678-1-12",
                        LocalDateTime.of(2026, 1, 1, 8, 0, 0)),
                new Employee(null, "Cserepes Virág",
                        "HR advisor", 380_000, "87654321-2-34",
                        LocalDateTime.of(2025, 5, 1, 8, 0, 0)),
                new Employee(null, "Nemoda Buda",
                        "Senior product manager", 850_000, "11223344-3-56",
                        LocalDateTime.of(2021, 10, 15, 8, 0, 0))
        ).forEach(employeeRepository::save);

        var employees = employeeService.findAll();
        employees.forEach(emp -> System.out.println("ID: " + emp.getId() + ", Név: " + emp.getName() + ", Pozíció: " + emp.getJob()));


        var createReq = new CreateEmployeeRequest("Teszt Elek", "Developer", 500_000, "99999999-9-99", LocalDateTime.now());
        var createResp = employeeService.persist(createReq);
        System.out.println("Létrehozott alkalmazott: ID=" + createResp.getId() + ", Név=" + createResp.getName());


        var updateReq = new UpdateEmployeeRequest(createResp.getId(), "Teszt Elek Jr.", "Senior Developer", 600_000, "99999999-9-99", LocalDateTime.now());
        var updateResp = employeeService.update(updateReq);
        System.out.println("Frissített alkalmazott: " + updateResp.getName() + ", Fizetés: " + updateResp.getSalary());
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringdataLabApplication.class, args);
    }

}
