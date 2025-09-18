package com.example.employeemanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepo;

    public EmployeeController(EmployeeRepository employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    // READ - Hiển thị danh sách
    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeRepo.findAll());
        return "index";
    }

    
    // CREATE - Form thêm mới
@GetMapping("/new")
public String showAddForm(Model model) {
    model.addAttribute("employee", new Employee());
    return "form";
}


    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {
        employeeRepo.save(employee);
        return "redirect:/employees";
    }

    // UPDATE - Form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Employee employee = employeeRepo.findById(id).orElseThrow();
        model.addAttribute("employee", employee);
        return "form";
    }

    // TOGGLE - Thay đổi trạng thái
    @GetMapping("/status/{id}")
    public String toggleStatus(@PathVariable("id") Integer id) {
        Employee employee = employeeRepo.findById(id).orElseThrow();
        employee.setStatus(!employee.isStatus());
        employeeRepo.save(employee);
        return "redirect:/employees";
    }

    // DELETE - Xóa nhân viên
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable("id") Integer id) {
        employeeRepo.deleteById(id);
        return "redirect:/employees";
    }



}
