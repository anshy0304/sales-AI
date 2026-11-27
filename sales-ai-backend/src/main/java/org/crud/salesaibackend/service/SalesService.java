package org.crud.salesaibackend.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SalesService {

    public record ForecastPoint(String date, Double actualUnits, Double predictedUnits) {}

    public record ForecastRecord(
            String forecastId,
            String forecastDate,
            String productId,
            String category,
            String brand,
            String storeId,
            String storeName,
            String city,
            int forecastHorizon,
            double predictedUnits,
            String predictionTimestamp,
            String modelName,
            String modelVersion
    ) {}

    public List < Map < String, Object > > getProducts() {
        return List.of(
                Map.of("product_id", "P001", "product_name", "Wireless Earbuds", "category", "Electronics"),
                Map.of("product_id", "P002", "product_name", "Running Shoes", "category", "Footwear")
        );
    }

    public List < Map < String, Object > > getStores() {
        return List.of(
                Map.of("store_id", "S001", "store_name", "Mumbai Central", "city", "Mumbai", "region", "West"),
                Map.of("store_id", "S002", "store_name", "Delhi Hub", "city", "Delhi", "region", "North")
        );
    }

    public Map < String, Object > getKpis() {
        return Map.of(
                "top_category", Map.of("days", 30, "category", "Electronics", "total_units", 12500.0),
                "top_product", Map.of("days", 30, "product_id", "P001", "product_name", "Wireless Earbuds", "total_units", 4200.0),
                "predicted_revenue", Map.of(
                        "total_predicted_units", 15000.0,
                        "total_predicted_revenue", 185000.0,
                        "note", "Mock estimate"
                ),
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
        List < ForecastRecord > results = List.of(
                new ForecastRecord(
                        "F001",
                        "2026-11-27",
                        productId != null ? productId : "P001",
                        category != null ? category : "Electronics",
                        "SoundMax",
                        storeId != null ? storeId : "S001",
                        "Mumbai Central",
                        "Mumbai",
                        7,
                        53.2,
                        "2026-11-26T20:00:00",
                        "xgboost_sales",
                        "v1.0"
                )
        );
        return Map.of("count", results.size(), "results", results);
    }
}