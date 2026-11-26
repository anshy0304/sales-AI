package org.crud.salesaibackend.controller;

import org.crud.salesaibackend.service.SalesService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
public class SalesController {

    private final SalesService salesService;

    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    @GetMapping("/health")
    public Map < String, Object > health() {
        return Map.of(
                "status", "okay I'm, ready to serve you!!",
                "databricks_connected", true
        );
    }

    @GetMapping("/products")
    public List < Map < String, Object > > getProducts() {
        return salesService.getProducts();
    }

    @GetMapping("/stores")
    public List < Map < String, Object > > getStores() {
        return salesService.getStores();
    }

    @GetMapping("/kpis")
    public Map < String, Object > getKpis() {
        return salesService.getKpis();
    }

    @GetMapping("/forecast")
    public Map < String, Object > getForecast(
            @RequestParam(name = "product_id", required = false) String productId,
            @RequestParam(name = "store_id", required = false) String storeId,
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "include_history", defaultValue = "false") boolean includeHistory,
            @RequestParam(name = "history_days", defaultValue = "90") int historyDays
    ) {
        if (includeHistory) {
            if (productId == null || storeId == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "include_history=true requires both product_id and store_id."
                );
            }
            return salesService.getForecastTrend(productId, storeId, historyDays);
        }
        return salesService.getForecastList(productId, storeId, category);
    }
}