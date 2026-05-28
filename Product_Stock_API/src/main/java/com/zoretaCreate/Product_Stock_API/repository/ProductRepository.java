package com.zoretaCreate.Product_Stock_API.repository;

import com.zoretaCreate.Product_Stock_API.enums.ProductCategory;
import com.zoretaCreate.Product_Stock_API.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findByActiveTrue(); //listar produtos ativos

    List<Product> findByNameAndActiveTrue(String name); // buscar por nome e produto ativo.

    List<Product> findByCategoryAndActiveTrue(ProductCategory category); // buscar por categoria e produto ativo.

    boolean existsByName(String name); // verifica se já existe um produto com o nome igual.
}
