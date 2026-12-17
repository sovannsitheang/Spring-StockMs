package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String poNumber;

    @ManyToOne
    private Supplier supplier;

    @ManyToOne
    private Warehouse warehouse;

    @Column(nullable = false)
    private LocalDate orderDate;

    private LocalDate expectedDate;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Column(length = 150)
    private String note;

    @Column(nullable = false)
    private Instant createAt;
    private Instant updateAt;

    @OneToMany(mappedBy = "purchaseOrder")
    private List<PurchaseOrderDetails> details = new ArrayList<>();
}
