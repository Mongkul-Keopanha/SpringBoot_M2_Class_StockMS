package kh.edu.istad.stockMS.model;

import jakarta.persistence.*;
import kh.edu.istad.stockMS.model.type.StockTransactionType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "stock_transaction")
public class StockTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    private Product product;

    @ManyToOne
    private Warehouse warehouse;

    private Integer quantity;

    @Column(nullable = false)
    private Instant createAt;

    private Instant updateAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StockTransactionType type;

    @Column(nullable = false)
    private String note;

    @Column(length = 50, nullable = false)
    private String reference;

}
