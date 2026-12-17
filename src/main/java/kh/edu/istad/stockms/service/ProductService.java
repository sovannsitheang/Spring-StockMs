package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity);

}