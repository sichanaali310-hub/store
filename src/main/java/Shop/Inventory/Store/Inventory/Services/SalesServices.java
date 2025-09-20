package Shop.Inventory.Store.Inventory.Services;

import Shop.Inventory.Store.Inventory.Model.Product;
import Shop.Inventory.Store.Inventory.Model.Sales;
import Shop.Inventory.Store.Inventory.Repository.ProductRepository;
import Shop.Inventory.Store.Inventory.Repository.SalesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SalesServices {

    private final SalesRepository salesRepository;
    private final StockLevelServices stockLevelServices;
    private final ProductRepository productRepository;

    public SalesServices(SalesRepository salesRepository,
                         StockLevelServices stockLevelServices,
                         ProductRepository productRepository) {
        this.salesRepository = salesRepository;
        this.stockLevelServices = stockLevelServices;
        this.productRepository = productRepository;
    }

    public List<Sales> getAllSales() {
        return salesRepository.findAll();
    }

    public Optional<Sales> getSaleById(Long id) {
        return salesRepository.findById(id);
    }

    // ✅ Create sale na deduction ya stock
    @Transactional
    public Sales createSale(Sales sale) {
        // Tafuta Product object kwa jina
        Product product = productRepository.findByProductName(sale.getProduct())
                .orElseThrow(() -> new RuntimeException("Product not found: " + sale.getProduct()));

        // Deduct stock kutoka sourceLocation
        stockLevelServices.deductStock(
                product,
                sale.getSourceLocation().toUpperCase(),
                sale.getQuantity()
        );

        return salesRepository.save(sale);
    }

    @Transactional
    public Sales updateSale(Long id, Sales updatedSale) {
        return salesRepository.findById(id)
                .map(sale -> {
                    sale.setProduct(updatedSale.getProduct());
                    sale.setBrand(updatedSale.getBrand());
                    sale.setCategory(updatedSale.getCategory());
                    sale.setQuantity(updatedSale.getQuantity());
                    sale.setAmount(updatedSale.getAmount());
                    sale.setPaymentMethod(updatedSale.getPaymentMethod());
                    sale.setSaleDate(updatedSale.getSaleDate());
                    sale.setCustomerName(updatedSale.getCustomerName());
                    sale.setSourceLocation(updatedSale.getSourceLocation());
                    return salesRepository.save(sale);
                })
                .orElseThrow(() -> new RuntimeException("Sale not found"));
    }

    public void deleteSale(Long id) {
        salesRepository.deleteById(id);
    }

    public List<Sales> getSalesBySourceLocation(String sourceLocation) {
        return salesRepository.findBySourceLocation(sourceLocation);
    }
}
