package com.restaurant.bai4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bai4")
public class LayoutTestController {

    @GetMapping("/test-layout")
    public String testLayout() {
        return "dish-list";
    }
}
