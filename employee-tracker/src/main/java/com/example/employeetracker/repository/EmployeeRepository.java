package com.example.employeetracker.repository;

import com.example.employeetracker.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrProjectNameContainingIgnoreCase(
            String firstName, String lastName, String projectName);
}
