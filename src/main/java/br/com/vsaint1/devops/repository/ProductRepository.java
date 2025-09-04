package br.com.vsaint1.devops.repository;

import br.com.vsaint1.devops.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface ProductRepository extends CrudRepository<Product, UUID> {


    Page<Product> findAll(Pageable pageable);
}
