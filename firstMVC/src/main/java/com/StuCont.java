package com;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/stu")
public class StuCont {


    @RequestMapping("/demo")
    public String demo(){
        return  "demo";
    }


    @RequestMapping("/form")
    @GetMapping
    public String addStudent(){
        return  "form";
    }

//    @RequestMapping("/processForm")
//    public String processForm(HttpServletRequest request, Model model){
//
////        read request paramater from the jsp page
//        String firstName = request.getParameter("firstName");
//        String lastName = request.getParameter("lastName");
//        String mobile= request.getParameter("mobile");
//
//
////        convort that name to capital l
//        firstName= firstName.toUpperCase();
//        lastName= lastName.toUpperCase();
//
////        create some extra message
//        String newOne= "Hi "+firstName;
//        String mobile1="+1 "+ mobile;
//
////        add message or data to model
//        model.addAttribute("fName",newOne);
//        model.addAttribute("lName",lastName);
//        model.addAttribute("mobile",mobile1);
//
//        return  "viewFormData";
//    }

    @RequestMapping("/processForm")
    public String processForm(
            @RequestParam ("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("mobile") String mobile,
            Model model
    ){
        firstName = firstName.toUpperCase();
        firstName = "Studnet "+firstName;
        lastName = lastName.toUpperCase();
        mobile = "+1 "+mobile;

        model.addAttribute("fName",firstName);
        model.addAttribute("lName",lastName);
        model.addAttribute("mobile",mobile);
        return "viewFormData";


    }




}


// 977667666 input
// +1 977667666 i need output