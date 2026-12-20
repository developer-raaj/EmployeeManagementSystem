package com.employee.serviceimpl;

import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;
import com.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employee createEmployee(Employee employee) {
        Employee saveEmp = employeeRepository.save(employee);
        return saveEmp;
    }

    @Override
    public Employee updateEmployee(Long id, Employee newEmployee) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Enter valid ID"));

        existingEmployee.setName(newEmployee.getName());
        existingEmployee.setEmail(newEmployee.getEmail());
        existingEmployee.setDepartment(newEmployee.getDepartment());
        existingEmployee.setDesignation(newEmployee.getDesignation());
        existingEmployee.setExperience(newEmployee.getExperience());
        existingEmployee.setJoiningDate(newEmployee.getJoiningDate());
        existingEmployee.setSalary(newEmployee.getSalary());

        Employee updateEmp = employeeRepository.save(existingEmployee);

        return updateEmp;
    }

    @Override
    public String deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
        String msg = "Employee deleted successfully with Id: "+id;
        return msg;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        Employee getEmp = employeeRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Enter valid Id"));
        return getEmp;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> getAllEmp =  employeeRepository.findAll();
        return getAllEmp;
    }

    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        List<Employee> getEmp = employeeRepository.findByDepartmentIgnoreCase(department);

        return getEmp;
    }

    @Override
    public List<Employee> getEmployeesBySalaryRange(double min, double max) {
        if(min < 0 || max < 0 || min > max){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid salary Range");
        }

        List<Employee> getEmp = employeeRepository.findBySalaryBetween(min, max);

        return getEmp;
    }
}
