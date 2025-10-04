package dento.api.dentoplusapi.repo;

import dento.api.dentoplusapi.entity.Inventory_Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InventoryItemRepo extends JpaRepository<Inventory_Item, Long>, JpaSpecificationExecutor<Inventory_Item> {
}
