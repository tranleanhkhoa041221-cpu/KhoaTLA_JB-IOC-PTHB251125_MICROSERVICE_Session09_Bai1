package ra.edu.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ra.edu.exception.ApiResponseError;

@Service
@RequiredArgsConstructor
public class WarehouseClient {

    private final RestTemplate restTemplate;

    @CircuitBreaker(name = "warehouseCB", fallbackMethod = "checkWarehouseFallback")
    public ResponseEntity<Object> checkStock(Long drugId) {
        Object stock = restTemplate.getForObject(
                "http://warehouse-service/api/v1/stock/{id}",
                Object.class,
                drugId
        );
        return ResponseEntity.ok(stock);
    }

    // Fallback khi Circuit Breaker mở hoặc service lỗi
    public ResponseEntity<String> checkWarehouseFallback(Long drugId, Exception e) {
        String message = "Không thể kết nối kho tổng. Hệ thống sẽ sử dụng dữ liệu tồn kho cục bộ để tiếp tục giao dịch.";
        return new ResponseEntity<>(message, HttpStatus.SERVICE_UNAVAILABLE);
    }
}
