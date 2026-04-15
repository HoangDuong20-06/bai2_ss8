package org.restaurant.bai2_ss8.controller;

import jakarta.validation.Valid;
import org.restaurant.bai2_ss8.dto.EmployeeDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/hr")
public class EmployeeController {
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee-form";
    }
    @PostMapping("/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "employee-form";
        }
        System.out.println("Saved: " + employee.getName());

        return "redirect:/hr/success";
    }
    @GetMapping("/success")
    public String success() {
        return "success";
    }
}
