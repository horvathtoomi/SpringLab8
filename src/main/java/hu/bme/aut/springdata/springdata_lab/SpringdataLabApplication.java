package hu.bme.aut.springdata.springdata_lab;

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
                        "Assistant sales representative", 450_000, "abc",
                        LocalDateTime.of(2026, 1, 1,
                                8, 0, 0)),
                new Employee(null, "Cserepes Virág",
                        "HR advisor", 380_000, "abc",
                        LocalDateTime.of(2025, 5, 1,
                                8, 0, 0)),
                new Employee(null, "Nemoda Buda",
                        "Senior product manager", 850_000, "abc",
                        LocalDateTime.of(2021, 10, 15,
                                8, 0, 0))
        ).forEach(employeeRepository::save);

    }

    static void main(String[] args) {
        SpringApplication.run(SpringdataLabApplication.class, args);
    }

}
