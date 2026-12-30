
package com.Rib.employee;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add employee
    public String addEmployee(Employee employee) {
        repository.save(employee);
        return "Employee added successfully";
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Update employee
    public String updateEmployee(int id, Employee employee) {

        if (repository.existsById(id)) {

            employee.setId(id);
            repository.save(employee);

            return "Employee updated successfully";
        }

        return "Employee not found";
    }

    // Delete employee
    public String deleteEmployee(int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Employee deleted successfully";
        }

        return "Employee not found";
    }
}
