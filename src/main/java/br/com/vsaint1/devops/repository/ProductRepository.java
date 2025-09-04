package br.com.vsaint1.devops.repository;

import br.com.vsaint1.devops.model.Product;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface ProductRepository extends CrudRepository<Product, UUID> {
}
