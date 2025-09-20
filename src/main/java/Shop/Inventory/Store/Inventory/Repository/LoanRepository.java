package Shop.Inventory.Store.Inventory.Repository;

import Shop.Inventory.Store.Inventory.Model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    // Pata loan kwa sourceLocation
    List<Loan> findBySourceLocation(String sourceLocation);
}
