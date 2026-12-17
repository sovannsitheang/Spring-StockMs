package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category.id", target = "categoryId")
    ProductResponse mapProductToProductResponse(Product product);

    List<ProductResponse> mapProductListToProductResponseList(List<Product> products);
}
