package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;

@Controller
public class ContactController {
    
    @ModelAttribute("contactForm")
    public ContactForm contactForm() {
        return new ContactForm();
    }

    @GetMapping("/contact")
    public String showContactForm() {
        return "contact/contact";
    }

    @PostMapping("/contact/register")
    public String registerContact(@Valid @ModelAttribute ContactForm contactForm, BindingResult validation) {

        if (validation.hasErrors()) {
            return "contact/contact";
        }

        return "contact/registerd";
    }
}
