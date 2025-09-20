package Shop.Inventory.Store.Inventory.Controller;

import Shop.Inventory.Store.Inventory.Model.Sales;
import Shop.Inventory.Store.Inventory.Services.SalesServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/sales")
public class SalesController {

    private final SalesServices salesServices;

    public SalesController(SalesServices salesServices) {
        this.salesServices = salesServices;
    }

    @GetMapping
    public List<Sales> getAllSales() {
        return salesServices.getAllSales();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sales> getSaleById(@PathVariable Long id) {
        return salesServices.getSaleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Sales> createSale(@RequestBody Sales sale) {
        try {
            Sales createdSale = salesServices.createSale(sale);
            return ResponseEntity.ok(createdSale);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sales> updateSale(@PathVariable Long id, @RequestBody Sales sale) {
        try {
            return ResponseEntity.ok(salesServices.updateSale(id, sale));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id) {
        salesServices.deleteSale(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/source/{sourceLocation}")
    public List<Sales> getSalesBySourceLocation(@PathVariable String sourceLocation) {
        return salesServices.getSalesBySourceLocation(sourceLocation);
    }
}
