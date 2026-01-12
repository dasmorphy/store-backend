package ec.storemanager.repository;

import ec.storemanager.models.StoreIndentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StoreRepository extends JpaRepository<StoreIndentity, Long>, JpaSpecificationExecutor<StoreIndentity> {
}
