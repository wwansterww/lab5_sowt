package com.example.demo.controller;

import com.example.demo.com.example.demo.ApplicationRequest;
import com.example.demo.com.example.demo.Courses;
import com.example.demo.com.example.demo.Operators;
import com.example.demo.service.ApplicationRequestService;
import com.example.demo.service.CoursesService;
import com.example.demo.service.OperatorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final ApplicationRequestService requestService;
    private final CoursesService coursesService;
    private final OperatorsService operatorsService;

    @GetMapping("/main")
    public String index(Model model) {
        model.addAttribute("requests", requestService.getAllRequests());
        return "index";
    }

    @GetMapping("/requests/new")
    public String newRequestForm(Model model) {
        model.addAttribute("courses", coursesService.getAllCourses());
        model.addAttribute("request", new ApplicationRequest());
        return "request-form";
    }

    @PostMapping("/requests")
    public String createRequest(@RequestParam String userName,
                                @RequestParam String phone,
                                @RequestParam String commentary,
                                @RequestParam Long courseId) {
        Courses c = coursesService.getById(courseId);
        ApplicationRequest r = new ApplicationRequest();
        r.setUserName(userName);
        r.setPhone(phone);
        r.setCommentary(commentary);
        r.setCourse(c);
        requestService.create(r);
        return "redirect:/main";
    }

    @GetMapping("/requests/{id}")
    public String viewRequest(@PathVariable Long id, Model model) {
        var r = requestService.getById(id);
        model.addAttribute("req", r);
        model.addAttribute("allOps", operatorsService.getAll());
        return "request-details";
    }


    @PostMapping("/requests/{id}/assign")
    public String assign(@PathVariable Long id, @RequestParam("opIds") List<Long> opIds) {
        ApplicationRequest r = requestService.getById(id);
        List<Operators> ops = opIds.stream().map(operatorsService::getById).toList();
        requestService.assignOperators(r, ops);
        return "redirect:/requests/{id}";
    }

    @PostMapping("/requests/{id}/operators/{opId}/delete")
    public String removeOperator(@PathVariable Long id, @PathVariable Long opId) {
        ApplicationRequest r = requestService.getById(id);
        Operators op = operatorsService.getById(opId);
        requestService.removeOperator(r, op);
        return "redirect:/requests/{id}";
    }

    @PostMapping("/requests/{id}/delete")
    public String deleteRequest(@PathVariable Long id){
        requestService.delete(id);
        return "redirect:/main";
    }
}
