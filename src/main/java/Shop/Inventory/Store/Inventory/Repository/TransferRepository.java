package Shop.Inventory.Store.Inventory.Repository;

import Shop.Inventory.Store.Inventory.Model.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, Long> {
    // unaweza kuongeza custom queries baadaye
}
