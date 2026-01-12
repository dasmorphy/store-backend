package ec.storemanager.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(
        name = "PRODUCT_STORE",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_PRODUCT_STORE",
                        columnNames = {"ID_PRODUCT", "ID_STORE"}
                )
        },
        indexes = {
                @Index(name = "IDX_PS_PRODUCT", columnList = "ID_PRODUCT"),
                @Index(name = "IDX_PS_STORE", columnList = "ID_STORE")
        }
)
public class ProductStoreIdentity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PRODUCT_STORE_SEQ")
    @SequenceGenerator(
            name = "PRODUCT_STORE_SEQ",
            sequenceName = "ST_SEQ_PRODUCT_STORE",
            allocationSize = 1
    )
    @Column(name = "ID_PRODUCT_STORE")
    private Long idProductStore;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PRODUCT", nullable = false)
    private ProductIdentity product;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_STORE", nullable = false)
    private StoreIndentity store;

    @Column(name = "STOCK", nullable = false)
    private Integer stock;

    @Column(name = "TOTAL_SALES", nullable = false)
    private Integer totalSales = 0;

    @Column(name = "LAST_SALE_AT")
    private LocalDateTime lastSaleAt;

    @Column(name = "STATUS", length = 20, nullable = false)
    private Integer status = 1;

    @Column(name = "CREATED_AT", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "CREATED_BY", length = 50, updatable = false)
    private String createdBy;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "UPDATED_BY", length = 50)
    private String updatedBy;
}
