package br.com.vsaint1.devops.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_products")
public class Product  implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String imageUrl;

    private String sku;

    private String description;

    private BigDecimal price;

    private Integer stockQuantity;

    private final LocalDateTime createdAt = LocalDateTime.now();

    private final LocalDateTime updatedAt = LocalDateTime.now();

    public Product() {
    }

    public Product(UUID id, String name, String imageUrl, String sku, String description, BigDecimal price, Integer stockQuantity) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.sku = sku;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getSku() {
        return sku;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
