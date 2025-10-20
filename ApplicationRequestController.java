package com.example.lab500.controller;

import com.example.lab500.model.ApplicationRequest;
import com.example.lab500.service.ApplicationRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping
public class ApplicationRequestController {

    private final ApplicationRequestService service;

    @Autowired
    public ApplicationRequestController(ApplicationRequestService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/requests";
    }

    @GetMapping("/requests")
    public String getAll(Model model) {
        model.addAttribute("title", "Все заявки");
        model.addAttribute("requests", service.getAllRequests());
        return "requests";
    }

    @GetMapping("/requests/pending")
    public String getPending(Model model) {
        model.addAttribute("title", "Новые заявки");
        model.addAttribute("requests", service.getPendingRequests());
        return "requests";
    }

    @GetMapping("/requests/handled")
    public String getHandled(Model model) {
        model.addAttribute("title", "Обработанные заявки");
        model.addAttribute("requests", service.getHandledRequests());
        return "requests";
    }

    @GetMapping("/requests/add")
    public String addForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        return "add-request";
    }

    @PostMapping("/requests/add")
    public String add(@ModelAttribute ApplicationRequest request) {
        service.save(request);
        return "redirect:/requests";
    }

    @GetMapping("/requests/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("request", service.getById(id));
        return "request-details";
    }

    @PostMapping("/requests/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/requests";
    }

    // ====== обработка заявки ======

    @GetMapping("/requests/{id}/process")
    public String processForm(@PathVariable Long id, Model model) {
        ApplicationRequest req = service.getById(id);
        if (req == null) return "redirect:/requests";
        model.addAttribute("request", req);
        model.addAttribute("operators", service.getAllOperators());
        return "process-request";
    }

    @PostMapping("/requests/{id}/assign")
    public String assign(@PathVariable Long id,
                         @RequestParam("operatorIds") List<Long> operatorIds,
                         Model model) {
        try {
            service.assignOperators(id, operatorIds);
            return "redirect:/requests/{id}";
        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            return processForm(id, model);
        }
    }

    @PostMapping("/requests/{id}/operators/{opId}/remove")
    public String removeOperator(@PathVariable Long id, @PathVariable Long opId) {
        service.removeOperator(id, opId);
        return "redirect:/requests/{id}";
    }
}
