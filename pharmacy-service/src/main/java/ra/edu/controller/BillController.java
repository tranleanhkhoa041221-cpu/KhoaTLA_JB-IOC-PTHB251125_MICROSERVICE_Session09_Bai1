package ra.edu.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bill")
@RefreshScope
public class BillController {

    @Value("${pharmacy.vat-rate}")
    private double vatRate;

    @PostMapping
    public ResponseEntity<?> calculateBill(@RequestParam double totalDrugPrice) {
        double total = totalDrugPrice + (totalDrugPrice * vatRate);
        return ResponseEntity.ok(total);
    }
}
