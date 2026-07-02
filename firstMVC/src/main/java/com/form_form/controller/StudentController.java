package com.form_form.controller;

import com.form_form.entity.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;

@Controller
public class StudentController {

    @RequestMapping("/studentForm")
    public String showForm(Model model){
        System.out.println("hibi");
        model.addAttribute("student", new Student());
        return "student_form";
    }

    @RequestMapping("/processStuForm")
    public String processForm(
            @Valid @ModelAttribute ("student")  Student student,
            BindingResult result
    ){
        System.out.println("processform");
        if(result.hasErrors()){
            return "student_form";
        }
        return "student_confirmation";
    }
}
