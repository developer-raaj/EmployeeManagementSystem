package com.employee.service;

import com.employee.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    Employee updateEmployee(Long id, Employee newEmployee);

    String deleteEmployee(Long id);

    Employee getEmployeeById(Long id);

    List<Employee> getAllEmployees();

    List<Employee> getEmployeesByDepartment(String department);

    List<Employee> getEmployeesBySalaryRange(double min, double max);
}
