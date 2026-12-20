package com.employee.controller;

import com.employee.entity.Employee;
import com.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<Employee>  createEmployee(@RequestBody Employee employee){
        Employee savedEmployee = employeeService.createEmployee(employee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id, @RequestBody Employee newEmployee) {
        Employee employee = employeeService.updateEmployee(id, newEmployee);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id) {
       String msg = employeeService.deleteEmployee(id);

       return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id){
        Employee getEmp = employeeService.getEmployeeById(id);

        return new ResponseEntity<>(getEmp, HttpStatus.FOUND);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees(){
        List<Employee> employees = employeeService.getAllEmployees();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable("department") String department) {
        List<Employee> getEmp = employeeService.getEmployeesByDepartment(department);

        return new ResponseEntity<>(getEmp, HttpStatus.OK);
    }

    @GetMapping("/salary")
    public ResponseEntity<List<Employee>> getEmployeesBySalary(@RequestParam("min") double min, @RequestParam("max") double max) {
        List<Employee> getEmp = employeeService.getEmployeesBySalaryRange(min, max);

        return new ResponseEntity<>(getEmp, HttpStatus.OK);
    }

}
