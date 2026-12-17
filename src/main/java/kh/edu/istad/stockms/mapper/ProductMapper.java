package kh.edu.istad.stockms.mapper;

import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.model.Inventory;
import kh.edu.istad.stockms.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "unitPrice", target = "price")
    @Mapping(target = "quantity", expression = "java(totalQuantity(product))")
    ProductResponse mapProductToProductResponse(Product product);

    List<ProductResponse> mapProductListToProductResponseList(List<Product> products);

    // total stock = sum of this product's quantity across all warehouses
    default Integer totalQuantity(Product product) {
        if (product.getInventories() == null) {
            return 0;
        }
        return product.getInventories().stream()
                .map(Inventory::getQuantity)
                .filter(q -> q != null)
                .mapToInt(Integer::intValue)
                .sum();
    }
}
