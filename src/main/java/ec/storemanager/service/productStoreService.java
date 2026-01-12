package ec.storemanager.service;

import ec.storemanager.dto.NewProductStoreDto;
import ec.storemanager.dto.RestockProductStoreDto;
import ec.storemanager.dto.SellProductStoreDto;
import ec.storemanager.models.ProductStoreIdentity;
import ec.storemanager.utils.GenericException;

import java.util.List;

public interface productStoreService {
    public List<ProductStoreIdentity> getAllProductsStores(String token) throws GenericException;
    public ProductStoreIdentity createProductStore (NewProductStoreDto req, String token) throws GenericException;
    public ProductStoreIdentity sellProductStore (SellProductStoreDto req, String token) throws GenericException;
    public ProductStoreIdentity restockProductStore (RestockProductStoreDto req, String token) throws GenericException;
}
