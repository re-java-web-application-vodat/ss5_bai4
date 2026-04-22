package com.restaurant.bai4.controller;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {

    @GetMapping("/dishes")
    public String listDishes(Model model) {
        List<Dish> dishList = new ArrayList<>();

        dishList.add(new Dish(1L, "Phở Bò Hà Nội", 55000.0, true));
        dishList.add(new Dish(2L, "Bún Chả", 45000.0, false)); // Hết hàng
        dishList.add(new Dish(3L, "Nem Công Chả Phượng", 150000.0, true));

        model.addAttribute("dishes", dishList);

        return "dish-list";
    }
}