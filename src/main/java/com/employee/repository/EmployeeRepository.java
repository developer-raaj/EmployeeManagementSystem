package com.employee.repository;

import com.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Get Employees By Department
    List<Employee> findByDepartmentIgnoreCase(String department);

    // Get Employees Within Salary Range
    List<Employee> findBySalaryBetween(double min, double max);
}
