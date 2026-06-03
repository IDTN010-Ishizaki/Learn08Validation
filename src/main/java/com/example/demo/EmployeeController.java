package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("employeeForm", new EmployeeForm());
        return "employees/register";
    }

    @PostMapping("/register")
    public String registerSubmit(@Valid @ModelAttribute EmployeeForm employeeForm, BindingResult employeeResult, Model model) {

        if (employeeResult.hasErrors()) {
            employeeResult.getFieldErrors().forEach(System.out::println);
            return "employees/register";
        }

        model.addAttribute("message", "登録が完了しました");

        return "employees/success";
    }

}
