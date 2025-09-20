package Shop.Inventory.Store.Inventory.Services;

import Shop.Inventory.Store.Inventory.Model.Loan;
import Shop.Inventory.Store.Inventory.Model.Product;
import Shop.Inventory.Store.Inventory.Repository.LoanRepository;
import Shop.Inventory.Store.Inventory.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Service
public class LoanServices {

    private final LoanRepository loanRepository;
    private final StockLevelServices stockLevelServices;
    private final ProductRepository productRepository;

    public LoanServices(LoanRepository loanRepository,
                        StockLevelServices stockLevelServices,
                        ProductRepository productRepository) {
        this.loanRepository = loanRepository;
        this.stockLevelServices = stockLevelServices;
        this.productRepository = productRepository;
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Optional<Loan> getLoanById(Long id) {
        return loanRepository.findById(id);
    }

    // ✅ Create loan na deduction ya stock kutoka sourceLocation
    @Transactional
    public Loan createLoan(Loan loan) {
        // Tafuta Product object
        Product product = productRepository.findByProductName(loan.getProduct())
                .orElseThrow(() -> new RuntimeException("Product not found: " + loan.getProduct()));

        // Deduct stock kutoka sourceLocation
        stockLevelServices.deductStock(
                product,
                loan.getSourceLocation().toUpperCase(),
                loan.getQty()
        );

        return loanRepository.save(loan);
    }

    @Transactional
    public Loan updateLoan(Long id, Loan updatedLoan) {
        return loanRepository.findById(id)
                .map(loan -> {
                    loan.setProduct(updatedLoan.getProduct());
                    loan.setBrand(updatedLoan.getBrand());
                    loan.setCategory(updatedLoan.getCategory());
                    loan.setCustomer(updatedLoan.getCustomer());
                    loan.setQty(updatedLoan.getQty());
                    loan.setAmount(updatedLoan.getAmount());
                    loan.setBalance(updatedLoan.getBalance());
                    loan.setLoanDate(updatedLoan.getLoanDate());
                    loan.setDueDate(updatedLoan.getDueDate());
                    loan.setStatus(updatedLoan.getStatus());
                    loan.setSourceLocation(updatedLoan.getSourceLocation());
                    return loanRepository.save(loan);
                })
                .orElseThrow(() -> new RuntimeException("Loan not found"));
    }

    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }

    public long countActiveLoansBySourceLocationAndMonth(String sourceLocation) {
        YearMonth currentMonth = YearMonth.now();

        return loanRepository.findBySourceLocation(sourceLocation).stream()
                .filter(loan -> loan.getStatus().equals("Unpaid") || loan.getStatus().equals("Partially Paid"))
                .filter(loan -> {
                    LocalDate loanDate = loan.getLoanDate();
                    return loanDate != null &&
                            YearMonth.from(loanDate).equals(currentMonth);
                })
                .count();
    }

    public List<Loan> getLoansBySourceLocation(String sourceLocation) {
        return loanRepository.findBySourceLocation(sourceLocation);
    }
}
