package com.example.springboot_actuator.health;

import com.example.springboot_actuator.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class StockHealthIndicator implements HealthIndicator {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public Health health() {
        Integer totalStock = productRepository.getTotalStock();

        if(totalStock != null && totalStock > 0){
            return Health.up()
                    .withDetail("total_stock", totalStock)
                    .build();
        } else {
            return Health.down()
                    .withDetail("reason", "Stok Gudang Habis!")
                    .withDetail("total_stock", 0)
                    .build();
        }
    }
}
