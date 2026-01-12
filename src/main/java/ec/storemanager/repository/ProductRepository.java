package ec.storemanager.repository;

import ec.storemanager.models.ProductIdentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProductRepository extends JpaRepository<ProductIdentity, Long>, JpaSpecificationExecutor<ProductIdentity> {
}
