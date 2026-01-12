package ec.storemanager.controller;


import ec.storemanager.dto.NewProductStoreDto;
import ec.storemanager.dto.RestockProductStoreDto;
import ec.storemanager.dto.SellProductStoreDto;
import ec.storemanager.dto.SuccessResponse;
import ec.storemanager.models.ProductStoreIdentity;
import ec.storemanager.service.productStoreService;
import ec.storemanager.utils.GenericException;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductStoreController {

    @Autowired
    productStoreService productStoreService;

    @GetMapping("/product-store")
    public ResponseEntity<SuccessResponse> getAllProductsStores(
            @RequestHeader(name = "token", required = false) String token
    ) throws GenericException {
        List<ProductStoreIdentity> stores = productStoreService.getAllProductsStores(token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Productos en locales recibidos correctamente",
                stores
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/product-store")
    public ResponseEntity<SuccessResponse> newProductStore(
            @RequestHeader(name = "token", required = false) String token,
            @Valid @RequestBody NewProductStoreDto req
    ) throws GenericException {
        ProductStoreIdentity new_product_store = productStoreService.createProductStore(req, token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Producto en local creado correctamente",
                new_product_store
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/sell-product-store")
    public ResponseEntity<SuccessResponse> sellProductStore(
            @RequestHeader(name = "token", required = false) String token,
            @Valid @RequestBody SellProductStoreDto req
    ) throws GenericException {
        ProductStoreIdentity sell_product_store = productStoreService.sellProductStore(req, token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Venta realizada correctamente",
                sell_product_store
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/restock-product-store")
    public ResponseEntity<SuccessResponse> restockProductStore(
            @RequestHeader(name = "token", required = false) String token,
            @Valid @RequestBody RestockProductStoreDto req
    ) throws GenericException {
        ProductStoreIdentity restock_product_store = productStoreService.restockProductStore(req, token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Stock actualizado correctamente",
                restock_product_store
        );

        return ResponseEntity.ok(response);
    }
}
