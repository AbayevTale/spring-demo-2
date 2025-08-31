package az.edu.turing.springdemo2.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("v1/students")
public class StudentController {

    @GetMapping
    public String getStudentPage(@RequestParam String name,
                                 Model model) {
        model.addAttribute("name", name);
        return "student_page";
    }
}
