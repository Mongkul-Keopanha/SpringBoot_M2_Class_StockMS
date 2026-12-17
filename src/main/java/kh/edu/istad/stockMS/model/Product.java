package kh.edu.istad.stockMS.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, length = 60, nullable = false)
    private String skuCode;

    @Column(nullable = false,  unique = true)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private BigDecimal priceOut;

    @Column(nullable = false)
    private boolean isAvailable;

    @Column(nullable = false)
    private Integer quantity;

    private Integer alertQuantity;

    private String unitOfMeasure;  // ផ្ទុកខ្នាតដែលតូចជាងគេ

    @ManyToOne
    private Category category;

    @ManyToOne
    private Supplier supplier;

    @ManyToOne
    private Warehouse warehouse;

}
