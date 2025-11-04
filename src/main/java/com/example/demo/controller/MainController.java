package com.example.demo.controller;

import com.example.demo.com.example.demo.ApplicationRequest;
import com.example.demo.service.ApplicationRequestService;
import com.example.demo.service.CoursesService;
import com.example.demo.service.OperatorsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MainController {

    private final ApplicationRequestService requestService;
    private final CoursesService coursesService;
    private final OperatorsService operatorsService;

    public MainController(ApplicationRequestService requestService,
                          CoursesService coursesService,
                          OperatorsService operatorsService) {
        this.requestService = requestService;
        this.coursesService = coursesService;
        this.operatorsService = operatorsService;
    }

    @GetMapping({"/", "/main", "/requests"})
    public String allRequests(Model model) {
        model.addAttribute("requests", requestService.getAllRequests());
        return "index";
    }

    @GetMapping("/requests/unhandled")
    public String unhandled(Model model) {
        model.addAttribute("requests", requestService.findNew());
        return "index";
    }

    @GetMapping("/requests/handled")
    public String handled(Model model) {
        model.addAttribute("requests", requestService.findHandled());
        return "index";
    }

    @GetMapping("/requests/new")
    public String newRequestForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        model.addAttribute("courses", coursesService.findAll());
        return "request-form";
    }

    @PostMapping("/requests")
    public String createRequest(@ModelAttribute("request") ApplicationRequest request) {
        requestService.create(request);
        return "redirect:/main";
    }

    @GetMapping("/requests/{id}")
    public String requestDetails(@PathVariable Long id, Model model) {
        model.addAttribute("request", requestService.getById(id));
        model.addAttribute("operators", operatorsService.findAll());
        return "request-details";
    }

    @PostMapping("/requests/{id}/handle")
    public String handleRequest(@PathVariable Long id) {
        requestService.markHandled(id);
        return "redirect:/requests/" + id;
    }

    @PostMapping("/requests/{id}/assign")
    public String assignOperators(@PathVariable Long id,
                                  @RequestParam("operatorIds") List<Long> operatorIds) {
        requestService.assignOperators(id, operatorIds);
        return "redirect:/requests/" + id;
    }

    @PostMapping("/requests/{id}/operators/remove")
    public String removeOperators(@PathVariable Long id,
                                  @RequestParam("operatorIds") List<Long> operatorIds) {
        requestService.removeOperators(id, operatorIds);
        return "redirect:/requests/" + id;
    }

    @PostMapping("/requests/{id}/delete")
    public String deleteRequest(@PathVariable Long id) {
        requestService.delete(id);
        return "redirect:/main";
    }
}
