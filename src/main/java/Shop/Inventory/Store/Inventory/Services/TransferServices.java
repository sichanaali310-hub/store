package Shop.Inventory.Store.Inventory.Services;

import Shop.Inventory.Store.Inventory.Model.Transfer;
import Shop.Inventory.Store.Inventory.Model.Product;
import Shop.Inventory.Store.Inventory.Repository.TransferRepository;
import Shop.Inventory.Store.Inventory.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TransferServices {

    private final TransferRepository transferRepository;
    private final StockLevelServices stockLevelServices;
    private final ProductRepository productRepository;

    public TransferServices(TransferRepository transferRepository,
                            StockLevelServices stockLevelServices,
                            ProductRepository productRepository) {
        this.transferRepository = transferRepository;
        this.stockLevelServices = stockLevelServices;
        this.productRepository = productRepository;
    }

    public List<Transfer> getAllTransfers() {
        return transferRepository.findAll();
    }

    public Optional<Transfer> getTransferById(Long id) {
        return transferRepository.findById(id);
    }

    // ✅ Create transfer na deduction ya stock kutoka STORE pekee
    @Transactional
    public Transfer createTransfer(Transfer transfer) {
        transfer.setStatus(Transfer.Status.PENDING); // Default status

        // Pata Product object kutoka database
        Product product = productRepository.findByProductName(transfer.getProduct())
                .orElseThrow(() -> new RuntimeException("Product not found: " + transfer.getProduct()));

        // Deduct stock kutoka STORE pekee
        stockLevelServices.deductStock(product, "STORE", transfer.getQuantity());

        return transferRepository.save(transfer);
    }

    @Transactional
    public Transfer updateTransfer(Long id, Transfer updatedTransfer) {
        return transferRepository.findById(id)
                .map(transfer -> {
                    transfer.setProduct(updatedTransfer.getProduct());
                    transfer.setCategory(updatedTransfer.getCategory());
                    transfer.setBrand(updatedTransfer.getBrand());
                    transfer.setQuantity(updatedTransfer.getQuantity());
                    transfer.setFrom(updatedTransfer.getFrom());
                    transfer.setDestination(updatedTransfer.getDestination());
                    transfer.setSupplierName(updatedTransfer.getSupplierName());
                    transfer.setDate(updatedTransfer.getDate());
                    transfer.setNotes(updatedTransfer.getNotes());
                    transfer.setStatus(updatedTransfer.getStatus());
                    return transferRepository.save(transfer);
                })
                .orElseThrow(() -> new RuntimeException("Transfer not found"));
    }

    public void deleteTransfer(Long id) {
        transferRepository.deleteById(id);
    }

    public Transfer approveTransfer(Long id) {
        return transferRepository.findById(id)
                .map(t -> {
                    t.setStatus(Transfer.Status.APPROVED);
                    return transferRepository.save(t);
                })
                .orElseThrow(() -> new RuntimeException("Transfer not found"));
    }

    public Transfer rejectTransfer(Long id) {
        return transferRepository.findById(id)
                .map(t -> {
                    t.setStatus(Transfer.Status.REJECTED);
                    return transferRepository.save(t);
                })
                .orElseThrow(() -> new RuntimeException("Transfer not found"));
    }
}
