package ec.storemanager.controller;


import ec.storemanager.dto.NewProductDto;
import ec.storemanager.dto.NewStoreDto;
import ec.storemanager.dto.SuccessResponse;
import ec.storemanager.models.ProductIdentity;
import ec.storemanager.models.StoreIndentity;
import ec.storemanager.service.productService;
import ec.storemanager.service.storeService;
import ec.storemanager.utils.GenericException;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    @Autowired
    productService productService;

    @GetMapping("/product")
    public ResponseEntity<SuccessResponse> getAllProducts(
            @RequestHeader(name = "token", required = false) String token
    ) throws GenericException {
        List<ProductIdentity> products = productService.getAllProducts(token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Productos recibidos correctamente",
                products
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/product")
    public ResponseEntity<SuccessResponse> newProduct(
            @RequestHeader(name = "token", required = false) String token,
            @Valid @RequestBody NewProductDto req
    ) throws GenericException {
        ProductIdentity new_product = productService.createProduct(req, token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Producto creado correctamente",
                new_product
        );

        return ResponseEntity.ok(response);
    }
}
