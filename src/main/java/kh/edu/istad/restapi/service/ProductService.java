package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity);

}