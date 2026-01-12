package ec.storemanager.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(
        name = "PRODUCTS",
        indexes = {
                @Index(name = "IDX_PRODUCTS_NAME", columnList = "NAME_PRODUCT")
        }
)
public class ProductIdentity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PRODUCT_SEQ")
    @SequenceGenerator(name = "PRODUCT_SEQ", sequenceName = "ST_SEQ_PRODUCT", allocationSize = 1)
    @Column(name = "ID_PRODUCT")
    private Long idProduct;

    @Column(name = "NAME_PRODUCT", length = 100, nullable = false)
    private String nameProduct;

    @Column(name = "DESCRIPTION", length = 200)
    private String description;

    @Column(name = "PRICE", precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "STATUS", length = 1, nullable = false)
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
