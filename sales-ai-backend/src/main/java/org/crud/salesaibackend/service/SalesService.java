package org.crud.salesaibackend.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SalesService {

    public record ForecastPoint(String date, Double actualUnits, Double predictedUnits) {}

    public List < Map < String, Object > > getProducts() {
        return List.of(
                Map.of("product_id", "P001", "product_name", "Wireless Earbuds", "category", "Electronics"),
                Map.of("product_id", "P002", "product_name", "Running Shoes", "category", "Footwear")
        );
    }

    public List < Map < String, Object > > getStores() {
        return List.of(
                Map.of("store_id", "S001", "store_name", "Mumbai Central", "city", "Mumbai"),
                Map.of("store_id", "S002", "store_name", "Delhi Hub", "city", "Delhi")
        );
    }

    public Map < String, Object > getKpis() {
        return Map.of(
                "top_category", Map.of("category", "Electronics", "total_units", 12500),
                "top_product", Map.of("product_id", "P001", "product_name", "Wireless Earbuds", "total_units", 4200),
                "predicted_revenue", Map.of("total_revenue", 185000.0),
                "at_risk_count", 3
        );
    }

    public Map < String, Object > getForecastTrend(String productId, String storeId, int historyDays) {
        List < ForecastPoint > points = List.of(
                new ForecastPoint("2026-11-24", 42.0, null),
                new ForecastPoint("2026-11-25", 47.0, null),
                new ForecastPoint("2026-11-26", null, 50.5),
                new ForecastPoint("2026-11-27", null, 53.2)
        );
        return Map.of(
                "product_id", productId,
                "store_id", storeId,
                "history_days", historyDays,
                "points", points
        );
    }

    public Map < String, Object > getForecastList(String productId, String storeId, String category) {
        List < Map < String, Object > > results = List.of(
                Map.of(
                        "product_id", productId != null ? productId : "P001",
                        "store_id", storeId != null ? storeId : "S001",
                        "category", category != null ? category : "Electronics",
                        "forecast_date", "2026-11-27",
                        "predicted_units", 53.2
                )
        );
        return Map.of("count", results.size(), "results", results);
    }
}