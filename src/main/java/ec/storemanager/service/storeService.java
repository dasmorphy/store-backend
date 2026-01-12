package ec.storemanager.service;

import ec.storemanager.dto.NewStoreDto;
import ec.storemanager.dto.SuccessResponse;
import ec.storemanager.models.StoreIndentity;
import ec.storemanager.utils.GenericException;

import java.util.List;

public interface storeService {
    public List<StoreIndentity> getAllStores(String token) throws GenericException;
    public StoreIndentity createStore (NewStoreDto req, String token) throws GenericException;
}
