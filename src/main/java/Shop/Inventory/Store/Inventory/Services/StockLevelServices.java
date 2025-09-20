package Shop.Inventory.Store.Inventory.Services;

import Shop.Inventory.Store.Inventory.Model.Product;
import Shop.Inventory.Store.Inventory.Model.StockLevel;
import Shop.Inventory.Store.Inventory.Repository.StockLevelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StockLevelServices {

    private final StockLevelRepository stockLevelRepository;

    public StockLevelServices(StockLevelRepository stockLevelRepository) {
        this.stockLevelRepository = stockLevelRepository;
    }

    public List<StockLevel> getAll() {
        return stockLevelRepository.findAll();
    }

    public List<StockLevel> getByLocation(String location) {
        return stockLevelRepository.findByLocation(location);
    }

    // Add or increase stock
    @Transactional
    public StockLevel addOrIncrease(Product product, String location, String unitString) {
        int quantity = UnitParser.parseQuantity(unitString);

        StockLevel stock = stockLevelRepository
                .findByProductAndLocation(product, location)
                .orElseGet(() -> {
                    StockLevel s = new StockLevel();
                    s.setProduct(product);
                    s.setLocation(location);
                    s.setUnit(unitString);
                    s.setQuantity(quantity);
                    return s;
                });

        // update existing stock
        stock.setQuantity(quantity);
        stock.setUnit(unitString);

        return stockLevelRepository.save(stock);
    }

    // Deduct stock for sales, loans, transfers
    @Transactional
    public StockLevel deductStock(Product product, String location, int quantityToDeduct) {
        StockLevel stock = stockLevelRepository
                .findByProductAndLocation(product, location)
                .orElseThrow(() -> new RuntimeException(
                        "Stock not found for product in " + location));

        if (quantityToDeduct > stock.getQuantity()) {
            throw new RuntimeException("Insufficient stock in " + location +
                    ". Available: " + stock.getQuantity() + ", Requested: " + quantityToDeduct);
        }

        stock.setQuantity(stock.getQuantity() - quantityToDeduct);
        // update display unit
        stock.setUnit(stock.getQuantity() + " " + UnitParser.parseUnitType(stock.getUnit()));

        return stockLevelRepository.save(stock);
    }
}
