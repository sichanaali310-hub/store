package Shop.Inventory.Store.Inventory.Controller;

import Shop.Inventory.Store.Inventory.Model.Transfer;
import Shop.Inventory.Store.Inventory.Services.TransferServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
@CrossOrigin(origins = "http://localhost:3000")
public class TransferController {

    private final TransferServices transferServices;

    public TransferController(TransferServices transferServices) {
        this.transferServices = transferServices;
    }

    @GetMapping
    public List<Transfer> getAllTransfers() {
        return transferServices.getAllTransfers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transfer> getTransferById(@PathVariable Long id) {
        return transferServices.getTransferById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Transfer createTransfer(@RequestBody Transfer transfer) {
        return transferServices.createTransfer(transfer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transfer> updateTransfer(@PathVariable Long id, @RequestBody Transfer transfer) {
        try {
            return ResponseEntity.ok(transferServices.updateTransfer(id, transfer));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransfer(@PathVariable Long id) {
        transferServices.deleteTransfer(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/approve")
    public ResponseEntity<Transfer> approveTransfer(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(transferServices.approveTransfer(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/reject")
    public ResponseEntity<Transfer> rejectTransfer(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(transferServices.rejectTransfer(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
