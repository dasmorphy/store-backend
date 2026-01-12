package ec.storemanager.repository;

import ec.storemanager.models.ProductStoreIdentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProductStoreRepository extends JpaRepository<ProductStoreIdentity, Long>, JpaSpecificationExecutor<ProductStoreIdentity> {
    boolean existsByProduct_IdProductAndStore_IdStore(Long productId, Long storeId);
}
