package ec.storemanager.controller;


import ec.storemanager.dto.NewStoreDto;
import ec.storemanager.dto.SuccessResponse;
import ec.storemanager.models.StoreIndentity;
import ec.storemanager.service.storeService;
import ec.storemanager.utils.GenericException;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class StoreController {

    @Autowired
    storeService storeService;

    @GetMapping("/store")
    public ResponseEntity<SuccessResponse> getAllStores(
            @RequestHeader(name = "token", required = false) String token
    ) throws GenericException {
        List<StoreIndentity> stores = storeService.getAllStores(token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Locales recibidos correctamente",
                stores
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/store")
    public ResponseEntity<SuccessResponse> newStore(
            @RequestHeader(name = "token", required = false) String token,
            @Valid @RequestBody NewStoreDto req
    ) throws GenericException {
        StoreIndentity new_store = storeService.createStore(req, token);

        SuccessResponse response = new SuccessResponse(
                200,
                "Local creado correctamente",
                new_store
        );

        return ResponseEntity.ok(response);
    }
}
