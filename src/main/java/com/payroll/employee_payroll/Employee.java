package com.payroll.employee_payroll;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String department;
    private String designation;
    private double basicSalary;

    public Employee() {}

    public Employee(String name, String department,
                    String designation, double basicSalary) {
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public double getBasicSalary() { return basicSalary; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setBasicSalary(double salary) { this.basicSalary = salary; }

    public double getHRA() { return basicSalary * 0.20; }
    public double getDA() { return basicSalary * 0.10; }
    public double getPF() { return basicSalary * 0.12; }

    public double getGrossSalary() {
        return basicSalary + getHRA() + getDA();
    }

    public double getNetSalary() {
        return getGrossSalary() - getPF();
    }
}