package com.example.learnSpringJPA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController
{
    @Autowired
    private LaptopRepository lapRepo;
    @Autowired
    private EmployeeRepository empRepo;

    @PostMapping("/add/employee")
    public Employee addEmployee(@RequestParam String name,
                       @RequestParam int salary,
                       @RequestParam int lapId)
    {
        Employee employee = new Employee();
        employee.setName(name);
        employee.setSalary(salary);

        Laptop laptop = lapRepo.findById(lapId).get();

        employee.setLaptop(laptop);
        laptop.setEmployee(employee);

        return empRepo.save(employee);

    }
}