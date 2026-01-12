package ec.storemanager.service;

import ec.storemanager.dto.NewProductDto;
import ec.storemanager.dto.NewStoreDto;
import ec.storemanager.dto.SuccessResponse;
import ec.storemanager.models.ProductIdentity;
import ec.storemanager.models.StoreIndentity;
import ec.storemanager.utils.GenericException;

import java.util.List;

public interface productService {
    public List<ProductIdentity> getAllProducts(String token) throws GenericException;
    public ProductIdentity createProduct (NewProductDto req, String token) throws GenericException;
}
