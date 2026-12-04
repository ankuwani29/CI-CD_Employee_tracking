package com.example.employeetracker.controller;

import com.example.employeetracker.model.Employee;
import com.example.employeetracker.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/employees";
    }

    // List + search
    @GetMapping("/employees")
    public String list(@RequestParam(required = false) String keyword, Model model) {
        List<Employee> employees;
        if (keyword != null && !keyword.isBlank()) {
            String k = keyword.trim();
            employees = repository
                    .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrProjectNameContainingIgnoreCase(k, k, k);
        } else {
            employees = repository.findAll();
        }
        model.addAttribute("employees", employees);
        model.addAttribute("keyword", keyword);
        return "employees";
    }

    // Add form
    @GetMapping("/employees/new")
    public String newForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("title", "Add new employee");
        return "employee-form";
    }

    // Edit form
    @GetMapping("/employees/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return repository.findById(id).map(e -> {
            model.addAttribute("employee", e);
            model.addAttribute("title", "Edit employee #" + id);
            return "employee-form";
        }).orElseGet(() -> {
            ra.addFlashAttribute("error", "Employee not found.");
            return "redirect:/employees";
        });
    }

    // Create or update
    @PostMapping("/employees/save")
    public String save(@Valid @ModelAttribute("employee") Employee employee,
                       BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("title", employee.getId() == null ? "Add new employee" : "Edit employee #" + employee.getId());
            return "employee-form";
        }
        boolean isNew = employee.getId() == null;
        repository.save(employee);
        ra.addFlashAttribute("message", isNew ? "Employee added." : "Employee updated.");
        return "redirect:/employees";
    }

    // Delete
    @PostMapping("/employees/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            ra.addFlashAttribute("message", "Employee deleted.");
        } else {
            ra.addFlashAttribute("error", "Employee not found.");
        }
        return "redirect:/employees";
    }
}
