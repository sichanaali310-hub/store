package Shop.Inventory.Store.Inventory.Controller;

import Shop.Inventory.Store.Inventory.Model.Product;
import Shop.Inventory.Store.Inventory.Model.StockLevel;
import Shop.Inventory.Store.Inventory.Services.StockLevelServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocklevels")
@CrossOrigin(origins = "http://localhost:3000")
public class StockLevelController {

    private final StockLevelServices stockLevelServices;

    public StockLevelController(StockLevelServices stockLevelServices) {
        this.stockLevelServices = stockLevelServices;
    }

    @GetMapping
    public List<StockLevel> getAllStock() {
        return stockLevelServices.getAll();
    }

    @GetMapping("/location/{location}")
    public List<StockLevel> getStockByLocation(@PathVariable String location) {
        return stockLevelServices.getByLocation(location.toUpperCase());
    }

    @PostMapping("/increase")
    public StockLevel increaseStock(@RequestParam Long productId,
                                    @RequestParam String location,
                                    @RequestParam String unit) {
        Product p = new Product();
        p.setId(productId);
        return stockLevelServices.addOrIncrease(p, location.toUpperCase(), unit);
    }

    @PostMapping("/deduct")
    public StockLevel deductStock(@RequestParam Long productId,
                                  @RequestParam String location,
                                  @RequestParam int quantity) {
        Product p = new Product();
        p.setId(productId);
        return stockLevelServices.deductStock(p, location.toUpperCase(), quantity);
    }
}
