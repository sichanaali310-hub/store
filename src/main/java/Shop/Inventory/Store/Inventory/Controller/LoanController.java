package Shop.Inventory.Store.Inventory.Controller;

import Shop.Inventory.Store.Inventory.Model.Loan;
import Shop.Inventory.Store.Inventory.Services.LoanServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "http://localhost:3000")  // 👈 inaruhusu frontend
public class LoanController {

    private final LoanServices loanServices;

    public LoanController(LoanServices loanServices) {
        this.loanServices = loanServices;
    }

    @GetMapping
    public List<Loan> getAllLoans() {
        return loanServices.getAllLoans();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {
        return loanServices.getLoanById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {
        try {
            Loan createdLoan = loanServices.createLoan(loan);
            return ResponseEntity.ok(createdLoan);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(@PathVariable Long id, @RequestBody Loan loan) {
        try {
            return ResponseEntity.ok(loanServices.updateLoan(id, loan));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
        loanServices.deleteLoan(id);
        return ResponseEntity.noContent().build();
    }

    // LoanController.java
    @GetMapping("/active-count/{sourceLocation}")
    public ResponseEntity<Long> getActiveLoanCount(@PathVariable String sourceLocation) {
        long count = loanServices.countActiveLoansBySourceLocationAndMonth(sourceLocation);
        return ResponseEntity.ok(count);
    }


    // ✅ Endpoint mpya – pata loan kwa sourceLocation
    @GetMapping("/source/{sourceLocation}")
    public List<Loan> getLoansBySourceLocation(@PathVariable String sourceLocation) {
        return loanServices.getLoansBySourceLocation(sourceLocation);
    }
}
