package Shop.Inventory.Store.Inventory.Repository;

import Shop.Inventory.Store.Inventory.Model.Sales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalesRepository extends JpaRepository<Sales, Long> {

    // Pata sales zote kwa source location (SHOP/STORE)
    List<Sales> findBySourceLocation(String sourceLocation);

}
