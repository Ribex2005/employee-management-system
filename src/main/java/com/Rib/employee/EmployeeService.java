package com.Rib.employee;

import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class EmployeeService {

    private final Map<Integer, Employee> employeeMap = new HashMap<>();

    // Add employee
    public String addEmployee(Employee employee) {
        employeeMap.put(employee.getId(), employee);
        return "Employee added";
    }

    // Get all employees
    public Collection<Employee> getAllEmployees() {
        return employeeMap.values();
    }

    // Update employee
    public String updateEmployee(int id, Employee employee) {

        if (employeeMap.containsKey(id)) {
            employeeMap.put(id, employee);
            return "Employee updated";
        }

        return "Employee not found";
    }

    // Delete employee
    public String deleteEmployee(int id) {

        if (employeeMap.containsKey(id)) {
            employeeMap.remove(id);
            return "Employee deleted";
        }

        return "Employee not found";
    }
}