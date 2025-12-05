package com.backend.backend.controller;

import com.backend.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequiredArgsConstructor
public class DummyController {

    private final ProductService productService;

    @GetMapping("/getproduct/{id}")
    public void testy(@PathVariable Long id) {

        productService.saveProduct(id);
        System.out.println(productService.getProduct(id));


        System.out.println(productService.getProduct(id));


    }
    @GetMapping("/delproduct/{id}")
    public void testy2(@PathVariable Long id) {

        productService.delProduct(id);






    }
}
