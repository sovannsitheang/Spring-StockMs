package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.mapper.ProductMapper;
import kh.edu.istad.stockms.repository.ProductRepository;
import kh.edu.istad.stockms.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity) {
        return productMapper.mapProductListToProductResponseList(
                productRepository.findAvailableProducts(isAvailable, quantity));
    }

}