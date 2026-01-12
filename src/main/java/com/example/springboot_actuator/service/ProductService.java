package com.example.springboot_actuator.service;

import com.example.springboot_actuator.entity.Product;
import com.example.springboot_actuator.repository.ProductRepository;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Counter;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    private final Counter purchaseCounter;

    @Autowired
    private MeterRegistry meterRegistry;

    @PostConstruct
    public void initMetrics() {
        Gauge.builder("inventory_total_stock_gauge", productRepository,
                        repo -> {
                            Integer stock = repo.getTotalStock();
                            return (stock != null) ? stock : 0;
                        })
                .description("Total stok barang di gudang")
                .register(meterRegistry);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public ProductService(MeterRegistry registry){
        this.purchaseCounter = Counter.builder("sales.success.count")
                .description("Jumlah total barang terjual")
                .register(registry);
    }

    @Transactional
    public void buyProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produk tidak ditemukan"));

        if (product.getStock() <= 0){
            throw new RuntimeException("Stok habis");
        }

        product.setStock(product.getStock() - 1);
        productRepository.save(product);

        purchaseCounter.increment();
    }

}
