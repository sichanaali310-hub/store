package Shop.Inventory.Store.Inventory.Services;

import Shop.Inventory.Store.Inventory.Model.Product;
import Shop.Inventory.Store.Inventory.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServices {

    private final ProductRepository productRepository;
    private final StockLevelServices stockLevelServices;

    public ProductServices(ProductRepository productRepository, StockLevelServices stockLevelServices) {
        this.productRepository = productRepository;
        this.stockLevelServices = stockLevelServices;
    }

    @Transactional
    public Product saveProduct(Product product) {
        Product savedProduct = productRepository.save(product);

        String location = product.getSourceLocation() != null
                ? product.getSourceLocation().toUpperCase()
                : "STORE";

        stockLevelServices.addOrIncrease(savedProduct, location, product.getUnit() != null ? product.getUnit() : "0");

        return savedProduct;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Transactional
    public Product updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setCategory(productDetails.getCategory());
        product.setSupplier(productDetails.getSupplier());
        product.setBrandName(productDetails.getBrandName());
        product.setProductName(productDetails.getProductName());
        product.setBuyingPrice(productDetails.getBuyingPrice());
        product.setSellingPrice(productDetails.getSellingPrice());
        product.setUnit(productDetails.getUnit());
        product.setSourceLocation(productDetails.getSourceLocation());

        return productRepository.save(product);
    }

    public List<Product> getProductsBySourceLocation(String sourceLocation) {
        return productRepository.findBySourceLocation(sourceLocation);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
