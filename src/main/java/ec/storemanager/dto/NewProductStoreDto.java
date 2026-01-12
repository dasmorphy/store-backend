package ec.storemanager.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class NewProductStoreDto {
    @NotNull(message = "El id producto es requerido")
    private Long productId;

    @NotNull(message = "El id store es requerido")
    private Long storeId;

    @NotNull(message = "El stock es requerido")
    @Positive(message = "El stock debe ser mayor a 0")
    private Integer stock;

}
