package kh.edu.istad.stockms.controller;

import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/available")
    public List<ProductResponse> findAvailableProducts(
            @RequestParam(defaultValue = "true") Boolean isAvailable,
            @RequestParam(defaultValue = "0") Integer quantity) {
        return productService.findAvailableProducts(isAvailable, quantity);
    }

}