package ec.storemanager.service.impl;

import ec.storemanager.dto.NewStoreDto;
import ec.storemanager.models.StoreIndentity;
import ec.storemanager.repository.StoreRepository;
import ec.storemanager.service.storeService;
import ec.storemanager.utils.GenericException;
import ec.storemanager.utils.JwtHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class storeImpl implements storeService {

    @Autowired
    private StoreRepository storeRepository;

    @Override
    public List<StoreIndentity> getAllStores(String token) throws GenericException {
        JwtHelper.validateJwtExpiration(token);
        return storeRepository.findAll();
    }

    @Override
    public StoreIndentity createStore(NewStoreDto req, String token) throws GenericException {
        var user = JwtHelper.validateJwtExpiration(token);

        StoreIndentity  storeIndentity = new StoreIndentity();
        storeIndentity.setName(req.getName());
        storeIndentity.setAddress(req.getAddress());
        storeIndentity.setCreatedAt(LocalDateTime.now());
        storeIndentity.setUpdatedAt(LocalDateTime.now());
        storeIndentity.setCreatedBy((String) user.get("user"));
        storeIndentity.setUpdatedBy((String) user.get("user"));

        return storeRepository.save(storeIndentity);
    }
}
