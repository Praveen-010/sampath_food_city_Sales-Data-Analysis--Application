package com.sampath.foodcity.dao;
import com.sampath.foodcity.models.Product;
import java.util.List;
import java.util.Optional;
public interface ProductDao {
    List<Product> findAll();
    Optional<Product> findById(int id);
    void save(Product p);
    void update(Product p);
    void delete(int id);
}
