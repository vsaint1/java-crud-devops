package br.com.vsaint1.devops.service;

import br.com.vsaint1.devops.dto.ProductRequest;
import br.com.vsaint1.devops.model.Product;
import br.com.vsaint1.devops.repository.ProductRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public List<Product> listAll(Pageable pageable) {


        return productRepository.findAll(pageable).stream().filter((p) -> p.getStockQuantity() > 0 && p.getPrice().doubleValue() > 0).toList();
    }

    public Product save(ProductRequest productRequest) {

        Product product = new Product(null,
                productRequest.name(),
                productRequest.imageUrl(),
                productRequest.description(),
                productRequest.price(),
                productRequest.stockQuantity());

        product.generateSku();

        return productRepository.save(product);
    }

    public Product update(UUID id, ProductRequest productRequest) {

        Product product = findByID(id);

        product.setName(productRequest.name());
        product.setImageUrl(productRequest.imageUrl());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        product.setStockQuantity(productRequest.stockQuantity());

        return productRepository.save(product);

    }

    public Product findByID(UUID id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void deleteByID(UUID id) {
        Product product = findByID(id);

        productRepository.delete(product);
    }


}
