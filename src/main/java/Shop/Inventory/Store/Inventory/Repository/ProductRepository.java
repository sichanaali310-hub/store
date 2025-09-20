package Shop.Inventory.Store.Inventory.Repository;

import Shop.Inventory.Store.Inventory.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findBySourceLocation(String sourceLocation);
    List<Product> findByCategory(String category);
    Optional<Product> findByProductName(String productName);

}
