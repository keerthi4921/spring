
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Product1Controller {

    @GetMapping("/product/search")
    public String searchProduct(@RequestParam String name) {
        return "Product Name: " + name;
    }
}
