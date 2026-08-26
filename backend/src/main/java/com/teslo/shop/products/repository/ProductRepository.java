package com.teslo.shop.products.repository;

import com.teslo.shop.products.entity.Product;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository
    extends JpaRepository<Product, UUID>, ProductRepositoryCustom
{
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("delete from Product p")
    void deleteAllProducts();
}
