package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProductController {

    @GetMapping("/products")
    public String products(Model model){

        List<String> productList = new ArrayList<>();
        productList.add("Laptop");
        productList.add("Mouse");
        productList.add("Keyboard");
        productList.add("Monitor");
        productList.add("Headset");

        model.addAttribute("products", productList);

        return "products";
    }
}