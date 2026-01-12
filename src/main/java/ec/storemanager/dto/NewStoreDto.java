package ec.storemanager.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NewStoreDto {
    @NotBlank(message = "El nombre es requerido")
    private String name;

    @NotBlank(message = "La direccion es requerida")
    private String address;
}
