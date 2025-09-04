package br.com.vsaint1.devops.controller;

import br.com.vsaint1.devops.dto.ProductRequest;
import br.com.vsaint1.devops.model.Product;
import br.com.vsaint1.devops.service.ProductService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product/")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("list-all")
    public ResponseEntity<List<Product>> listAllValid(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(productService.listAll(pageable));
    }

    @PostMapping("create")
    public ResponseEntity<Product> create(@RequestBody ProductRequest createProductRequest) {
        return ResponseEntity.ok(productService.save(createProductRequest));

    }

    @PutMapping("update/{id}")
    public ResponseEntity<Product> update(@PathVariable("id") String id, @RequestBody ProductRequest updateProductRequest) {
        return ResponseEntity.ok(productService.update(java.util.UUID.fromString(id), updateProductRequest));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) {
        productService.deleteByID(java.util.UUID.fromString(id));
        return ResponseEntity.noContent().build();
    }

}