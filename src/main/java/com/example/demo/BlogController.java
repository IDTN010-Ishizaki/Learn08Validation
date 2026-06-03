package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class BlogController {


    @ModelAttribute("blogForm")
    public BlogForm blogForm() {
        return new BlogForm();
    }

    @GetMapping("/blog/post")
    public String showPostForm() {
        return "blog/post";
    }

    @PostMapping("/blog/post")
    public String submitPost(@Valid @ModelAttribute("blogForm") BlogForm blogForm, BindingResult blogResult, Model model) {     
        
        if (blogResult.hasErrors()) {
            return "blog/post";
        }

        model.addAttribute("success", true);

        return "blog/post";
    }
}
