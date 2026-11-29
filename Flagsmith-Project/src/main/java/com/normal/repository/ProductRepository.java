package com.normal.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.normal.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("select p from Product p where (:category = '' or p.category = :category) " +
           "and lower(p.name) like lower(concat('%', :q, '%')) order by p.id")
    List<Product> search(@Param("category") String category, @Param("q") String q);

    // Only succeeds if enough stock is left, so two buyers can't oversell
    @Modifying
    @Query("update Product p set p.stock = p.stock - :qty where p.id = :id and p.stock >= :qty")
    int reduceStock(@Param("id") Long id, @Param("qty") int qty);
}
