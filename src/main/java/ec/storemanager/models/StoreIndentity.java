package ec.storemanager.models;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(
        name = "STORE",
        indexes = {
                @Index(name = "IDX_NAME", columnList = "NAME")
        }
)
public class StoreIndentity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "STORE_SEQ")
    @SequenceGenerator(name = "STORE_SEQ", sequenceName = "ST_SEQ_STORE", allocationSize = 1)
    @Column(name = "ID_STORE")
    private Long idStore;

    @Column(name = "NAME", length = 100, nullable = false)
    private String name;

    @Column(name = "ADDRESS", length = 200)
    private String address;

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
