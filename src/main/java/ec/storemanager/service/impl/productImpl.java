package ec.storemanager.service.impl;

import ec.storemanager.dto.NewProductDto;
import ec.storemanager.models.ProductIdentity;
import ec.storemanager.models.StoreIndentity;
import ec.storemanager.repository.ProductRepository;
import ec.storemanager.repository.StoreRepository;
import ec.storemanager.service.productService;
import ec.storemanager.utils.GenericException;
import ec.storemanager.utils.JwtHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class productImpl implements productService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductIdentity> getAllProducts(String token) throws GenericException {
        JwtHelper.validateJwtExpiration(token);
        return productRepository.findAll();
    }

    @Override
    public ProductIdentity createProduct(NewProductDto req, String token) throws GenericException {
        var user = JwtHelper.validateJwtExpiration(token);

        ProductIdentity new_product = new ProductIdentity();
        new_product.setNameProduct(req.getName());
        new_product.setDescription(req.getDescription());
        new_product.setPrice(req.getPrice());
        new_product.setCreatedAt(LocalDateTime.now());
        new_product.setUpdatedAt(LocalDateTime.now());
        new_product.setCreatedBy((String) user.get("user"));
        new_product.setUpdatedBy((String) user.get("user"));

        return productRepository.save(new_product);
    }
}
