package br.com.vsaint1.devops.dto;

public record ProductRequest(String name, String imageUrl, String description, java.math.BigDecimal price, Integer stockQuantity) {
}
