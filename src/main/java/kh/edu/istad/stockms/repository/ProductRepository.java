package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Stock quantity now lives in Inventory (per warehouse), so we sum it per product.
    @Query("""
            SELECT p
            FROM Product AS p
            WHERE p.isAvailable = :isAvailable
              AND (SELECT COALESCE(SUM(i.quantity), 0)
                   FROM Inventory AS i
                   WHERE i.product = p) > :quantity
            """)
    List<Product> findAvailableProducts(@Param("isAvailable") Boolean isAvailable,
                                        @Param("quantity") Integer quantity);

}
