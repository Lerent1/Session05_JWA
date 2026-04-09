package org.example.session05.controller;

import org.example.session05.model.Dish;
import org.example.session05.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DishController {

    @Autowired
    private DishService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("mode", "home");
        return "redirect:/bai2/dishes";
    }

    // Bài 2
    @GetMapping("/bai2/dishes")
    public String showList(Model model) {
        model.addAttribute("dishes", service.getAll());
        model.addAttribute("mode", "list");
        return "main";
    }

    // Bài 3
    @GetMapping("/bai3/edit/{id}")
    public String edit(@PathVariable("id") int id, Model model, RedirectAttributes redirect) {
        Dish d = service.findById(id);

        if (d == null) {
            redirect.addFlashAttribute("error", "Không tìm thấy!");
            return "redirect:/bai2/dishes";
        }

        model.addAttribute("dish", d);
        model.addAttribute("mode", "edit");
        return "main";
    }
}