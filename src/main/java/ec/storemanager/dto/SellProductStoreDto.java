package ec.storemanager.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SellProductStoreDto {
    @NotNull(message = "El id producto store es requerido")
    private Long productStoreId;

    @NotNull(message = "La cantidad es requerida")
    private Integer quantity;

    private LocalDateTime lastSaleAt;

    @Positive(message = "El stock debe ser mayor a 0")
    private Integer stock;

}
