package ec.storemanager.service.impl;

import ec.storemanager.dto.NewProductStoreDto;
import ec.storemanager.dto.RestockProductStoreDto;
import ec.storemanager.dto.SellProductStoreDto;
import ec.storemanager.models.ProductIdentity;
import ec.storemanager.models.ProductStoreIdentity;
import ec.storemanager.models.StoreIndentity;
import ec.storemanager.repository.ProductRepository;
import ec.storemanager.repository.ProductStoreRepository;
import ec.storemanager.repository.StoreRepository;
import ec.storemanager.service.productStoreService;
import ec.storemanager.utils.GenericException;
import ec.storemanager.utils.JwtHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class productStoreImpl implements productStoreService {
    @Autowired
    private ProductStoreRepository productStoreRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StoreRepository storeRepository;

    @Override
    public List<ProductStoreIdentity> getAllProductsStores(String token) throws GenericException {
        JwtHelper.validateJwtExpiration(token);
        return productStoreRepository.findAll();
    }

    @Override
    public ProductStoreIdentity createProductStore(NewProductStoreDto req, String token) throws GenericException {
        var user = JwtHelper.validateJwtExpiration(token);

        boolean exists = productStoreRepository.existsByProduct_IdProductAndStore_IdStore(req.getProductId(), req.getStoreId());

        if (exists) {
            throw new GenericException("El producto ya está registrado en este local", 400);
        }

        ProductIdentity product = productRepository.findById(req.getProductId())
                .orElseThrow(() -> new GenericException("Producto no existe", 404));

        StoreIndentity store = storeRepository.findById(req.getStoreId())
                .orElseThrow(() -> new GenericException("Local no existe", 404));

        ProductStoreIdentity new_product_store = new ProductStoreIdentity();
        new_product_store.setProduct(product);
        new_product_store.setStore(store);
        new_product_store.setStock(req.getStock());
        new_product_store.setCreatedAt(LocalDateTime.now());
        new_product_store.setUpdatedAt(LocalDateTime.now());
        new_product_store.setCreatedBy((String) user.get("user"));
        new_product_store.setUpdatedBy((String) user.get("user"));

        return productStoreRepository.save(new_product_store);
    }

    @Override
    public ProductStoreIdentity sellProductStore(SellProductStoreDto req, String token) {
        var user = JwtHelper.validateJwtExpiration(token);

        ProductStoreIdentity product_store = productStoreRepository
                .findById(req.getProductStoreId())
                .orElseThrow(() -> new GenericException("Producto en local no existe", 404));

        if (product_store.getStock() < req.getQuantity()) {
            throw new GenericException("Stock insuficiente", 400);
        }

        product_store.setStock(product_store.getStock() - req.getQuantity());
        product_store.setTotalSales(product_store.getTotalSales() + req.getQuantity());
        product_store.setLastSaleAt(LocalDateTime.now());
        product_store.setUpdatedAt(LocalDateTime.now());
        product_store.setUpdatedBy((String) user.get("user"));

        return productStoreRepository.save(product_store);
    }

    @Override
    public ProductStoreIdentity restockProductStore(RestockProductStoreDto req, String token) throws GenericException {

        var user = JwtHelper.validateJwtExpiration(token);

        ProductStoreIdentity product = productStoreRepository
                .findById(req.getProductStoreId())
                .orElseThrow(() -> new GenericException("Producto en local no existe", 404));

        product.setStock(product.getStock() + req.getQuantity());
        product.setUpdatedAt(LocalDateTime.now());
        product.setUpdatedBy((String) user.get("user"));

        return productStoreRepository.save(product);
    }
}
