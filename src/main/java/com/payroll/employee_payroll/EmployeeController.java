package com.payroll.employee_payroll;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin
public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return repository.save(employee);
    }

    @GetMapping
    public List<Employee> getEmployees() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee updated) {
        Employee employee = getEmployee(id);

        employee.setName(updated.getName());
        employee.setDepartment(updated.getDepartment());
        employee.setDesignation(updated.getDesignation());
        employee.setBasicSalary(updated.getBasicSalary());

        return repository.save(employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        repository.delete(getEmployee(id));
        return "Employee deleted successfully!";
    }

    @GetMapping("/{id}/payslip")
    public Map<String, Object> getPayslip(@PathVariable Long id) {
        Employee e = getEmployee(id);

        Map<String, Object> payslip = new LinkedHashMap<>();
        payslip.put("Employee Name", e.getName());
        payslip.put("Department", e.getDepartment());
        payslip.put("Basic Salary", e.getBasicSalary());
        payslip.put("HRA", e.getHRA());
        payslip.put("DA", e.getDA());
        payslip.put("PF", e.getPF());
        payslip.put("Gross Salary", e.getGrossSalary());
        payslip.put("Net Salary", e.getNetSalary());

        return payslip;
    }
}