package com.sampath.foodcity.dao.impl;
import com.sampath.foodcity.dao.ProductDao;
import com.sampath.foodcity.db.Database;
import com.sampath.foodcity.models.Product;
import java.sql.*;
import java.util.*;
public class ProductDaoImpl implements ProductDao {
    @Override public List<Product> findAll() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT id, product_name, quantity, price_per_unit FROM Products";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Product(
                    rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getDouble(4)
                ));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }
    @Override public Optional<Product> findById(int id) {
        String sql = "SELECT id, product_name, quantity, price_per_unit FROM Products WHERE id=?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Product(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getDouble(4)));
                }
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return Optional.empty();
    }
    @Override public void save(Product p) {
        String sql = "INSERT INTO Products(product_name, quantity, price_per_unit) VALUES(?,?,?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getName()); ps.setInt(2, p.getQuantity()); ps.setDouble(3, p.getUnitPrice());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) { if (keys.next()) p.setId(keys.getInt(1)); }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override public void update(Product p) {
        String sql = "UPDATE Products SET product_name=?, quantity=?, price_per_unit=? WHERE id=?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getName()); ps.setInt(2, p.getQuantity()); ps.setDouble(3, p.getUnitPrice());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override public void delete(int id) {
        String sql = "DELETE FROM Products WHERE id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
