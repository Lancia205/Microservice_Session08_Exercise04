
package com.example.pharmacyservice;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WarehouseClientService {

    private final RestClient restClient;

    public WarehouseClientService() {
        this.restClient = RestClient.create("http://localhost:8082");
    }

    @CircuitBreaker(
            name = "warehouseCB",
            fallbackMethod = "checkWarehouseFallback"
    )
    public String checkStock(String medicineId) {
        return restClient.get()
                .uri("/api/warehouse/check/{medicineId}", medicineId)
                .retrieve()
                .body(String.class);
    }

    public String checkWarehouseFallback(
            String medicineId, Exception e) {

        return "Không thể kết nối kho tổng. " +
                "Hệ thống sẽ sử dụng dữ liệu tồn kho cục bộ để tiếp tục giao dịch";
    }
}
